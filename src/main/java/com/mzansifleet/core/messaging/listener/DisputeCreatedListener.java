package com.mzansifleet.core.messaging.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mzansifleet.core.messaging.event.DisputeCreatedEvent;
import com.mzansifleet.core.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.stream.StreamListener;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
@RequiredArgsConstructor
public class DisputeCreatedListener implements StreamListener<String, MapRecord<String, String, String>> {

    private final StreamMessageListenerContainer<String, MapRecord<String, String, String>> container;
    private final ObjectMapper objectMapper;
    private final PaymentService paymentService;
    private final RedisConnectionFactory redisConnectionFactory;
//    private StringRedisTemplate stringRedisTemplate;

    private static final String STREAM = "dispute-created";
    private static final String GROUP = "payment-service";
    private static final String CONSUMER = "payment-service-1";

    @PostConstruct
    public void start() {
        createConsumerGroupIfNotExists();
        registerListener();
    }

    /**
     * Boot 2.7.x-compatible consumer group creation
     */
    private void createConsumerGroupIfNotExists() {
        RedisConnection connection = redisConnectionFactory.getConnection();
        try {
            // This is where xGroupCreate is called
            connection.xGroupCreate(
                    STREAM.getBytes(StandardCharsets.UTF_8),  // byte[] key
                    GROUP,                                     // String groupName
                    ReadOffset.from("0-0"),                   // ReadOffset readOffset
                    false                                      // boolean mkStream
            );
            log.info("Created Redis consumer group '{}' for stream '{}'", GROUP, STREAM);
        } catch (Exception e) {
            log.info("Consumer group '{}' already exists for stream '{}'", GROUP, STREAM);
        } finally {
            connection.close();
        }
    }

    /**
     * Register the listener and start the container
     */
    private void registerListener() {
        container.receive(
                Consumer.from(GROUP, CONSUMER),
                org.springframework.data.redis.connection.stream.StreamOffset.create(STREAM, ReadOffset.from(">")),
                this //ReadOffset.lastConsumed()
        );

        container.start();
        log.info("Redis Stream listener started for '{}' (Group: {}, Consumer: {})",
                STREAM, GROUP, CONSUMER);
    }

    @Override
    public void onMessage(MapRecord<String, String, String> message) {
        try {
            String rawJson = message.getValue().get("event");

            String cleanedJson = rawJson;
            if (rawJson.startsWith("\"") && rawJson.endsWith("\"")) {
                cleanedJson = rawJson.substring(1, rawJson.length() - 1)  // remove outer quotes
                        .replace("\\\"", "\"");             // unescape inner quotes
            }

            DisputeCreatedEvent event = objectMapper.readValue(cleanedJson, DisputeCreatedEvent.class);

            log.info("Received dispute-created event: {}", event);
            paymentService.markTransactionAsDisputed(event.getTransactionReference());

            // ✅ Acknowledge the message and remove it from PEL (disappears in XPENDING)
//            stringRedisTemplate.opsForStream().acknowledge(GROUP, message); //null pointer on template

        } catch (Exception e) {
            log.error("Failed to process Redis event {}", message, e);
        }
    }
}
