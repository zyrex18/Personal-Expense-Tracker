package model;

public class Expense {
    private String expenseId;
    private Student owner;
    private String title;
    private String category;
    private double amount;
    private String date;
    private String paymentMethod;
    private String note;

    public Expense(String expenseId, Student owner, String title, String category,
                   double amount, String date, String paymentMethod, String note) {
        this.expenseId = expenseId;
        this.owner = owner;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.paymentMethod = paymentMethod;
        this.note = note;
    }

    public String getExpenseId() { return expenseId; }
    public Student getOwner() { return owner; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getNote() { return note; }

    public void setOwner(Student owner) { this.owner = owner; }
    public void setTitle(String title) { this.title = title; }
    public void setCategory(String category) { this.category = category; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(String date) { this.date = date; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setNote(String note) { this.note = note; }
}
