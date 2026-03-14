package com.example.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Sorting Queries
        sortProductsByPriceAscending(session);
        sortProductsByPriceDescending(session);
        sortProductsByQuantityDescending(session);

        // Pagination Queries
        getFirstThreeProducts(session);
        getNextThreeProducts(session);

        session.close();
        factory.close();
    }

    // Sort Products by Price (Ascending)
    public static void sortProductsByPriceAscending(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\nProducts Sorted by Price ASC:");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Sort Products by Price (Descending)
    public static void sortProductsByPriceDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\nProducts Sorted by Price DESC:");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Sort Products by Quantity (Highest First)
    public static void sortProductsByQuantityDescending(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        Query<Product> query = session.createQuery(hql, Product.class);
        List<Product> products = query.list();

        System.out.println("\nProducts Sorted by Quantity:");

        for (Product p : products) {
            System.out.println(p.getName() + " - Quantity: " + p.getQuantity());
        }
    }

    // Pagination - First 3 Products
    public static void getFirstThreeProducts(Session session) {

        String hql = "FROM Product p";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);   // start from first row
        query.setMaxResults(3);    // fetch 3 records

        List<Product> products = query.list();

        System.out.println("\nFirst 3 Products:");

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Pagination - Next 3 Products
    public static void getNextThreeProducts(Session session) {

        String hql = "FROM Product p";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(3);   // skip first 3
        query.setMaxResults(3);    // fetch next 3

        List<Product> products = query.list();

        System.out.println("\nNext 3 Products:");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}