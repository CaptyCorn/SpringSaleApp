/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ndt.hebernatedemo;

import com.ndt.pojo.User;
import com.ndt.repositories.impl.CategoryRepositoryImpl;
import com.ndt.repositories.impl.ProductRepositoryImpl;
import com.ndt.repositories.impl.StatsRepositoryImpl;
import com.ndt.repositories.impl.UserRepositoryImpl;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author ngodo
 */
public class HebernateDemo {

    public static void main(String[] args) {
        CategoryRepositoryImpl c = new CategoryRepositoryImpl();
        c.getCates().forEach(a -> System.out.println(a.getName()));
        System.err.println("-----------");
        
        Map<String, String> params = new HashMap<>();
//        params.put("kw", "i");
//        params.put("page", "2");
        params.put("category_id", "2");
                
        ProductRepositoryImpl p = new ProductRepositoryImpl();
        p.getPros(params).forEach(t -> System.out.printf("%d - %s - %d\n",
                t.getId(), t.getName(), t.getPrice()));
        System.err.println("-----------");

        StatsRepositoryImpl stats = new StatsRepositoryImpl();
//        stats.statsRevenueByProduct().forEach(stat -> System.out.printf("%d - %s - %d\n", stat[0], stat[1], stat[2]));
        stats.statsRevenueByTime("DAY", 2020).forEach(stat -> System.out.printf("%d - %d\n", stat[0], stat[1]));
        
        UserRepositoryImpl user = new UserRepositoryImpl();
        User u = user.getUserByUsername("dhthanh");
        System.out.printf("%s - %s\n", u.getLastName(), u.getFirstName());
    }
}
