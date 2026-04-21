import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class CreateAccGUI {

    public CreateAccGUI(JFrame frame) {

        // Clear existing content
        frame.getContentPane().removeAll();

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173, 216, 230));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== HEADER =====
        JLabel headerLabel = new JLabel("Create Your Account");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        // ===== NAME =====
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        JTextField nameField = new JTextField(15);
        mainPanel.add(nameField, gbc);

        // ===== EMAIL =====
        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField emailField = new JTextField(15);
        mainPanel.add(emailField, gbc);

        // ===== PASSWORD =====
        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        mainPanel.add(passwordField, gbc);

        // ===== BUTTONS =====
        gbc.gridy++;
        gbc.gridx = 0;
        JButton createButton = new JButton("Create Account");
        mainPanel.add(createButton, gbc);

        gbc.gridx = 1;
        JButton backButton = new JButton("Back");
        mainPanel.add(backButton, gbc);

        // Add panel to frame
        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();

        // ===== BUTTON ACTIONS =====

        createButton.addActionListener(e -> {

            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "All fields must be filled!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            CreateAccount create = new CreateAccount();

            try {
                create.createUser(name, email, password);

                JOptionPane.showMessageDialog(frame,
                        "Account created successfully!");

                // Return to opening page
                new OpeningGUI(frame);

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Database Error: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> new OpeningGUI(frame));
    }
}
