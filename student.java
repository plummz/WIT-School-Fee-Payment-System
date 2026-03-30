import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class student extends JFrame {
    private JPanel panel1;
    private JTextField studentIdField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField sectionField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField guardianField;
    private JComboBox courseCombo;
    private JComboBox statusCombo;
    private JComboBox yearLevelCombo;
    private JButton saveButton;
    private JButton clearButton;
    private JButton deleteButton;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    public student() {
        setTitle("WIT Fee - Students");
        setContentPane(panel1);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        courseCombo.addItem("BSIT");
        courseCombo.addItem("BSCS");
        courseCombo.addItem("BSA");
        courseCombo.addItem("BSBA");
        courseCombo.addItem("BSED");
        courseCombo.addItem("BSHM");
        courseCombo.addItem("BSECE");

        yearLevelCombo.addItem("1st Year");
        yearLevelCombo.addItem("2nd Year");
        yearLevelCombo.addItem("3rd Year");
        yearLevelCombo.addItem("4th Year");

        statusCombo.addItem("Enrolled");
        statusCombo.addItem("Irregular");
        statusCombo.addItem("LOA");
        String[] columns = {
                "Student ID", "First Name", "Last Name",
                "Course", "Year Level", "Section",
                "Contact", "Email", "Guardian", "Status"
        };
        tableModel = new DefaultTableModel(columns, 0);
        studentTable.setModel(tableModel);

        loadTableFromStorage();

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String studentId = studentIdField.getText().trim();
                String firstName = firstNameField.getText().trim();
                String lastName  = lastNameField.getText().trim();
                String course    = courseCombo.getSelectedItem().toString();
                String yearLevel = yearLevelCombo.getSelectedItem().toString();
                String section   = sectionField.getText().trim();
                String contact   = contactField.getText().trim();
                String email     = emailField.getText().trim();
                String guardian  = guardianField.getText().trim();
                String status    = statusCombo.getSelectedItem().toString();


                if (studentId.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            student.this,
                            "Student ID, First Name, and Last Name are required.",
                            "Missing Fields",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }


                for (String[] existing : DataStorage.getInstance().studentList) {
                    if (existing[0].equals(studentId)) {
                        JOptionPane.showMessageDialog(
                                student.this,
                                "Student ID " + studentId + " already exists.",
                                "Duplicate ID",
                                JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }
                }


                String[] newStudent = {
                        studentId, firstName, lastName,
                        course, yearLevel, section,
                        contact, email, guardian, status
                };
                DataStorage.getInstance().studentList.add(newStudent);


                tableModel.addRow(newStudent);

                JOptionPane.showMessageDialog(student.this, "Student saved successfully!");
                clearFields();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
        clearFields();
            }
        });
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = studentTable.getSelectedRow();

                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(
                            student.this,
                            "Please click on a student row first.",
                            "No Selection",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                int choice = JOptionPane.showConfirmDialog(
                        student.this,
                        "Are you sure you want to delete this student?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {

                    DataStorage.getInstance().studentList.remove(selectedRow);

                    tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(student.this, "Student deleted.");
                }
            }
        });
    }


private void loadTableFromStorage() {
    tableModel.setRowCount(0);
    for (String[] student : DataStorage.getInstance().studentList) {
        tableModel.addRow(student);
    }
}


private void clearFields() {
    studentIdField.setText("");
    firstNameField.setText("");
    lastNameField.setText("");
    sectionField.setText("");
    contactField.setText("");
    emailField.setText("");
    guardianField.setText("");
    courseCombo.setSelectedIndex(0);
    yearLevelCombo.setSelectedIndex(0);
    statusCombo.setSelectedIndex(0);
}
}

