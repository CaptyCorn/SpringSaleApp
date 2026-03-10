/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndt.repositories.impl;

import com.ndt.hebernatedemo.HibernateUtils;
import com.ndt.pojo.OrderDetail;
import com.ndt.pojo.Product;
import com.ndt.pojo.SaleOrder;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author ngodo
 */
public class StatsRepositoryImpl {
    public List<Object[]> statsRevenueByProduct(){
        try(Session session = HibernateUtils.getFACTORY().openSession()){
            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query = builder.createQuery(Object[].class);
            
            Root root = query.from(OrderDetail.class);
            
            Join<OrderDetail, Product> join = root.join("productId", JoinType.RIGHT);
            query.multiselect(join.get("id"), join.get("name"), 
                    builder.sum(builder.prod(root.get("unitPrice"), root.get("quantity"))));
            query.groupBy(join.get("id"));
            
            Query q = session.createQuery(query);
            return q.getResultList();
        }
    }
    
    public List<Object[]> statsRevenueByTime(String time, int year) {
        try(Session session = HibernateUtils.getFACTORY().openSession()) {
            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query = builder.createQuery(Object[].class);
            
            Root root = query.from(OrderDetail.class);
            
            Join<OrderDetail, SaleOrder> join = root.join("orderId", JoinType.RIGHT);
            query.multiselect(builder.function(time, Integer.class, join.get("createdDate")), 
                    builder.sum(builder.prod(root.get("unitPrice"), root.get("quantity"))));
            query.where(builder.equal(builder.function("YEAR", Integer.class, join.get("createdDate")), year));
            query.groupBy(builder.function(time, Integer.class, join.get("createdDate")));
            
            Query q = session.createQuery(query);
            return q.getResultList();
            
        }
    }
}
