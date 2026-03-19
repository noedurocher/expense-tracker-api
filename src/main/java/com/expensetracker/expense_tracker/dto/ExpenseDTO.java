package com.expensetracker.expense_tracker.dto;

import com.expensetracker.expense_tracker.model.Expense;

public class ExpenseDTO {

    private Long id;
    private String description;
    private double amount;
    private String category;

    // constructors
    public ExpenseDTO() {}

    public ExpenseDTO(Long id, String description, double amount, String category) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public static ExpenseDTO fromEntity(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory()
        );
    }
}
