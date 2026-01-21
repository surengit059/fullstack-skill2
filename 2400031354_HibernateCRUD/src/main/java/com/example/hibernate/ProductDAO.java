package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

 public static void saveProduct(Product p) {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();
  session.save(p);
  tx.commit();
  session.close();
 }

 public static Product getProduct(int id) {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Product p = session.get(Product.class, id);
  session.close();
  return p;
 }

 public static void updateProduct(Product p) {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();
  session.update(p);
  tx.commit();
  session.close();
 }

 public static void deleteProduct(int id) {
  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();
  Product p = session.get(Product.class, id);
  if(p!=null) session.delete(p);
  tx.commit();
  session.close();
 }
}
