/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndt.repositories.impl;

import com.ndt.hebernatedemo.HibernateUtils;
import com.ndt.pojo.Category;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author ngodo
 */
public class CategoryRepositoryImpl {
    public List<Category> getCates() {
        try(Session session = HibernateUtils.getFACTORY().openSession()){
            Query query = session.createQuery("FROM Category", Category.class);
            return query.getResultList();
        }
    }
}
