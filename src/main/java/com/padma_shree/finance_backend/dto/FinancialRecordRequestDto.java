package com.padma_shree.finance_backend.dto;

import java.time.LocalDate;

import com.padma_shree.finance_backend.entity.enums.RecordType;


public class FinancialRecordRequestDto {

	private double amount;
	private RecordType type;
	private String category;
	private LocalDate date;
	private String note;
	private Long userId;
	
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public RecordType getType() {
		return type;
	}
	public void setType(RecordType type) {
		this.type = type;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long user) {
		this.userId = user;
	}

}
