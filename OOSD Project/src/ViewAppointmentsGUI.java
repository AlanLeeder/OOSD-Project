import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewAppointmentsGUI {

    public ViewAppointmentsGUI(JFrame frame){

        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(173,216,230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel headerLabel = new JLabel("All Your Up Coming Appointments");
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

         try{
             int userid = LoggedInUser.getUserId();

             RetrieveBooking rb = new RetrieveBooking();
             List<Booking> bookings = rb.getBookings(userid);

             for(Booking b : bookings){
                 tableModel.addRow(new Object[]{
                         b.getServiceName(),
                         b.getDate(),
                         b.getTime(),
                         b.getStatus()
                 });
             }
         }catch (Exception e){
             JOptionPane.showMessageDialog(frame,"Error loading up appointments");
         }

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

         mainPanel.add(new JScrollPane(table), gbc);

         gbc.gridy++;
         gbc.gridx = 0;
         gbc.gridwidth = 2;
         gbc.fill = GridBagConstraints.NONE;
         gbc.weighty = 0;

         JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> new Homepage(frame));
        mainPanel.add(backButton, gbc);

        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();
    }
}
