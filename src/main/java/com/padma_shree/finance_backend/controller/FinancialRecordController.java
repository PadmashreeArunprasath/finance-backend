package com.padma_shree.finance_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.padma_shree.finance_backend.dto.FinancialRecordRequestDto;
import com.padma_shree.finance_backend.entity.FinancialRecord;
import com.padma_shree.finance_backend.service.FinancialRecordService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService financialRecordService;

    // CREATE (Admin only)
    @PostMapping
    public FinancialRecord createRecord(@RequestParam Long userId,
                                       @Valid  @RequestBody FinancialRecordRequestDto record) {
        return financialRecordService.createRecord(userId, record);
    }

    // GET ALL (Analyst + Admin)
    @GetMapping
    public List<FinancialRecord> getAllRecords(@RequestParam Long userId) {
        return financialRecordService.getAllRecords(userId);
    }

    // GET BY ID (Analyst + Admin)
    @GetMapping("/{id}")
    public FinancialRecord getRecordById(@RequestParam Long userId,
                                         @PathVariable Long id) {
        return financialRecordService.getRecordById(userId, id);
    }

    // UPDATE (Admin only)
    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@RequestParam Long userId,
                                        @PathVariable Long id,
                                        @Valid @RequestBody FinancialRecordRequestDto dto) {
        return financialRecordService.updateRecord(userId, id, dto);
    }

    // DELETE (Admin only)
    @DeleteMapping("/{id}")
    public String deleteRecord(@RequestParam Long userId,
                               @PathVariable Long id) {
        financialRecordService.deleteRecord(userId, id);
        return "Record deleted successfully";
    }
    

    @GetMapping("/paginated")
    public Page<FinancialRecord> getPaginatedRecords(
            @RequestParam Long userId,
            @RequestParam int page,
            @RequestParam int size) {

        return financialRecordService.getRecords(userId, page, size);
    }
}