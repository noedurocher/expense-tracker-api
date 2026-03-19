package com.expensetracker.expense_tracker.service;

import com.expensetracker.expense_tracker.model.Expense;
import com.expensetracker.expense_tracker.model.User;
import com.expensetracker.expense_tracker.repository.ExpenseRepository;
import com.expensetracker.expense_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository=userRepository;
    }

    public List<Expense> getAllExpenses(){
        return expenseRepository.findAll();
    }
    public List<Expense> getUserExpenses(User user) {
        return expenseRepository.findByUser(user);
    }

    public Expense createExpense(Expense expense){
        return expenseRepository.save(expense);
    }
    public Expense getExpenseById(Long id){
        return expenseRepository.findById(id).orElseThrow(()-> new RuntimeException("Expense not found"));
    }

    public void deleteExpense(Long id){
        expenseRepository.deleteById(id);
    }
}
