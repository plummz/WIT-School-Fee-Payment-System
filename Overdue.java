import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Overdue extends JFrame {
    private JPanel panel1;
    private JButton refreshButton;
    private JButton addPenatlyButton;
    private JTable overdueTable;
    private JLabel overdueCountLabel;
    private JLabel totalBalanceLabel;
    private JLabel totalPenaltyLabel;
    private JLabel totalDueLabel;
    private DefaultTableModel tableModel;

    public Overdue() {
        setTitle("WIT Fee - Overdue");
        setContentPane(panel1);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {
                "Student ID", "Student Name", "Fee Type",
                "Semester", "School Year",
                "Total Amount", "Amount Paid", "Balance",
                "Penalty (1%)", "Total Due",
                "Due Date", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        overdueTable.setModel(tableModel);

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadOverdueRecords();
                JOptionPane.showMessageDialog(null, "Table refreshed.");
            }
        });

        addPenatlyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = overdueTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please click on a row in the table first.",
                            "No Selection",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                double balance;
                try {
                    balance = Double.parseDouble(
                            tableModel.getValueAt(selectedRow, 7).toString()
                    );
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Could not read balance.");
                    return;
                }

                double penalty  = Math.round(balance * 0.01 * 100.0) / 100.0;
                double totalDue = Math.round((balance + penalty) * 100.0) / 100.0;

                tableModel.setValueAt(String.valueOf(penalty),  selectedRow, 8);
                tableModel.setValueAt(String.valueOf(totalDue), selectedRow, 9);
                tableModel.setValueAt("Overdue",                selectedRow, 11);

                updateSummaryLabels();

                JOptionPane.showMessageDialog(
                        null,
                        "1% Penalty applied: " + penalty
                                + "\nNew Total Due: " + totalDue
                );
            }
        });
    }

    private void loadOverdueRecords() {
        tableModel.setRowCount(0);

        for (String[] payment : DataStorage.getInstance().paymentList) {
            String status = payment[9];

            if (!status.equals("Paid")) {
                double balance;
                try {
                    balance = Double.parseDouble(payment[8]);
                } catch (NumberFormatException ex) {
                    balance = 0;
                }

                double penalty  = 0;
                double totalDue = balance;

                tableModel.addRow(new Object[]{
                        payment[1],
                        payment[2],
                        payment[3],
                        payment[4],
                        payment[5],
                        payment[6],
                        payment[7],
                        String.valueOf(balance),
                        String.valueOf(penalty),
                        String.valueOf(totalDue),
                        payment[10],
                        status
                });
            }
        }

        updateSummaryLabels();
    }

    private void updateSummaryLabels() {
        int count        = tableModel.getRowCount();
        double totalBal  = 0;
        double totalPen  = 0;
        double totalDue  = 0;

        for (int i = 0; i < count; i++) {
            try {
                totalBal += Double.parseDouble(tableModel.getValueAt(i, 7).toString());
                totalPen += Double.parseDouble(tableModel.getValueAt(i, 8).toString());
                totalDue += Double.parseDouble(tableModel.getValueAt(i, 9).toString());
            } catch (NumberFormatException ex) {
            }
        }

        overdueCountLabel.setText("Overdue Records: " + count);
        totalBalanceLabel.setText("Total Balance: "   + totalBal);
        totalPenaltyLabel.setText("Total Penalty: "   + totalPen);
        totalDueLabel.setText("Grand Total Due: " + totalDue);
    }
}