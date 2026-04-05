package com.padma_shree.finance_backend.dto;

import java.time.LocalDate;

import com.padma_shree.finance_backend.entity.enums.RecordType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FinancialRecordRequestDto {

	@Positive(message = "Amount must be greater than 0")
	private double amount;

	@NotNull(message = "Type is required")
	private RecordType type;

	@NotNull(message = "Date is required")
	private LocalDate date;

	private String category;
	private String note;

	@NotNull(message = "UserId is required")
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
