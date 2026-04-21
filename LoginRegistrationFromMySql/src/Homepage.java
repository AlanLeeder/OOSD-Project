import javax.swing.*;
import java.awt.*;

public class Homepage {

    public Homepage(JFrame frame) {

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(173, 216, 230));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(173, 216, 230));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // spacing from edges

        JLabel header = new JLabel("Medical Appointment System", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 32));

        JButton logoutButton = new JButton("Logout");

        logoutButton.setFocusPainted(false);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setBackground(new Color(173, 216, 230));
        rightPanel.add(logoutButton);

        topPanel.add(header, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 30, 30));
        centerPanel.setBackground(new Color(173, 216, 230));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JPanel bookPanel = createOptionPanel(
                "/images/calendar.png",
                "Book Appointment",
                e -> new BookAppointmentGUI(frame)
        );

        JPanel cancelPanel = createOptionPanel(
                "/images/canceled.png",
                "Cancel Appointment",
                e -> new CancelAppointmentGUI(frame)
        );

        JPanel viewPanel = createOptionPanel(
                "/images/checklist.png",
                "View Appointments",
                e -> new ViewAppointmentsGUI(frame)
        );

        JPanel profilePanel = createOptionPanel(
                "/images/verified.png",
                "Edit Profile",
                e -> new EditProfileGUI(frame)
        );

        logoutButton.addActionListener(e -> {
            LoggedInUser.clear();
            new OpeningGUI(frame);
        });

        centerPanel.add(bookPanel);
        centerPanel.add(cancelPanel);
        centerPanel.add(viewPanel);
        centerPanel.add(profilePanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();
    }

    private JPanel createOptionPanel(String imagePath, String buttonText, java.awt.event.ActionListener action) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));


        java.net.URL imgURL = getClass().getResource(imagePath);
        ImageIcon icon;

        if (imgURL != null) {
            icon = new ImageIcon(imgURL);
        } else {
            System.out.println("Image not found: " + imagePath);
            icon = new ImageIcon();
        }

        Image scaledImage = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(imageLabel, BorderLayout.CENTER);

        JButton button = new JButton(buttonText);
        panel.add(button, BorderLayout.SOUTH);

        button.addActionListener(action);

        return panel;
    }
}
