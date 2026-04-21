import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class EditProfileGUI {

    public EditProfileGUI(JFrame frame){

        frame.getContentPane().removeAll();

        JPanel mainpanel = new JPanel(new GridBagLayout());
        mainpanel.setBackground(new Color(173,216,230));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel headerLabel = new JLabel("Update Your Profile");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainpanel.add(headerLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

// ===== NAME =====
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainpanel.add(new JLabel("Update Name:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JTextField nameField = new JTextField(15);
        mainpanel.add(nameField, gbc);

// ===== EMAIL =====
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainpanel.add(new JLabel("Update Email:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JTextField emailField = new JTextField(15);
        mainpanel.add(emailField, gbc);

// ===== PASSWORD =====
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainpanel.add(new JLabel("New Password:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JPasswordField passwordField = new JPasswordField(15);
        mainpanel.add(passwordField, gbc);

// ===== RETYPE PASSWORD =====
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainpanel.add(new JLabel("Re-type Password:"), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        JPasswordField reTypePasswordField = new JPasswordField(15);
        mainpanel.add(reTypePasswordField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        JButton updateButton = new JButton("Update Profile");
        mainpanel.add(updateButton, gbc);

        gbc.gridx = 1;
        JButton backButton = new JButton("Back");
        mainpanel.add(backButton, gbc);

        frame.add(mainpanel);
        frame.revalidate();
        frame.repaint();

        updateButton.addActionListener(e -> {

            int currentUserId = LoggedInUser.getUserId();
            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String newPassword = new String(reTypePasswordField.getPassword());

            if(name.isEmpty() && email.isEmpty() && password.isEmpty() && newPassword.isEmpty()){
                JOptionPane.showMessageDialog(frame,"You must fill at least one of these options",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!password.isEmpty() || !newPassword.isEmpty()) {

                if (!password.equals(newPassword)) {
                    JOptionPane.showMessageDialog(frame,
                            "Passwords do not match",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            UpdateAccount updateAccount = new UpdateAccount();

            try{
                if (!password.isEmpty()) {
                    updateAccount.updateAccount(currentUserId, name, email, password);
                } else {
                    updateAccount.updateAccount(currentUserId, name, email, null);
                }

                JOptionPane.showMessageDialog(frame, "Account has been successfully updated");

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Database Error: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> new Homepage(frame));
    }
}
