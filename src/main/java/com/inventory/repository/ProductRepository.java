package com.inventory.repository;

import com.inventory.entity.Product;
import java.time.LocalDate;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@ApplicationScoped
public class ProductRepository {

    @PersistenceContext
    private EntityManager em;

    public Product save(Product product) {
        em.persist(product);
        return product;
    }

    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM Product p",
                Product.class).getResultList();
    }

    public Product findById(Long id) {
        return em.find(Product.class, id);
    }

    public Product update(Product product) {
        return em.merge(product);
    }

    public void delete(Long id) {

        Product product = findById(id);

        if (product != null) {
            em.remove(product);
        }
    }

    public List<Product> getExpiredProducts() {

        return em.createQuery(
                "SELECT p FROM Product p " +
                        "WHERE p.expiryDate < CURRENT_DATE",
                Product.class
        ).getResultList();
    }

    public List<Product> getLowStockProducts() {

        return em.createQuery(
                "SELECT p FROM Product p " +
                        "WHERE p.quantity < p.minimumStock",
                Product.class
        ).getResultList();
    }

    public List<Product> getExpiringProducts(LocalDate nextWeek) {

        return em.createQuery(
                        "SELECT p FROM Product p " +
                                "WHERE p.expiryDate <= :nextWeek " +
                                "AND p.expiryDate >= CURRENT_DATE",
                        Product.class
                )
                .setParameter("nextWeek", nextWeek)
                .getResultList();
    }
}