import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CancelAppointmentGUI {

    public CancelAppointmentGUI(JFrame frame) {

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173, 216,230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel headerLabel = new JLabel("Cancel Appointment");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 26));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(headerLabel,gbc);

        String[] columns = {"Service", "Date", "Time", "Status"};

        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);

        List<Booking> bookings = new ArrayList<>();

        try {
            int userid = LoggedInUser.getUserId();
            RetrieveBooking rb = new RetrieveBooking();
            bookings = rb.getBookings(userid);

            for (Booking b : bookings) {
                tableModel.addRow(new Object[]{
                        b.getServiceName(),
                        b.getDate(),
                        b.getTime(),
                        b.getStatus()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error loading appointments");
            e.printStackTrace();
        }

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        mainPanel.add(new JScrollPane(table), gbc);

        JButton deleteButton = new JButton("Cancel");

        List<Booking> finalBookings = bookings;
        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if(selectedRow == -1){
                JOptionPane.showMessageDialog(frame, "Please select an appointment");
                return;
            }


            try{
                Booking deleteBooking = finalBookings.get(selectedRow);

                DeleteAppointment da = new DeleteAppointment();
                da.deleteAppointment(
                        deleteBooking.getAppointmentId(),
                        LoggedInUser.getUserId()
                );

                JOptionPane.showMessageDialog(frame, "Appointment cancelled");

                new CancelAppointmentGUI(frame);

            }catch(Exception ex){
                JOptionPane.showMessageDialog(frame, "Error has occured while deleting appointment");
            }
        });

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;

        mainPanel.add(deleteButton, gbc);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> new Homepage(frame));
        gbc.gridy = 3;
        mainPanel.add(backButton, gbc);

        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();

    }
}
