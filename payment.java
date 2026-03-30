import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

public class payment extends JFrame {
    private JPanel panel1;
    private JTextField studentIdField;
    private JTextField studentNameField;
    private JTextField totalAmountField;
    private JTextField amountPaidField;
    private JTextField dueDateField;
    private JTextField paymentDateField;
    private JComboBox feeTypeCombo;
    private JComboBox semesterCombo;
    private JComboBox schoolYearCombo;
    private JTable paymentTable;
    private JButton computeButton;
    private JButton saveButton;
    private JButton clearButton;
    private JLabel balanceLabel;
    private JLabel statusLabel;
    private JTextField notesField;
    private DefaultTableModel tableModel;

    public payment() {
        setTitle("WIT Fee - Payments");
        setContentPane(panel1);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        feeTypeCombo.addItem("Tuition");
        feeTypeCombo.addItem("Miscellaneous");
        feeTypeCombo.addItem("Laboratory");
        feeTypeCombo.addItem("Library");
        feeTypeCombo.addItem("ID/Registration");
        feeTypeCombo.addItem("Other");

        semesterCombo.addItem("1st Semester");
        semesterCombo.addItem("2nd Semester");
        semesterCombo.addItem("Summer");

        schoolYearCombo.addItem("2023-2024");
        schoolYearCombo.addItem("2024-2025");
        schoolYearCombo.addItem("2025-2026");

        String[] columns = {
                "Receipt No.", "Student ID", "Student Name",
                "Fee Type", "Semester", "School Year",
                "Total Amount", "Amount Paid", "Balance",
                "Status", "Due Date", "Payment Date"
        };

        tableModel = new DefaultTableModel(columns, 0);
        paymentTable.setModel(tableModel);

        computeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String totalStr = totalAmountField.getText().trim();
                String paidStr  = amountPaidField.getText().trim();
                if (totalStr.isEmpty() || paidStr.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter Total Amount and Amount Paid first.",
                            "Missing Fields",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                double totalAmount;
                double amountPaid;
                try {
                    totalAmount = Double.parseDouble(totalStr);
                    amountPaid  = Double.parseDouble(paidStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Total Amount and Amount Paid must be numbers only.",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                double balance = totalAmount - amountPaid;

                String status;
                if (amountPaid >= totalAmount) {
                    status = "Paid";
                } else if (amountPaid > 0) {
                    status = "Partial";
                } else {
                    status = "Unpaid";
                }

                balanceLabel.setText("Balance: " + balance);
                statusLabel.setText("Status: " + status);
            }
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String studentId  = studentIdField.getText().trim();
                String studentName = studentNameField.getText().trim();
                String feeType    = feeTypeCombo.getSelectedItem().toString();
                String semester   = semesterCombo.getSelectedItem().toString();
                String schoolYear = schoolYearCombo.getSelectedItem().toString();
                String totalStr   = totalAmountField.getText().trim();
                String paidStr    = amountPaidField.getText().trim();
                String dueDate    = dueDateField.getText().trim();
                String payDate    = paymentDateField.getText().trim();

                if (studentId.isEmpty() || totalStr.isEmpty() || paidStr.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Student ID, Total Amount, and Amount Paid are required.",
                            "Missing Fields",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                double totalAmount;
                double amountPaid;
                try {
                    totalAmount = Double.parseDouble(totalStr);
                    amountPaid  = Double.parseDouble(paidStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Total Amount and Amount Paid must be numbers only.",
                            "Invalid Input",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                double balance = totalAmount - amountPaid;

                String status;
                if (amountPaid >= totalAmount) {
                    status = "Paid";
                } else if (amountPaid > 0) {
                    status = "Partial";
                } else {
                    status = "Unpaid";
                }

                String receiptNo = "RCP-" + DataStorage.getInstance().receiptCounter;
                DataStorage.getInstance().receiptCounter++;

                String[] newPayment = {
                        receiptNo,
                        studentId,
                        studentName,
                        feeType,
                        semester,
                        schoolYear,
                        String.valueOf(totalAmount),
                        String.valueOf(amountPaid),
                        String.valueOf(balance),
                        status,
                        dueDate,
                        payDate
                };

                DataStorage.getInstance().paymentList.add(newPayment);

                tableModel.addRow(newPayment);

                JOptionPane.showMessageDialog(
                        null,
                        "Payment saved!\nReceipt No: " + receiptNo
                );

                clearFields();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }

    private void loadTableFromStorage() {
        tableModel.setRowCount(0);
        for (String[] payment : DataStorage.getInstance().paymentList) {
            tableModel.addRow(payment);
        }
    }

    private void clearFields() {
        studentIdField.setText("");
        studentNameField.setText("");
        totalAmountField.setText("");
        amountPaidField.setText("");
        dueDateField.setText("");
        paymentDateField.setText("");
        notesField.setText("");
        balanceLabel.setText("Balance: ");
        statusLabel.setText("Status: ");
        feeTypeCombo.setSelectedIndex(0);
        semesterCombo.setSelectedIndex(0);
        schoolYearCombo.setSelectedIndex(0);
    }
}