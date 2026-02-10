package com.example.financehelper.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.financehelper.service.ExpenseService;


@RestController
@RequestMapping("/expenses")
public class ExpensesController {

    private final ExpenseService expenseService;

    public ExpensesController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/process")
    public String processExpense(@RequestBody String expenseRequest) {
        return  expenseService.processMessage(expenseRequest);
    }   

    // record ExpenseRequest(BigDecimal value, String category, String description, LocalDateTime date) {}
    // record ExpenseResponse(Long id, BigDecimal value, String category, String description, LocalDateTime date) {}   
}
