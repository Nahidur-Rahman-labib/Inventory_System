package com.inventory.scheduler;

import com.inventory.entity.Product;
import com.inventory.service.ProductService;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.inject.Inject;

import java.util.List;

@Singleton
public class ExpiryChecker {

    @Inject
    private ProductService service;

    @Schedule(hour = "*", minute = "*", second = "10", persistent = false)
    public void checkExpiredProducts() {

        List<Product> expiredProducts =
                service.getExpiredProducts();

        System.out.println(
                "Expired Products: "
                        + expiredProducts.size()
        );

        expiredProducts.forEach(product -> System.out.println(
                        product.getName()
                                + " is expired."
                )
        );
    }
}