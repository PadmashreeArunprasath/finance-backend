package com.padma_shree.finance_backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.padma_shree.finance_backend.entity.FinancialRecord;
import com.padma_shree.finance_backend.service.FinancialRecordService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private FinancialRecordService financialRecordService;

    // 🔹 Summary
    @GetMapping("/summary")
    public Map<String, Double> getSummary() {
        return financialRecordService.getSummary();
    }

    // 🔹 Category-wise
    @GetMapping("/category")
    public Map<String, Double> getCategorySummary() {
        return financialRecordService.getCategorySummary();
    }

    // 🔹 Recent activity
    @GetMapping("/recent")
    public List<FinancialRecord> getRecentRecords() {
        return financialRecordService.getRecentRecords();
    }

    // 🔹 Monthly trends
    @GetMapping("/monthly")
    public Map<Integer, Double> getMonthlySummary() {
        return financialRecordService.getMonthlySummary();
    }
}
