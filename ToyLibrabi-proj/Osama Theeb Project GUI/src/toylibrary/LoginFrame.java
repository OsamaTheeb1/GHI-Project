package toylibrary;

import javax.swing.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Toy Library Login");
        setSize(320, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("Toy Library System");
        lblTitle.setBounds(95, 10, 150, 25);
        add(lblTitle);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(30, 50, 80, 25);
        add(lblUser);

        final JTextField txtUser = new JTextField();
        txtUser.setBounds(120, 50, 140, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 90, 80, 25);
        add(lblPass);

        final JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(120, 90, 140, 25);
        add(txtPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(110, 135, 90, 30);
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                String username = txtUser.getText();
                String password = new String(txtPass.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    MainFrame main = new MainFrame();
                    main.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }
            }
        });
    }

    public static void main(String[] args) {
        LoginFrame login = new LoginFrame();
        login.setVisible(true);
    }
}
