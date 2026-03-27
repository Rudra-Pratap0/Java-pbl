import javax.swing.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn;

    public LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 100, 20);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(120, 30, 120, 20);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 100, 20);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(120, 70, 120, 20);
        add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(90, 110, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = new String(passField.getPassword());

                if (user.equals("admin") && pass.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Admin Login Success");
                } else {
                    JOptionPane.showMessageDialog(null, "User Login");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame();
            }
        });
    }
}

