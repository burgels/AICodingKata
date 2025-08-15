package com.enterprise.sales.repository;

import com.enterprise.sales.model.SalesDataEntity;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.Date;
import java.util.List;

@Repository
public class SalesDataRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public List<SalesDataEntity> findAll() {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s", SalesDataEntity.class);
        return query.getResultList();
    }
    
    public SalesDataEntity findById(Long id) {
        return entityManager.find(SalesDataEntity.class, id);
    }
    
    public void save(SalesDataEntity entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }
    
    public void delete(SalesDataEntity entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
    }
    
    public List<SalesDataEntity> findBySalesDateBetween(Date startDate, Date endDate) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.salesDate >= :startDate AND s.salesDate <= :endDate", 
            SalesDataEntity.class);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByRegionCode(String regionCode) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.regionCode = :regionCode", 
            SalesDataEntity.class);
        query.setParameter("regionCode", regionCode);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByStatusCode(String statusCode) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.statusCode = :statusCode", 
            SalesDataEntity.class);
        query.setParameter("statusCode", statusCode);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByCustomerRefId(String customerRefId) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.customerRefId = :customerRefId", 
            SalesDataEntity.class);
        query.setParameter("customerRefId", customerRefId);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByRegionCodeAndStatusCodeAndSalesDateBetween(
            String regionCode, String statusCode, Date startDate, Date endDate) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.regionCode = :regionCode AND s.statusCode = :statusCode AND s.salesDate >= :startDate AND s.salesDate <= :endDate", 
            SalesDataEntity.class);
        query.setParameter("regionCode", regionCode);
        query.setParameter("statusCode", statusCode);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByRegionCodeAndSalesDateBetween(
            String regionCode, Date startDate, Date endDate) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.regionCode = :regionCode AND s.salesDate >= :startDate AND s.salesDate <= :endDate", 
            SalesDataEntity.class);
        query.setParameter("regionCode", regionCode);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByStatusCodeAndSalesDateBetween(
            String statusCode, Date startDate, Date endDate) {
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(
            "SELECT s FROM SalesDataEntity s WHERE s.statusCode = :statusCode AND s.salesDate >= :startDate AND s.salesDate <= :endDate", 
            SalesDataEntity.class);
        query.setParameter("statusCode", statusCode);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }
    
    public List<SalesDataEntity> findByCustomerRefIdAndInvoiceRef(String customerRefId, String invoiceRef) {
        String queryStr = "SELECT s FROM SalesDataEntity s WHERE s.customerRefId = :customerRefId";
        if (invoiceRef == null) {
            queryStr += " AND s.invoiceRef IS NULL";
        } else {
            queryStr += " AND s.invoiceRef = :invoiceRef";
        }
        
        TypedQuery<SalesDataEntity> query = entityManager.createQuery(queryStr, SalesDataEntity.class);
        query.setParameter("customerRefId", customerRefId);
        if (invoiceRef != null) {
            query.setParameter("invoiceRef", invoiceRef);
        }
        return query.getResultList();
    }
    
    @Deprecated
    public List<SalesDataEntity> legacyFindMethod(String param) {
        return null;
    }
    
    @Deprecated
    public void oldSaveMethod(SalesDataEntity entity, String extraParam) {
    }
}