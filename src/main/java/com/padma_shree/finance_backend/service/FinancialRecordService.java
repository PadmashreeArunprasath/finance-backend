package com.padma_shree.finance_backend.service;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.padma_shree.finance_backend.dto.FinancialRecordRequestDto;
import com.padma_shree.finance_backend.entity.FinancialRecord;
import com.padma_shree.finance_backend.entity.User;
import com.padma_shree.finance_backend.entity.enums.Role;
import com.padma_shree.finance_backend.repository.FinancialRecordRepository;
import com.padma_shree.finance_backend.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class FinancialRecordService {

    @Autowired
    private FinancialRecordRepository financialRecordRepository;

    @Autowired
    private UserRepository userRepository;

    // Helper method (cleaner code)
    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    // CREATE RECORD (Admin only)
    public FinancialRecord createRecord(Long userId, FinancialRecordRequestDto dto) {

        User user = getUserOrThrow(userId);

        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        FinancialRecord record = new FinancialRecord();
        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNote(dto.getNote());
        record.setUser(user);

        return financialRecordRepository.save(record);
    }

    //  GET ALL RECORDS (Analyst + Admin)
    public List<FinancialRecord> getAllRecords(Long userId) {

        User user = getUserOrThrow(userId);

        if (user.getRole() == Role.VIEWER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        return financialRecordRepository.findAll();
    }

    // GET RECORD BY ID (Analyst + Admin)
    public FinancialRecord getRecordById(Long userId, Long id) {

        User user = getUserOrThrow(userId);

        if (user.getRole() == Role.VIEWER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        return financialRecordRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
    }

    // 🔹 UPDATE RECORD (Admin only)
    public FinancialRecord updateRecord(Long userId, Long id, FinancialRecordRequestDto dto) {

        User user = getUserOrThrow(userId);

        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        FinancialRecord record = financialRecordRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));

        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNote(dto.getNote());
        record.setUser(user);

        return financialRecordRepository.save(record);
    }

    // DELETE RECORD (Admin only)
    public void deleteRecord(Long userId, Long id) {

        User user = getUserOrThrow(userId);

        if (user.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        if (!financialRecordRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }

        financialRecordRepository.deleteById(id);
    }

    // SUMMARY
    public Map<String, Double> getSummary() {

        Double income = financialRecordRepository.getTotalIncome();
        Double expense = financialRecordRepository.getTotalExpense();

        if (income == null) income = 0.0;
        if (expense == null) expense = 0.0;

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", income);
        result.put("totalExpense", expense);
        result.put("netBalance", income - expense);

        return result;
    }

    // 🔹 CATEGORY SUMMARY
    public Map<String, Double> getCategorySummary() {

        List<Object[]> results = financialRecordRepository.getCategoryTotals();

        Map<String, Double> map = new HashMap<>();

        for (Object[] row : results) {
            map.put((String) row[0], (Double) row[1]);
        }

        return map;
    }

    // 🔹 RECENT RECORDS
    public List<FinancialRecord> getRecentRecords() {
        return financialRecordRepository.findTop5ByOrderByDateDesc();
    }

    // 🔹 MONTHLY SUMMARY
    public Map<Integer, Double> getMonthlySummary() {

        List<Object[]> results = financialRecordRepository.getMonthlyTotals();

        Map<Integer, Double> map = new HashMap<>();

        for (Object[] row : results) {
            map.put((Integer) row[0], (Double) row[1]);
        }

        return map;
    }
    

    public Page<FinancialRecord> getRecords(Long userId, int page, int size) {

        User user = getUserOrThrow(userId);

        if (user.getRole() == Role.VIEWER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        Pageable pageable = PageRequest.of(page, size);
        return financialRecordRepository.findAll(pageable);
    }
}