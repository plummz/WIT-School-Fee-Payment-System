import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class systemdashboard extends JFrame {
    private JPanel panel1;
    private JButton addStudentButton;
    private JButton recordPaymentButton;
    private JButton viewOverdueButton;
    private JButton viewReceiptsButton;
    private JButton dashboardButton;
    private JButton studentsButton;
    private JButton paymentsButton;
    private JButton receiptsButton;
    private JButton overdueButton;
    private JButton logOutButton;
    private JLabel totS;
    private JLabel paidR;
    private JLabel UnpaidO;
    private JLabel TotalC;

    public systemdashboard() {
        setTitle("WIT Fee - Dashboard");
        setContentPane(panel1);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        dashboardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateStats();
                JOptionPane.showMessageDialog(null, "You are on the Dashboard.");
            }
        });

        studentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                student s = new student();
                        s.setVisible(true);

                        s.addWindowListener(new java.awt.event.WindowAdapter(){
                            @Override
                            public void windowClosed(java.awt.event.WindowEvent e) {
                                updateStats();
                            }
                        });
            }
        });

        paymentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                payment p = new payment();
                p.setVisible(true);

                p.addWindowListener(new java.awt.event.WindowAdapter(){
                    @Override
                    public void windowClosed(java.awt.event.WindowEvent e) {

                        updateStats();
                    }
                });
            }
        });
        receiptsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new receipt().setVisible(true);
            }
        });
        overdueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Overdue().setVisible(true);
            }
        });
        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new student().setVisible(true);
            }
        });
        recordPaymentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                payment p = new payment();
                p.setVisible(true);

                p.addWindowListener(new java.awt.event.WindowAdapter(){
                    @Override
                    public void windowClosed(java.awt.event.WindowEvent e) {
                        updateStats();
                    }
                });
            }
        });
        viewOverdueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Overdue().setVisible(true);
            }
        });
        viewReceiptsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new receipt().setVisible(true);
            }

        });
        logOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to log out?",
                        "Log Out",
                        JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    new login().setVisible(true);
                    dispose();
                }
            }
        });
    }

    private void updateStats() {

        int totalStudents = DataStorage.getInstance().studentList.size();
        int paidCount = 0;
        int unpaidCount = 0;
        double totalCollected = 0;

        for (String[] payment : DataStorage.getInstance().paymentList) {
            String status = payment[9]; // index 9 = Status
            if (status.equals("Paid")) {
                paidCount++;
            } else {
                unpaidCount++;
            }

            try {
                totalCollected += Double.parseDouble(payment[7]);
            } catch (NumberFormatException ex) {

            }
        }


        totS.setText(String.valueOf(totalStudents));
        paidR.setText(String.valueOf(paidCount));
        UnpaidO.setText(String.valueOf(unpaidCount));
        TotalC.setText(String.valueOf(totalCollected));
    }

    public static void main(String[] args) {

        new systemdashboard();
    }
}
