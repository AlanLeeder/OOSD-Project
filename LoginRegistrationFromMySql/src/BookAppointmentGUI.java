import javax.swing.*;
import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Date;
import java.awt.print.Book;

public class BookAppointmentGUI {

    public BookAppointmentGUI(JFrame frame) {

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173, 216, 230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel headerLabel = new JLabel("Book Appointment");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 26));

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(headerLabel, gbc);


        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("Select Service"), gbc);
        gbc.gridx = 1;

        JComboBox<Service> serviceDropdown = new JComboBox<>();

        try {
            for (Service s : ServiceDAO.getServices()) {
                serviceDropdown.addItem(s);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error loading services");
        }

        mainPanel.add(serviceDropdown, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Appointment Date"), gbc);

        gbc.gridx = 1;

        SpinnerDateModel dateModel = new SpinnerDateModel();
        JSpinner dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(editor);

        mainPanel.add(dateSpinner, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        gbc.gridx = 0;
        mainPanel.add(new JLabel("Appointment Time"), gbc);

        gbc.gridx = 1;
        JTextField AppointmentTime = new JTextField(20);
        mainPanel.add(AppointmentTime, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        JButton BookAppointmentButton = new JButton("Book");
        mainPanel.add(BookAppointmentButton, gbc);

        gbc.gridx = 1;
        JButton backButton = new JButton("Back");
        mainPanel.add(backButton, gbc);

        frame.add(mainPanel);
        frame.revalidate();

        backButton.addActionListener(e -> new Homepage(frame));
        BookAppointmentButton.addActionListener(e -> {
            try {
                Service selectService = (Service) serviceDropdown.getSelectedItem();
                String time = AppointmentTime.getText().trim();
                int userId = LoggedInUser.getUserId();

                if (userId == -1) {
                    JOptionPane.showMessageDialog(frame, "You must log in first");
                    return;
                }

                if (selectService == null) {
                    JOptionPane.showMessageDialog(frame, "Please select a service");
                    return;
                }

                if (time.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a time");
                    return;
                }

                Date selectedDate = (Date) dateSpinner.getValue();
                String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(selectedDate);

                int serviceID = selectService.getId();

                CreateBooking booking = new CreateBooking();
                booking.createAppointment(userId, serviceID, date, time);

                JOptionPane.showMessageDialog(frame, "Appointment Booked");

                new Homepage(frame);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            }

        });


    }
}
