package com.inventory.controller;

import com.inventory.entity.Product;
import com.inventory.service.ProductService;

import com.inventory.util.DashboardResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {

    @Inject
    private ProductService service;

    @POST
    public Product create(Product product) {
        return service.saveProduct(product);
    }

    @GET
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @GET
    @Path("/expired")
    public List<Product> getExpiredProducts() {
        return service.getExpiredProducts();
    }

    @GET
    @Path("/expiring")
    public List<Product> getExpiringProducts() {
        return service.getExpiringProducts();
    }

    @GET
    @Path("/low-stock")
    public List<Product> getLowStockProducts() {
        return service.getLowStockProducts();
    }

    @PUT
    @Path("/{id}")
    public Product update(
            @PathParam("id") Long id,
            Product product) {

        return service.updateProduct(id, product);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.deleteProduct(id);
    }

    @GET
    @Path("/dashboard")
    public DashboardResponse getDashboard() {
        return service.getDashboardData();
    }
}