package com.example.demo.domain;
import java.util.Date;

public class Record {
    private Integer id;
    private String type;
    private Double money;
    private String note;
    private Date createTime;
    private Integer userId;

    public Record(String type, Double money, String note, Integer userId) {
        this.type = type;
        this.money = money;
        this.note = note;
        this.userId = userId;
    }

    //getter & setter
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public Double getMoney() {
        return money;
    }
    public void setMoney(Double money) {
        this.money = money;
    }
    public String getNote() {
        return note;
    }
    public void setNote(String note) {
        this.note = note;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
