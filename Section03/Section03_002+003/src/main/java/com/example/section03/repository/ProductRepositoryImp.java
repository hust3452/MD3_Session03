package com.example.section03.repository;

import com.example.section03.model.Product;
import com.example.section03.util.productManagementDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImp implements ProductRepository {
    @Override
    public List<Product> findAll() {
        Connection conn=null;
        CallableStatement callSt = null;
        List<Product> productList =null;

        try {
            conn = productManagementDB.openConnection();
            callSt  = conn.prepareCall("{call find_all()}");
            ResultSet rs = callSt.executeQuery();
            productList = new ArrayList<Product>();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setDesc(rs.getString("descriptions"));
                product.setImage(rs.getString("image"));
                productList.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            productManagementDB.closeConnection(conn,callSt);
        }
        return productList;
    }

    @Override
    public boolean addProduct(Product product) {
        Connection conn = null;
        CallableStatement callSt = null;
        try{
            conn = productManagementDB.openConnection();
            callSt=conn.prepareCall("{call add_new_pj(?,?,?,?)}");
            callSt.setInt(1, product.getId());
            callSt.setString(2, product.getName());
            callSt.setString(3, product.getDesc());
            callSt.setString(4, product.getImage());
            callSt.executeUpdate();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            productManagementDB.closeConnection(conn,callSt);
        }
        return false;
    }

    @Override
    public List<Product> deleteProduct(int id) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = productManagementDB.openConnection();
            callSt  = conn.prepareCall("{call delete_pj(?)}");
            callSt.setInt(1, id);
            callSt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            productManagementDB.closeConnection(conn,callSt);
        }
        return null;
    }

    @Override
    public boolean updateProduct(Product product) {
        Connection conn = null;
        CallableStatement callSt = null;
        try{
            conn = productManagementDB.openConnection();
            callSt=conn.prepareCall("{call update_pj(?,?,?,?)}");
            callSt.setInt(1, product.getId());
            callSt.setString(2, product.getName());
            callSt.setString(3, product.getDesc());
            callSt.setString(4, product.getImage());
            callSt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            productManagementDB.closeConnection(conn,callSt);
        }
        return false;
    }
}
