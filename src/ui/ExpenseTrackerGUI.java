package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Expense;
import model.Student;
import service.ExpenseService;

public class ExpenseTrackerGUI extends JFrame {
    private JTextField txtId = new JTextField();
    private JTextField txtStudentId = new JTextField();
    private JTextField txtName = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtBudget = new JTextField();
    private JTextField txtTitle = new JTextField();
    private JTextField txtAmount = new JTextField();
    private JTextField txtDate = new JTextField();
    private JTextField txtNote = new JTextField();

    private JComboBox<String> cmbCategory =
        new JComboBox<String>(new String[] {
            "Food", "Transport", "Education", "Shopping",
            "Bills", "Entertainment", "Other"
        });

    private JComboBox<String> cmbPayment =
        new JComboBox<String>(new String[] {
            "Cash", "bKash", "Nagad", "Card"
        });

    private DefaultTableModel tableModel;
    private JTable expenseTable;
    private ExpenseService expenseService = new ExpenseService();

    public ExpenseTrackerGUI() {
        setTitle("Personal Expense Tracker");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel("PERSONAL EXPENSE TRACKER", SwingConstants.CENTER);
        heading.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 25));

        JPanel form = new JPanel(new GridLayout(11, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Expense Information"));

        addField(form, "Expense ID (for search/update/delete):", txtId);
        addField(form, "Student ID:", txtStudentId);
        addField(form, "Student Name:", txtName);
        addField(form, "Student Email:", txtEmail);
        addField(form, "Monthly Budget (BDT):", txtBudget);
        addField(form, "Expense Title:", txtTitle);
        form.add(new JLabel("Category:"));
        form.add(cmbCategory);
        addField(form, "Amount (BDT):", txtAmount);
        addField(form, "Date (dd/MM/yyyy):", txtDate);
        form.add(new JLabel("Payment Method:"));
        form.add(cmbPayment);
        addField(form, "Note (optional):", txtNote);

        String[] columns = {
            "Expense ID", "Student", "Title", "Category",
            "Amount", "Date", "Payment"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        expenseTable = new JTable(tableModel);
        expenseTable.setAutoCreateRowSorter(true);
        JScrollPane tableScroll = new JScrollPane(expenseTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Expense List"));

        JButton btnAdd = new JButton("Add Expense");
        JButton btnSearch = new JButton("Search");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSummary = new JButton("Show Summary");
        JButton btnClear = new JButton("Clear");

        JPanel buttons = new JPanel();
        buttons.add(btnAdd);
        buttons.add(btnSearch);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnSummary);
        buttons.add(btnClear);

        JPanel center = new JPanel(new GridLayout(1, 2, 10, 10));
        center.add(form);
        center.add(tableScroll);

        setLayout(new BorderLayout(10, 10));
        add(heading, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addExpense());
        btnSearch.addActionListener(e -> searchExpense());
        btnUpdate.addActionListener(e -> updateExpense());
        btnDelete.addActionListener(e -> deleteExpense());
        btnSummary.addActionListener(e -> showSummary());
        btnClear.addActionListener(e -> clearFields());

        expenseTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && expenseTable.getSelectedRow() >= 0) {
                loadSelectedExpense();
            }
        });

        setVisible(true);
    }

    private void addField(JPanel panel, String label, JTextField field) {
        panel.add(new JLabel(label));
        panel.add(field);
    }

    private void addExpense() {
        if (!validateFields(false)) return;

        String id = expenseService.createExpenseId();
        Student student = new Student(
            txtStudentId.getText().trim(),
            txtName.getText().trim(),
            txtEmail.getText().trim(),
            Double.parseDouble(txtBudget.getText().trim())
        );

        Expense expense = new Expense(
            id, student,
            txtTitle.getText().trim(),
            cmbCategory.getSelectedItem().toString(),
            Double.parseDouble(txtAmount.getText().trim()),
            txtDate.getText().trim(),
            cmbPayment.getSelectedItem().toString(),
            txtNote.getText().trim()
        );

        expenseService.addExpense(expense);
        refreshTable();
        txtId.setText(id);
        JOptionPane.showMessageDialog(this, "Expense added. Your Expense ID is " + id);
    }

    private void searchExpense() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            showMessage("Enter an Expense ID to search.");
            return;
        }

        Expense expense = expenseService.searchExpense(id);
        if (expense == null) {
            showMessage("Expense not found.");
            return;
        }

        showExpense(expense);
        showMessage("Expense found.");
    }

    private void updateExpense() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage("Enter or select an Expense ID first.");
            return;
        }
        if (!validateFields(true)) return;

        boolean updated = expenseService.updateExpense(
            txtId.getText().trim(),
            txtTitle.getText().trim(),
            cmbCategory.getSelectedItem().toString(),
            Double.parseDouble(txtAmount.getText().trim()),
            txtDate.getText().trim(),
            cmbPayment.getSelectedItem().toString(),
            txtNote.getText().trim()
        );

        if (updated) {
            refreshTable();
            showMessage("Expense updated successfully.");
        } else {
            showMessage("Expense not found.");
        }
    }

    private void deleteExpense() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            showMessage("Enter or select an Expense ID first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this, "Delete expense " + id + "?", "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            if (expenseService.deleteExpense(id)) {
                refreshTable();
                clearFields();
                showMessage("Expense deleted.");
            } else {
                showMessage("Expense not found.");
            }
        }
    }

    private void showSummary() {
        if (expenseService.getAllExpenses().isEmpty()) {
            showMessage("No expense added yet.");
            return;
        }

        double total = expenseService.getTotalSpent();
        StringBuilder sb = new StringBuilder();
        sb.append("Total Spent: ").append(String.format("%.2f", total)).append(" BDT\n");

        try {
            double budget = Double.parseDouble(txtBudget.getText().trim());
            double remaining = budget - total;
            sb.append("Monthly Budget: ").append(String.format("%.2f", budget)).append(" BDT\n");
            if (remaining >= 0) {
                sb.append("Remaining: ").append(String.format("%.2f", remaining)).append(" BDT\n");
            } else {
                sb.append("Over Budget By: ").append(String.format("%.2f", -remaining)).append(" BDT\n");
            }
        } catch (NumberFormatException ex) {
            sb.append("Monthly Budget: not entered\n");
        }

        sb.append("\nCategory Wise:\n");
        for (int i = 0; i < cmbCategory.getItemCount(); i++) {
            String category = cmbCategory.getItemAt(i);
            double categoryTotal = expenseService.getCategoryTotal(category);
            if (categoryTotal > 0) {
                sb.append(category).append(": ")
                  .append(String.format("%.2f", categoryTotal)).append("\n");
            }
        }

        Expense highest = expenseService.getHighestExpense();
        sb.append("\nHighest Expense: ").append(highest.getTitle())
          .append(" (").append(String.format("%.2f", highest.getAmount())).append(")");

        JOptionPane.showMessageDialog(this, sb.toString(), "Expense Summary",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean validateFields(boolean updating) {
        if (txtStudentId.getText().trim().isEmpty()
                || txtName.getText().trim().isEmpty()
                || txtEmail.getText().trim().isEmpty()
                || txtBudget.getText().trim().isEmpty()
                || txtTitle.getText().trim().isEmpty()
                || txtAmount.getText().trim().isEmpty()
                || txtDate.getText().trim().isEmpty()) {
            showMessage("Please fill in all required fields.");
            return false;
        }
        if (updating && txtId.getText().trim().isEmpty()) {
            showMessage("Expense ID is required.");
            return false;
        }
        if (!txtEmail.getText().trim().contains("@")) {
            showMessage("Enter a valid email address.");
            return false;
        }
        if (!txtDate.getText().trim().matches("\\d{2}/\\d{2}/\\d{4}")) {
            showMessage("Date must be in dd/MM/yyyy format.");
            return false;
        }
        try {
            double amount = Double.parseDouble(txtAmount.getText().trim());
            double budget = Double.parseDouble(txtBudget.getText().trim());
            if (amount <= 0 || budget < 0) {
                showMessage("Amount must be greater than 0 and budget cannot be negative.");
                return false;
            }
        } catch (NumberFormatException ex) {
            showMessage("Amount and budget must be numbers.");
            return false;
        }
        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Expense expense : expenseService.getAllExpenses()) {
            Object[] row = {
                expense.getExpenseId(),
                expense.getOwner().getName(),
                expense.getTitle(),
                expense.getCategory(),
                String.format("%.2f", expense.getAmount()),
                expense.getDate(),
                expense.getPaymentMethod()
            };
            tableModel.addRow(row);
        }
    }

    private void loadSelectedExpense() {
        int row = expenseTable.convertRowIndexToModel(expenseTable.getSelectedRow());
        String id = tableModel.getValueAt(row, 0).toString();
        Expense expense = expenseService.searchExpense(id);
        if (expense != null) showExpense(expense);
    }

    private void showExpense(Expense expense) {
        txtId.setText(expense.getExpenseId());
        txtStudentId.setText(expense.getOwner().getStudentId());
        txtName.setText(expense.getOwner().getName());
        txtEmail.setText(expense.getOwner().getEmail());
        txtBudget.setText(String.valueOf(expense.getOwner().getMonthlyBudget()));
        txtTitle.setText(expense.getTitle());
        cmbCategory.setSelectedItem(expense.getCategory());
        txtAmount.setText(String.valueOf(expense.getAmount()));
        txtDate.setText(expense.getDate());
        cmbPayment.setSelectedItem(expense.getPaymentMethod());
        txtNote.setText(expense.getNote());
    }

    private void clearFields() {
        txtId.setText("");
        txtStudentId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtBudget.setText("");
        txtTitle.setText("");
        txtAmount.setText("");
        txtDate.setText("");
        txtNote.setText("");
        cmbCategory.setSelectedIndex(0);
        cmbPayment.setSelectedIndex(0);
        expenseTable.clearSelection();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
