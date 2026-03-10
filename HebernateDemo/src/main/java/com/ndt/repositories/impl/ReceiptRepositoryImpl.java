/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndt.repositories.impl;

import com.ndt.hebernatedemo.HibernateUtils;
import com.ndt.pojo.CartItem;
import com.ndt.pojo.OrderDetail;
import com.ndt.pojo.SaleOrder;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author ngodo
 */
public class ReceiptRepositoryImpl {
    public void addReceipt(List<CartItem> Cart){
        try(Session session = HibernateUtils.getFACTORY().openSession()){
            SaleOrder s = new SaleOrder();
            s.setCreatedDate(new Date());
            s.setUserId(new UserRepositoryImpl().getUserByUsername("dhthanh"));
            session.persist(s);
            
            for(var c:Cart){
                OrderDetail o = new OrderDetail();
                o.setQuantity(c.getQuantity());
                o.setUnitPrice(c.getPrice());
                o.setProductId(new ProductRepositoryImpl().getProductById(c.getId()));
                o.setOrderId(s);
                
                session.persist(o);
            }
        }
    }
}
