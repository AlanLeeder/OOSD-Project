import javax.swing.*;
import java.awt.*;

public class LogInGUI {

    public LogInGUI(JFrame frame) {

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173, 216, 230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel headerLabel = new JLabel("Login To Your Account");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 26));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        gbc.gridx = 0;
        mainPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField emailField = new JTextField(15);
        mainPanel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        mainPanel.add(passwordField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        JButton loginButton = new JButton("Login");
        mainPanel.add(loginButton, gbc);

        gbc.gridx = 1;
        JButton backButton = new JButton("Back");
        mainPanel.add(backButton, gbc);

        frame.add(mainPanel);
        frame.revalidate();

        backButton.addActionListener(e -> new OpeningGUI(frame));
        loginButton.addActionListener(e -> {

            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter all details",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Login login = new Login();
                User user = login.loginUser(email, password);

                if (user != null) {

                    LoggedInUser.setUser(user.getId());

                    JOptionPane.showMessageDialog(frame, "Login Successful!");

                    new Homepage(frame);

                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid email or password",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Database Error: " + ex.getMessage());
            }
        });



    }
}