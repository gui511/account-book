package com.example.demo.domain;

public class Budget {
    private Integer id;
    private Double budgetMoney;
    private Integer userId;

    public Budget(Double budgetMoney, Integer userId) {
        this.budgetMoney = budgetMoney;
        this.userId = userId;
    }

    //getter & setter
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Double getBudgetMoney() {
        return budgetMoney;
    }
    public void setBudgetMoney(Double budgetMoney) {
        this.budgetMoney = budgetMoney;
    }
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
