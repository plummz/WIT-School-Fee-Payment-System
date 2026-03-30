import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class receipt extends JFrame {
    private JPanel panel1;
    private JTextField searchReceiptField;
    private JTable receiptTable;
    private JButton clearButton;
    private JButton searchButton;
    private JScrollPane receiptSP;
    private JLabel receiptNoLabel;
    private JLabel studentIdLabel;
    private JLabel studentNameLabel;
    private JLabel feeTypeLabel;
    private JLabel semesterLabel;
    private JLabel schoolYearLabel;
    private JLabel totalAmountLabel;
    private JLabel amountPaidLabel;
    private JLabel balanceLabel;
    private JLabel statusLabel;
    private JLabel dueDateLabel;
    private JLabel paymentDateLabel;
    private DefaultTableModel tableModel;

    public receipt() {
        setTitle("WIT Fee - Receipts");
        setContentPane(panel1);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);


        String[] columns = {
                "Receipt No.", "Student ID", "Student Name",
                "Fee Type", "Semester", "School Year",
                "Total Amount", "Amount Paid", "Balance",
                "Status", "Due Date", "Payment Date"
        };
        tableModel = new DefaultTableModel(columns, 0);
        receiptTable.setModel(tableModel);
        loadTableFromStorage();

        receiptTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                showSelectedRow();
            }
        });
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String keyword = searchReceiptField.getText().trim().toUpperCase();
                if (keyword.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            receipt.this,
                            "Please type a Receipt Number to search.",
                            "Empty Search",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
                boolean found = false;

                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String rowReceipt = tableModel.getValueAt(i, 0)
                            .toString().toUpperCase();
                    if (rowReceipt.equals(keyword) ||
                        rowReceipt.equals("RCP-" + keyword) ||
                        rowReceipt.contains(keyword)) {
                        receiptTable.setRowSelectionInterval(i, i);
                        showSelectedRow();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(
                            receipt.this,
                            "Receipt No. " + keyword + " was not found.",
                            "Not Found",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                searchReceiptField.setText("");
                clearDetailLabels();
                receiptTable.clearSelection();

                loadTableFromStorage();
            }
        });
    }
    private void loadTableFromStorage() {
        tableModel.setRowCount(0);
        for (String[] payment : DataStorage.getInstance().paymentList) {
            tableModel.addRow(payment);
        }
    }

    private void showSelectedRow() {
        int row = receiptTable.getSelectedRow();
        if (row == -1) return;

        receiptNoLabel   .setText("Receipt No.:    " + tableModel.getValueAt(row, 0));
        studentIdLabel   .setText("Student ID:     " + tableModel.getValueAt(row, 1));
        studentNameLabel .setText("Student Name:   " + tableModel.getValueAt(row, 2));
        feeTypeLabel     .setText("Fee Type:       " + tableModel.getValueAt(row, 3));
        semesterLabel    .setText("Semester:       " + tableModel.getValueAt(row, 4));
        schoolYearLabel  .setText("School Year:    " + tableModel.getValueAt(row, 5));
        totalAmountLabel .setText("Total Amount:   " + tableModel.getValueAt(row, 6));
        amountPaidLabel  .setText("Amount Paid:    " + tableModel.getValueAt(row, 7));
        balanceLabel     .setText("Balance:        " + tableModel.getValueAt(row, 8));
        statusLabel      .setText("Status:         " + tableModel.getValueAt(row, 9));
        dueDateLabel     .setText("Due Date:       " + tableModel.getValueAt(row, 10));
        paymentDateLabel .setText("Payment Date:   " + tableModel.getValueAt(row, 11));
    }

    private void clearDetailLabels() {
        receiptNoLabel   .setText("Receipt No.:");
        studentIdLabel   .setText("Student ID:");
        studentNameLabel .setText("Student Name:");
        feeTypeLabel     .setText("Fee Type:");
        semesterLabel    .setText("Semester:");
        schoolYearLabel  .setText("School Year:");
        totalAmountLabel .setText("Total Amount:");
        amountPaidLabel  .setText("Amount Paid:");
        balanceLabel     .setText("Balance:");
        statusLabel      .setText("Status:");
        dueDateLabel     .setText("Due Date:");
        paymentDateLabel .setText("Payment Date:");
    }
}
