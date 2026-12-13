import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FormHome 
{
    public void open() 
    {
        JFrame f1 = new JFrame("Home Dashboard - KWVH Rentals");
        f1.setSize(750,480);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.getContentPane().setBackground(new Color(240, 244, 248));
        f1.setLayout(null);

        JLabel titleLabel = new JLabel("Welcome to Rental Management Portal", SwingConstants.CENTER);
        titleLabel.setBounds(75,25,600,40);
        titleLabel.setFont(new Font("Arial",Font.BOLD,24));
        titleLabel.setForeground(new Color(25,55,109));
        f1.add(titleLabel);

        //Dashboard
        int totalVehicles = DataStore.fleetList.size();
        int availableCount = 0;
        double totalRevenue = 0;

        for (Vehicle v: DataStore.fleetList) 
        {
            if (v.getStatus().equals("Available")) 
            {
                availableCount++;
            }
        }
        for (RentalRecord r : DataStore.rentalList) 
        {
            totalRevenue += r.getTotalCost();
        }

        JLabel statsLabel = new JLabel("Total Vehicles: " + totalVehicles + "   |   Available: " + availableCount + "   |   Revenue: LKR " + totalRevenue, SwingConstants.CENTER);
        statsLabel.setBounds(50,85,650,35);
        statsLabel.setFont(new Font("Arial", Font.BOLD, 17));
        statsLabel.setForeground(new Color(0,128,0));
        f1.add(statsLabel);

        // Navigation buttons
        JButton btnFleet = new JButton("Manage Fleet & Maintenance");
        btnFleet.setBounds(180,150,380,45);
        btnFleet.setBackground(new Color(204,255,255));
        btnFleet.setForeground(Color.BLACK);
        btnFleet.setFocusPainted(false);
        f1.add(btnFleet);

        JButton btnBooking = new JButton("Rental Booking & Receipt");
        btnBooking.setBounds(180,215,380,45);
        btnBooking.setBackground(new Color(204,255,255));
        btnBooking.setForeground(Color.BLACK);
        btnBooking.setFocusPainted(false);
        f1.add(btnBooking);

        JButton btnContact = new JButton("Contact Details");
        btnContact.setBounds(180,280,380,45);
	btnContact.setBackground(new Color(204,255,255));
        btnContact.setForeground(Color.BLACK);
        btnContact.setFocusPainted(false);
        f1.add(btnContact);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(300,355,140,35);
        btnLogout.setBackground(new Color(255,0,0));
        btnLogout.setForeground(Color.BLACK);
        btnLogout.setFocusPainted(false);
        f1.add(btnLogout);

        btnFleet.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                FleetForm ff=new FleetForm();
                ff.open();
                f1.dispose();
            }
        });

        btnBooking.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                BookingForm bf=new BookingForm();
                bf.open();
                f1.dispose();
            }
        });

        btnContact.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                JOptionPane.showMessageDialog(f1,
                    "KWVH Rentals (Pvt) Ltd\n" +
                    "Address: Galle Road, Panadura\n" +
                    "Hotline: +94 11 234 5678\n" +
                    "Email: kwvhrentals@gmail.com");
            }
        });

        btnLogout.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                LoginForm lf=new LoginForm();
                lf.open();
                f1.dispose();
            }
        });

        f1.setLocationRelativeTo(null);
        f1.setVisible(true);
    }
}