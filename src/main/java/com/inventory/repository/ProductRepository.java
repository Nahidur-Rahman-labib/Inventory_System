package com.inventory.repository;

import com.inventory.entity.Product;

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
        return em.createQuery(
                "SELECT p FROM Product p",
                Product.class
        ).getResultList();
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
}