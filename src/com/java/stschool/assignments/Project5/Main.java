package com.java.stschool.assignments.Project5;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String[] productData = {
                "prod-101,Lenovo Laptop,58999.00,10.5",
                "prod-102,Dell Inspiron 15,54999.00,8.0",
                "prod-103,HP Pavilion 14,62999.00,12.0",
                "prod-104,Apple iPhone 14,79999.00,5.0",
                "prod-105,Samsung Galaxy S23,74999.00,7.5",
                "prod-106,OnePlus 11R,45999.00,9.0",
                "prod-107,Boat Rockerz Headphones,2999.00,15.0"
        };

//
//        ProductService productService = new ProductService();
//        productService.loadProducts(productData);

        ProductRepository productRepository = new ProductRepository();
        productRepository.loadProducts(productData);
        System.out.println("-----get all products-----------");

        ArrayList<Product> all = productRepository.getAll();
        for (Product product : all) {
            System.out.println(product);
        }
        System.out.println("-----order by Id------");
        Product productById = productRepository.getProductById("prod-102");
        System.out.println(productById);
        boolean updateprod = productRepository.update(new Product("prod-102", "levo", Double.parseDouble("2000.00"), Float.parseFloat("12.00")));
        System.out.println(updateprod);
        System.out.println("-----------------after updated all the products--------------");
        for (Product product : productRepository.getAll()) {
            System.out.println(product);

        }
        productRepository.sortByPriceAscending();
       productRepository.getAll();
        System.out.println("--------12121-----------");
        productRepository.sortByPriceDescending();
        productRepository.getAll();
    }
}