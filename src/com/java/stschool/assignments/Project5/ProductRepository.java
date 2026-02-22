package com.java.stschool.assignments.Project5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

public class ProductRepository {


    ArrayList<Product> productArrayList = new ArrayList<>();

    public void loadProducts(String[] productsData) {
        for (String productdata : productsData) {
//          System.out.println(productdata);
            String[] split = productdata.split(",");
            Product product = new Product();
            product.setId(split[0]);
            product.setName(split[1]);
            product.setPrice(Double.parseDouble(split[2]));
            product.setDiscountPercentage(Float.parseFloat(split[3]));
            productArrayList.add(product);
        }
    }

    //CRUD METHODS
    void save(Product product) {
        productArrayList.add(product);
    }

    ArrayList<Product> getAll() {
        System.out.println("---------------------------------------");
        for (Product producto : productArrayList) {
            System.out.println(producto);
        }
        System.out.println("Get all the Products is suceffully");
        System.out.println("-----------------------------------------------");
        return productArrayList;
    }

    Product getProductById(String id) {
        System.out.println("Id  : " + id);
        Product productById = null;
        for (Product product : productArrayList) {
            if (product.getId().equals(id))
                productById = product;
        }
        return productById;
    }

    public boolean update(Product product) {
        Iterator<Product> iterator = productArrayList.iterator();
        while (iterator.hasNext()) {
            Product existingOrder = iterator.next();
            if (existingOrder.getId().equals(product.getId())) {
                iterator.remove();
                productArrayList.add(product);

                return true;
            }
        }
        return false;
    }

    public  void sortByPriceAscending() {
        productArrayList.sort(new Comparator<Product>() {
            @Override
            public int compare(Product product1, Product product2) {
                return Double.compare(product1.getPrice(), product2.getPrice());
            }
        });
    }
    public  void  sortByPriceDescending(){
        productArrayList.sort(new Comparator<Product>() {
            @Override
            public int compare(Product product3, Product product4) {
                return Double.compare(product4.getPrice(),product3.getPrice());
            }
        });
    }

}
