package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class RecordController {

    // 内存存储
    private static List<Map<String,Object>> recordList = new ArrayList<>();
    private static int seqId = 3;

    static {
        // 初始化两条样例
        Map<String,Object> r1 = new HashMap<>();
        r1.put("id", 1);
        r1.put("date", "2026-12-05");
        r1.put("money", 25.5);
        r1.put("note", "晚饭");
        r1.put("type", "expense");
        recordList.add(r1);

        Map<String,Object> r2 = new HashMap<>();
        r2.put("id", 2);
        r2.put("date", "2026-12-05");
        r2.put("money", 3500);
        r2.put("note", "零花钱");
        r2.put("type", "income");
        recordList.add(r2);
    }

    // 获取全部记录
    @GetMapping("/records")
    public Map<String,Object> getAll() {
        Map<String,Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("data", recordList);
        return res;
    }

    // 新增
    @PostMapping("/records")
    public Map<String,Object> add(@RequestBody Map<String,Object> body) {
        Map<String,Object> item = new HashMap<>();
        item.put("id", seqId++);

        String rawDate = (String) body.get("date");
        // 把 / 换成 -
        if(rawDate != null){
            rawDate = rawDate.replace("/", "-");
        }
        item.put("date", rawDate);

        Object moneyObj = body.get("money");
        Double m;
        if (moneyObj == null) {
            throw new RuntimeException("金额不能为空！");
        }
        if (moneyObj instanceof Number) {
            m = ((Number) moneyObj).doubleValue();
        } else {
            m = Double.parseDouble(moneyObj.toString());
        }
        item.put("money", m);
        item.put("note", body.get("note"));
        item.put("category", "其他");

        // 判断类型！！！
        if(m >= 0){
            item.put("type", "income");
        }else{
            item.put("type", "expense");
        }

        recordList.add(item);

        Map<String,Object> result = new HashMap<>();
        result.put("success", true);
        result.put("msg", "添加成功");
        return result;
    }
    
 // ===== 新增！预算（兜底！不动收支！！）=====
 // 定义全局静态变量！！放在 controller 类里面！！
    private static Double budgetVal = 5000.00;

    // 获取预算
    @GetMapping("/budget")
    public Map<String,Object> getBudget(){
        Map<String,Object> res = new HashMap<>();
        res.put("code",200);
        res.put("data", budgetVal);
        return res;
    }

    // 保存预算
    @PostMapping("/budget")
    public Map<String,Object> saveBudget(@RequestBody Map<String,Object> body){
        Double num = Double.parseDouble(body.get("val").toString());
        budgetVal = num;
        Map<String,Object> res = new HashMap<>();
        res.put("code",200);
        res.put("msg","保存成功");
        res.put("data",budgetVal);
        return res;
    }

    // ===== 新增！统计报表兜底 =====
    @GetMapping("/stats/monthly")
    public Map<String,Object> getMonthlyStats(){
        Map<String,Object> res = new HashMap<>();
        List<Map<String,Object>> list = new ArrayList<>();

        Map<String,Object> m1 = new HashMap<>();
        m1.put("month","2026-12");
        m1.put("income",3525.5);
        m1.put("expense",77);
        list.add(m1);

        res.put("code",200);
        res.put("data",list);
        return res;
    }

}

