package com.padma_shree.finance_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.padma_shree.finance_backend.entity.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long>{
	
	//  Total Income
    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'INCOME'")
    Double getTotalIncome();

    //  Total Expense
    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'EXPENSE'")
    Double getTotalExpense();

    //  Category-wise totals
    @Query("SELECT r.category, SUM(r.amount) FROM FinancialRecord r GROUP BY r.category")
    List<Object[]> getCategoryTotals();

    //  Recent records (latest 5)
    List<FinancialRecord> findTop5ByOrderByDateDesc();

    //  Monthly totals
    @Query("SELECT MONTH(r.date), SUM(r.amount) FROM FinancialRecord r GROUP BY MONTH(r.date)")
    List<Object[]> getMonthlyTotals();
}
