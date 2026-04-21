import javax.swing.*;
import java.awt.*;

public class OpeningGUI {

    public OpeningGUI(JFrame frame) {

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173, 216, 230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        JLabel headerLabel = new JLabel("Book An Appointment Today");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 32));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        JButton createAccountButton = new JButton("Create Account");
        JButton loginButton = new JButton("Login");

        createAccountButton.setPreferredSize(new Dimension(200, 65));
        loginButton.setPreferredSize(new Dimension(200, 65));

        gbc.gridx = 0;
        mainPanel.add(createAccountButton, gbc);

        gbc.gridx = 1;
        mainPanel.add(loginButton, gbc);

        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();

        // Button actions
        createAccountButton.addActionListener(e -> new CreateAccGUI(frame));
        loginButton.addActionListener(e -> new LogInGUI(frame));
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Appointment Booking System");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        new OpeningGUI(frame);
    }
}