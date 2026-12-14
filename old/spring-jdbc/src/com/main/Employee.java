package com.main;

import org.springframework.jdbc.core.JdbcTemplate;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public class Employee {

    JdbcTemplate jdbcTemplate;

    public Employee(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    //insert
    public void insertData(int id, String name, String address){
        String sql="INSERT INTO student (id,name,address) VALUES(?,?,?)";
        int row = jdbcTemplate.update(sql, id, name, address);
        System.out.println(row+" - data inserted successfully");
    }
    
    //read
    public void readData(){
        String sql="SELECT * FROM student";
        List<Map<String, Object>> maps = jdbcTemplate.queryForList(sql);
        for (Map<String,Object> e : maps){
            for (Map.Entry<String,Object> e1 : e.entrySet()){
                System.out.println(e1.getKey()+"-"+e1.getValue());
            }
            System.out.println();
        }
    }

    //update
    public void updateData(int id, String name, String address){
        String sql="UPDATE student SET name=?, address=? WHERE id=?";
        int row = jdbcTemplate.update(sql, name, address, id);
        System.out.println(row+" - data updated successfully");
    }

    //delete
    public void deleteData(int id){
        String sql="DELETE FROM student WHERE id=?";
        int row = jdbcTemplate.update(sql, id);
        System.out.println(row+" - data deleted successfully");
    }














}
