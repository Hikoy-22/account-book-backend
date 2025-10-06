package org.example.accounting.service;

import org.example.accounting.dto.ExpenseDto;
import org.example.accounting.model.*;
import org.example.accounting.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户未找到"));
    }

    public Expense addExpense(ExpenseDto dto) {
        User user = getCurrentUser();
        Expense e = new Expense();
        e.setAmount(dto.getAmount());
        e.setType(dto.getType());
        e.setCategory(dto.getCategory());
        e.setDate(dto.getDate());
        e.setRemark(dto.getRemark());
        e.setUser(user);
        return expenseRepository.save(e);
    }

    public List<Expense> getAllExpenses() {
        User user = getCurrentUser();
        return expenseRepository.findByUser(user);
    }

    public List<Expense> getExpensesBetween(LocalDate start, LocalDate end) {
        User user = getCurrentUser();
        return expenseRepository.findByUserAndDateBetween(user, start, end);
    }

    public void deleteExpense(Long id) {
        // 你可以先校验该 id 是否属于当前用户，再删除
        expenseRepository.deleteById(id);
    }
}

