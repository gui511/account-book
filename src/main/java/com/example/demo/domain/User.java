package com.example.demo.domain;
import java.util.ArrayList;
import java.util.List;

public class User {
    private Integer id;
    private String username;
    private String password;
    private List<Record> records;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        records = new ArrayList<>();
    }

    //getter & setter
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public void addRecord(Record r){
        records.add(r);
    }
    public List<Record> getRecords() {
        return records;
    }
}

