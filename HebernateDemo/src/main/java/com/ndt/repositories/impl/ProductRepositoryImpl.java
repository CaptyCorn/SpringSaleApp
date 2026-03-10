/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndt.repositories.impl;

import com.ndt.hebernatedemo.HibernateUtils;
import com.ndt.pojo.Product;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;

/**
 *
 * @author ngodo
 */
public class ProductRepositoryImpl {

    private static final int PAGE_SIZE = 5;

    public List<Product> getPros(Map<String, String> params) {
        try (Session session = HibernateUtils.getFACTORY().openSession()) {
            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Product> q = builder.createQuery(Product.class);
            Root<Product> root = q.from(Product.class);
            q.select(root);

            List<Predicate> predicates = new ArrayList<>();
            if (params != null) {
                String kw = params.get("kw");
                if (kw != null && !kw.isEmpty()) {
                    predicates.add(builder.like(root.get("name"), String.format("%%%s%%", kw)));
                }

                String fromPrice = params.get("fromPrice");
                if (fromPrice != null && !fromPrice.isEmpty()) {
                    predicates.add(builder.greaterThanOrEqualTo(root.get("price"), fromPrice));
                }

                String toPrice = params.get("toPrice");
                if (toPrice != null && !toPrice.isEmpty()) {
                    predicates.add(builder.lessThanOrEqualTo(root.get("price"), toPrice));
                }

                String categoryId = params.get("category_id");
                if (categoryId != null && !categoryId.isEmpty()) {
                    predicates.add(builder.equal(root.get("category").as(Integer.class), categoryId));
                }
            }
            q.where(predicates.toArray(Predicate[]::new));

            Query query = session.createQuery(q);
            if (params != null) {
                int page = Integer.parseInt(params.getOrDefault("page", "1"));
                int start = (page - 1) * PAGE_SIZE;

                query.setMaxResults(PAGE_SIZE);
                query.setFirstResult(start);
            }

            return query.getResultList();
        }
    }

    public Product getProductById(int id) {
        try (Session session = HibernateUtils.getFACTORY().openSession()) {
            return session.get(Product.class, id);
        }
    }

    public void addOrUpdateCart(Product p) {
        try (Session session = HibernateUtils.getFACTORY().openSession()) {
            if (p.getId() != null) {
                session.merge(p);
            } else {
                session.persist(p);
            }
        }
    }
    
    public void deleteProduct(int id){
        try (Session session = HibernateUtils.getFACTORY().openSession()) {
            Product p = this.getProductById(id);
            session.remove(p);
        }
    }
}
