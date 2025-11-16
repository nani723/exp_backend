package com.example.expense.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.expense.repository.ExpenseRepository;
import com.example.expense.model.Expense;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin
public class ExpenseController {
    private final ExpenseRepository repo;
    public ExpenseController(ExpenseRepository repo) { this.repo = repo; }
    @GetMapping public List<Expense> all(){ return repo.findAll(); }
    @PostMapping public Expense create(@RequestBody Expense e){ return repo.save(e); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
