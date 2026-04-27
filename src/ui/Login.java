package ui;
import javax.swing.*;
import java.awt.*;
import dao.UserDAO;

public class Login extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, registerBtn;

    public Login() {

        setTitle("Login - Expense Tracker");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 1, 10, 10));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(loginBtn);
        add(registerBtn);

        setVisible(true);

        UserDAO userDAO = new UserDAO();

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            int userId = userDAO.login(username, password);

            if (userId != -1) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose(); // close login window
                new Dashboard(); // open dashboard
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials!");
            }
        });

        // REGISTER ACTION
        registerBtn.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            userDAO.register(username, password);

            JOptionPane.showMessageDialog(this, "Registered Successfully! Now Login.");
        });
    }
}
