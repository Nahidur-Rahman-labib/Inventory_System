package com.inventory.service;

import com.inventory.entity.Product;
import com.inventory.repository.ProductRepository;
import com.inventory.util.DashboardResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    private ProductRepository repository;

    @Transactional
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @Transactional
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existing = repository.findById(id);

        if (existing == null) {
            return null;
        }

        existing.setName(updatedProduct.getName());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setMinimumStock(updatedProduct.getMinimumStock());
        existing.setExpiryDate(updatedProduct.getExpiryDate());

        return repository.update(existing);
    }

    @Transactional
    public void deleteProduct(Long id) {
        repository.delete(id);
    }

    // BUSINESS LOGIC

    public List<Product> getExpiredProducts() {

        return repository.findAll().stream().filter(product ->
                        product.getExpiryDate().isBefore(LocalDate.now())).toList();
    }

    public List<Product> getExpiringProducts() {

        LocalDate nextWeek = LocalDate.now().plusDays(7);

        return repository.findAll()
                .stream().filter(product ->
                        !product.getExpiryDate().isBefore(LocalDate.now())
                                &&
                                !product.getExpiryDate().isAfter(nextWeek)).toList();
    }

    public List<Product> getLowStockProducts() {

        return repository.findAll().stream().filter(product ->
                        product.getQuantity() < product.getMinimumStock()).toList();
    }

    public Long countProducts() {
        return (long) repository.findAll().size();
    }

    //GET -- DASHBOARD
    public DashboardResponse getDashboardData() {

        DashboardResponse response =
                new DashboardResponse();

        response.setTotalProducts(
                countProducts());

        response.setExpiredProducts(
                getExpiredProducts().size());

        response.setLowStockProducts(
                getLowStockProducts().size());

        return response;
    }
}