import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class ExpenseTracker extends JFrame {
    private List<Expense> expenses;
    private JTextField expenseField, amountField, categoryField;
    private JLabel totalLabel;
    private double totalExpenses;

    public ExpenseTracker() {
        expenses = new ArrayList<>();
        totalExpenses = 0;

        setTitle("Expense Tracker");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        JLabel expenseLabel = new JLabel("Expense:");
        add(expenseLabel);

        expenseField = new JTextField();
        add(expenseField);

        JLabel amountLabel = new JLabel("Amount:");
        add(amountLabel);

        amountField = new JTextField();
        add(amountField);

        JLabel categoryLabel = new JLabel("Category:");
        add(categoryLabel);

        categoryField = new JTextField();
        add(categoryField);

        JButton addButton = new JButton("Add Expense");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addExpense();
            }
        });
        add(addButton);

        totalLabel = new JLabel("Total Expenses: $" + totalExpenses);
        add(totalLabel);

        setVisible(true);
    }

    private void addExpense() {
        String name = expenseField.getText();
        double amount = Double.parseDouble(amountField.getText());
        String category = categoryField.getText();

        expenses.add(new Expense(name, amount, category));
        totalExpenses += amount;
        totalLabel.setText("Total Expenses: $" + totalExpenses);

        // Clear fields
        expenseField.setText("");
        amountField.setText("");
        categoryField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ExpenseTracker();
            }
        });
    }
}

class Expense {
    private String name;
    private double amount;
    private String category;

    public Expense(String name, double amount, String category) {
        this.name = name;
        this.amount = amount;
        this.category = category;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
}
