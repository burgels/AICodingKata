package com.enterprise.sales.repository;

import com.enterprise.sales.model.InvoiceItemData;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class InvoiceItemRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public List<InvoiceItemData> findAll() {
        TypedQuery<InvoiceItemData> query = entityManager.createQuery(
            "SELECT i FROM InvoiceItemData i", InvoiceItemData.class);
        return query.getResultList();
    }
    
    public InvoiceItemData findById(Long id) {
        return entityManager.find(InvoiceItemData.class, id);
    }
    
    public void save(InvoiceItemData entity) {
        if (entity.getItemId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }
    
    public void delete(InvoiceItemData entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
    }
    
    public List<InvoiceItemData> findByInvoiceNumberRef(String invoiceNumberRef) {
        TypedQuery<InvoiceItemData> query = entityManager.createQuery(
            "SELECT i FROM InvoiceItemData i WHERE i.invoiceNumberRef = :invoiceNumberRef", 
            InvoiceItemData.class);
        query.setParameter("invoiceNumberRef", invoiceNumberRef);
        return query.getResultList();
    }
    
    public List<InvoiceItemData> findByProductIdentifier(String productIdentifier) {
        TypedQuery<InvoiceItemData> query = entityManager.createQuery(
            "SELECT i FROM InvoiceItemData i WHERE i.productIdentifier = :productIdentifier", 
            InvoiceItemData.class);
        query.setParameter("productIdentifier", productIdentifier);
        return query.getResultList();
    }
    
    public List<InvoiceItemData> findByFinalLineTotalIsNull() {
        TypedQuery<InvoiceItemData> query = entityManager.createQuery(
            "SELECT i FROM InvoiceItemData i WHERE i.finalLineTotal IS NULL", 
            InvoiceItemData.class);
        return query.getResultList();
    }
    
    @Deprecated
    public void legacyInvoiceItemMethod() {
    }
}