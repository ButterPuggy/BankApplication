import javax.swing.*;
import java.awt.event.*;

public class BankApplication {

    double balance = 0;

    JFrame frame;
    JPanel panel;
    JTextField startField;
    JTextField amountField;
    JLabel label;
    JButton setBalanceBtn, depositBtn, withdrawBtn, exitBtn;

    public BankApplication() {

        frame = new JFrame("Bank Application");
        panel = new JPanel();

        startField = new JTextField(10);
        amountField = new JTextField(10);

        label = new JLabel("Balance: $0.00");

        setBalanceBtn = new JButton("Set Balance");
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        exitBtn = new JButton("Exit");

        setBalanceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    balance = Double.parseDouble(startField.getText());
                    updateLabel();
                    startField.setText("");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid starting balance");
                }
            }
        });

        depositBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double amount = getAmount();

                if (amount > 0) {
                    balance += amount;
                    updateLabel();
                } else if (amount == 0) {
                    JOptionPane.showMessageDialog(frame, "Enter an amount greater than 0");
                }
            }
        });

        withdrawBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double amount = getAmount();

                if (amount > balance) {
                    JOptionPane.showMessageDialog(frame, "Not enough money");
                } else if (amount > 0) {
                    balance -= amount;
                    updateLabel();
                } else if (amount == 0) {
                    JOptionPane.showMessageDialog(frame, "Enter an amount greater than 0");
                }
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Final Balance: $" + String.format("%.2f", balance));
                System.exit(0);
            }
        });

        panel.add(new JLabel("Starting Balance:"));
        panel.add(startField);
        panel.add(setBalanceBtn);

        panel.add(new JLabel("Deposit/Withdraw Amount:"));
        panel.add(amountField);

        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(exitBtn);

        panel.add(label);

        frame.add(panel);
        frame.setSize(360, 230);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public double getAmount() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            amountField.setText("");
            return amount;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number");
            return -1;
        }
    }

    public void updateLabel() {
        label.setText("Balance: $" + String.format("%.2f", balance));
    }

    public static void main(String[] args) {
        new BankApplication();
    }
}