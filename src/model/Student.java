package model;

public class Student extends Person {
    private String studentId;
    private double monthlyBudget;

    public Student(String studentId, String name, String email, double monthlyBudget) {
        super(name, email);
        this.studentId = studentId;
        this.monthlyBudget = monthlyBudget;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getMonthlyBudget() {
        return monthlyBudget;
    }

    public void setMonthlyBudget(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    @Override
    public String displayDetails() {
        return "Student: " + getName() + " (" + studentId + ") | Budget: " + monthlyBudget;
    }
}
