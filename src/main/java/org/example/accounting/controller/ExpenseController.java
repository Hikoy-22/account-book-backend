package org.example.accounting.controller;

import org.example.accounting.dto.ExpenseDto;
import org.example.accounting.model.Expense;
import org.example.accounting.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense(@RequestBody ExpenseDto dto) {
        Expense e = expenseService.addExpense(dto);
        return ResponseEntity.ok(e);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Expense>> getAll() {
        List<Expense> list = expenseService.getAllExpenses();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/between")
    public ResponseEntity<List<Expense>> getBetween(
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {
        List<Expense> list = expenseService.getExpensesBetween(start, end);
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok("删除成功");
    }
}

