package com.mzansifleet.core.dao.repository;

import com.mzansifleet.core.dao.entity.Member;
import com.mzansifleet.core.domain.Customer;
import com.mzansifleet.core.mapper.CustomerMapper;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import javax.persistence.PersistenceException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.mzansifleet.core.util.HibernateUtil.getSessionFactory;

@Repository
public class CustomerDaoImpl implements CustomerDAO{

    private final CustomerMapper customerMapper;

//    /// Inject - Hibernate Session Factory which is responsible for:
//    /// - Holding the database connection configuration (from hibernate.cfg.xml or application.properties)
//    /// - Creating and managing Hibernate Session objects.
//    /// - Caching compiled mappings of entities (e.g., entity-to-table, property-to-column mappings).
//    private final SessionFactory hibernateSessionFactory; //no longer used - since not using Spring ORM

    public CustomerDaoImpl(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    @Override
    public Customer createCustomer(Customer customer){
        //1. convert domain to entity
        Member member = customerMapper.mapDomainToEntity(customer);

        //2. save entity
        /** Hibernate session handles:
         *  - CRUD operations (save, update, delete, get, etc.)
         *  - Managing the first-level cache
         *  - Executing HQL/SQL queries
         *  - Synchronizing changes with the database (via flush())
        **/
        Session session = getSessionFactory().openSession();

        Transaction transaction = session.beginTransaction();
//        session.save(member); //Hibernate thinks the child entity (account) already exists (because PK is manually set - not generated value)
//                              and tries UPDATE instead of INSERT. Use persist(parent) → explicitly tells Hibernate both parent
//                              and child are new entities, forcing INSERT for all
        session.persist(member);

        try {
            transaction.commit();//where the query is actually on run on the DB changes are persisted.
        } catch (PersistenceException ex) {
            System.out.println("DB throws a SQLException here, hibernate converts it to ConstraintViolationException then wrap it to PersistenceException.");
            throw ex;
        }finally {
            session.close();
        }

        //3. convert entity response to domain
        Customer customerResponse = customerMapper.mapEntityToDomain(member);

        //4. return domain object
        return customerResponse;
    }

    @Override
    public Optional<Customer> getCustomer(String id) {

        //1. query customer
        Session session = getSessionFactory().openSession();

        Member member = session.get(Member.class, id);
        if (member == null){
            return Optional.empty();
        }

        session.close();

        //2. convert entity to domain
        Customer customer = customerMapper.mapEntityToDomain(member);

        //3. return domain object
        return Optional.of(customer);
    }

    @Override
    public Customer updateCustomer(String id, Customer customer) {

        //1. convert domain to entity
        Member member = customerMapper.mapDomainToEntity(customer);

        //2. call the db
        Session session = getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Member existing_member = session.get(Member.class, id);

        if (existing_member != null){
            existing_member.setName(member.getName());
            existing_member.setSurname(member.getSurname());
            existing_member.setCellNumber(member.getCellNumber());
            existing_member.setEmail(member.getEmail());

            session.update(existing_member);
        }else {
            session.save(member);
        }

        transaction.commit();
        session.close();

        //3. convert entity response to domain
        Customer response = customerMapper.mapEntityToDomain(member);

        //4. return domain object
        return response;
    }

    @Override
    public List<Customer> getCustomers() {
        //1. call database
        Session session = getSessionFactory().openSession();

        /**
         * Criteria API
         * - createCriteria() method is deprecated, and is completely removed in Hibernate 6
         * - JPA standard introduced a new type-safe Criteria API (via CriteriaBuilder, CriteriaQuery, etc.)
         */
        Criteria criteria = session.createCriteria(Member.class);
        List<Member> members = criteria.list();

        session.close();

        //2. convert entity to domain
        List<Customer> customers = new ArrayList<>();
        members.forEach(
                member -> {
                    Customer customer = customerMapper.mapEntityToDomain(member);
                    customers.add(customer);
                }
        );

        //3. return
        return customers;
    }

}
