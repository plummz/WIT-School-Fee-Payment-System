import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class login extends JFrame {
    private JPanel panel1;
    private JPasswordField pass;
    private JTextField user;
    private JButton button1;
    private JLabel error;

    public login() {
        setTitle("Registration");
        setContentPane(panel1);
        setSize(400, 400);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        button1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String userF = user.getText();
                String passF = new String(pass.getPassword());

                if (userF.equals("admin") && passF.equals("@1234")) {
                    JOptionPane.showMessageDialog(login.this, "Log-in Successful!");

                    systemdashboard dashboard = new systemdashboard();
                    dashboard.setVisible(true);

                    SwingUtilities.getWindowAncestor(button1).dispose();

                } else {
                    error.setText("Invalid Username or password.");
                }
            }
        });
    }

    public static void main(String[] args) {
        new login();
    }
}
