package com.example.hibernate;

public class MainApp {
 public static void main(String[] args) {

  Product p1 = new Product("Laptop","Dell i5",55000,10);
  Product p2 = new Product("Mobile","Samsung",25000,20);

  ProductDAO.saveProduct(p1);
  ProductDAO.saveProduct(p2);

  Product p = ProductDAO.getProduct(1);
  System.out.println(p);

  if(p!=null){
   p.setPrice(52000);
   p.setQuantity(8);
   ProductDAO.updateProduct(p);
  }

  ProductDAO.deleteProduct(2);

  System.out.println("CRUD Operations Completed");
 }
}
