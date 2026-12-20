package service;

import java.util.ArrayList;

import model.Expense;

public class ExpenseService {
    private ArrayList<Expense> expenses = new ArrayList<Expense>();
    private int nextId = 1;

    public String createExpenseId() {
        return "EX-" + String.format("%03d", nextId++);
    }

    public boolean addExpense(Expense expense) {
        if (searchExpense(expense.getExpenseId()) != null) {
            return false;
        }
        expenses.add(expense);
        return true;
    }

    public ArrayList<Expense> getAllExpenses() {
        return new ArrayList<Expense>(expenses);
    }

    public Expense searchExpense(String id) {
        for (Expense expense : expenses) {
            if (expense.getExpenseId().equalsIgnoreCase(id)) {
                return expense;
            }
        }
        return null;
    }

    public boolean updateExpense(String id, String title, String category,
                                 double amount, String date,
                                 String paymentMethod, String note) {
        Expense expense = searchExpense(id);
        if (expense == null) return false;

        expense.setTitle(title);
        expense.setCategory(category);
        expense.setAmount(amount);
        expense.setDate(date);
        expense.setPaymentMethod(paymentMethod);
        expense.setNote(note);
        return true;
    }

    public boolean deleteExpense(String id) {
        Expense expense = searchExpense(id);
        if (expense == null) return false;
        expenses.remove(expense);
        return true;
    }

    public double getTotalSpent() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }

    public double getCategoryTotal(String category) {
        double total = 0;
        for (Expense expense : expenses) {
            if (expense.getCategory().equals(category)) {
                total += expense.getAmount();
            }
        }
        return total;
    }

    public Expense getHighestExpense() {
        Expense highest = null;
        for (Expense expense : expenses) {
            if (highest == null || expense.getAmount() > highest.getAmount()) {
                highest = expense;
            }
        }
        return highest;
    }
}
