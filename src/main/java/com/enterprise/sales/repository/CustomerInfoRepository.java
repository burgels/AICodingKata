package com.enterprise.sales.repository;

import com.enterprise.sales.model.CustomerInfoEntity;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CustomerInfoRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public List<CustomerInfoEntity> findAll() {
        TypedQuery<CustomerInfoEntity> query = entityManager.createQuery(
            "SELECT c FROM CustomerInfoEntity c", CustomerInfoEntity.class);
        return query.getResultList();
    }
    
    public CustomerInfoEntity findById(Long id) {
        return entityManager.find(CustomerInfoEntity.class, id);
    }
    
    public void save(CustomerInfoEntity entity) {
        if (entity.getCustId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }
    
    public void delete(CustomerInfoEntity entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
    }
    
    public CustomerInfoEntity findByCustomerCodeRef(String customerCodeRef) {
        TypedQuery<CustomerInfoEntity> query = entityManager.createQuery(
            "SELECT c FROM CustomerInfoEntity c WHERE c.customerCodeRef = :customerCodeRef", 
            CustomerInfoEntity.class);
        query.setParameter("customerCodeRef", customerCodeRef);
        List<CustomerInfoEntity> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    
    public List<CustomerInfoEntity> findByTerritoryRegionCode(String territoryRegionCode) {
        TypedQuery<CustomerInfoEntity> query = entityManager.createQuery(
            "SELECT c FROM CustomerInfoEntity c WHERE c.territoryRegionCode = :territoryRegionCode", 
            CustomerInfoEntity.class);
        query.setParameter("territoryRegionCode", territoryRegionCode);
        return query.getResultList();
    }
    
    public List<CustomerInfoEntity> findByAccountStatusCode(String accountStatusCode) {
        TypedQuery<CustomerInfoEntity> query = entityManager.createQuery(
            "SELECT c FROM CustomerInfoEntity c WHERE c.accountStatusCode = :accountStatusCode", 
            CustomerInfoEntity.class);
        query.setParameter("accountStatusCode", accountStatusCode);
        return query.getResultList();
    }
    
    @Deprecated
    public void oldCustomerMethod() {
    }
}