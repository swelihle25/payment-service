package com.mzansifleet.core.dao.repository;

import com.mzansifleet.core.dao.entity.PaymentEntity;
import com.mzansifleet.core.domain.Payment;
import com.mzansifleet.core.mapper.PaymentMapper;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Component;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.mzansifleet.core.util.HibernateUtil.getSessionFactory;

@RequiredArgsConstructor
@Component
public class PaymentDAOImpl implements PaymentDAO {

    private final PaymentMapper paymentMapper;

    @Override
    public Optional<Payment> getPayment(String transactionId) {

        //1. call DB
        Session session = getSessionFactory().openSession();

        PaymentEntity paymentEntity;
        try {
            //using Criteria API (type-safe)
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<PaymentEntity> cq = cb.createQuery(PaymentEntity.class);
            Root<PaymentEntity> root = cq.from(PaymentEntity.class);
            cq.select(root).where(cb.equal(root.get("transactionReference"), transactionId));

            paymentEntity = session.createQuery(cq).uniqueResult();
            if (paymentEntity == null) return Optional.empty();
        } finally {
            session.close();
        }

        //2. convert entity to domain
        Payment payment = paymentMapper.mapEntityToDomain(paymentEntity);

        //3. return domain response
        return Optional.of(payment);
    }

    @Override
    public List<Payment> getPaymentsForCustomerAccount(String customerAccount, String status) {

        //1. call DB
        Session session = getSessionFactory().openSession();

        List<PaymentEntity> paymentsList;
        try {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<PaymentEntity> cq = cb.createQuery(PaymentEntity.class);
            Root<PaymentEntity> root = cq.from(PaymentEntity.class);

            List<Predicate> predicates = new ArrayList<>();
            // always filter by account
            predicates.add(cb.equal(root.get("sourceAccount"), customerAccount));

            // add status filter only if provided
            if (status != null && !status.isEmpty()) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            // apply predicates
            cq.select(root).where(predicates.toArray(new Predicate[0]));

            paymentsList = session.createQuery(cq).getResultList();
        } finally {
            session.close();
        }

        //2. convert entities to domain
        List<Payment> payments = paymentsList.stream()
                .map(paymentMapper::mapEntityToDomain)
                .collect(Collectors.toList());

        //3. return domain response
        return payments;
    }

    @Override
    public Optional<PaymentEntity> retrievePayment(String transactionReference) {

        Session session = getSessionFactory().openSession();

        PaymentEntity paymentEntity;
        try {
            //using Criteria API (type-safe)
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<PaymentEntity> cq = cb.createQuery(PaymentEntity.class);
            Root<PaymentEntity> root = cq.from(PaymentEntity.class);
            cq.select(root).where(cb.equal(root.get("transactionReference"), transactionReference));

            paymentEntity = session.createQuery(cq).uniqueResult();
            if (paymentEntity == null) return Optional.empty();
        } finally {
            session.close();
        }

        return Optional.of(paymentEntity);
    }

    @Override
    public PaymentEntity updatePayment(PaymentEntity updatedPayment) {

        Session session = getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            PaymentEntity merged = (PaymentEntity) session.merge(updatedPayment);
            tx.commit();
            return merged;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }


}
