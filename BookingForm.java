import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BookingForm 
{
    public void open() 
    {
        JFrame f1 = new JFrame("Vehicle Booking & Receipt");
        f1.setSize(800,500);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(null);

        JLabel title = new JLabel("New Vehicle Reservation");
        title.setBounds(20,15,350,30);
        title.setFont(new Font("Arial",Font.BOLD,20));
        f1.add(title);

        JLabel lblName = new JLabel("Customer Name:");
        lblName.setBounds(20,65,130,25);
        f1.add(lblName);
        JTextField txtName = new JTextField();
        txtName.setBounds(150,65,180,25);
        f1.add(txtName);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(20,105,130,25);
        f1.add(lblPhone);
        JTextField txtPhone = new JTextField();
        txtPhone.setBounds(150,105,180,25);
        f1.add(txtPhone);

        JLabel lblPlate = new JLabel("Select Vehicle:");
        lblPlate.setBounds(20,145,130,25);
        f1.add(lblPlate);

        JComboBox<String> cmbVehicles = new JComboBox<>();
        for (Vehicle v : DataStore.fleetList) 
        {
            if (v.getStatus().equals("Available")) 
            {
                cmbVehicles.addItem(v.getPlateNo() + " - " + v.getModel());
            }
        }
        cmbVehicles.setBounds(150,145,180,25);
        f1.add(cmbVehicles);

        JLabel lblDays = new JLabel("Number of Days:");
        lblDays.setBounds(20,185,130,25);
        f1.add(lblDays);
        JTextField txtDays = new JTextField("1");
        txtDays.setBounds(150,185,180,25);
        f1.add(txtDays);

        JCheckBox chkDriver = new JCheckBox("Include Driver (LKR 2500 per day)");
        chkDriver.setBounds(20,225,250,25);
        f1.add(chkDriver);

        JButton btnConfirm = new JButton("Confirm & Generate Receipt");
        btnConfirm.setBounds(20,270,310,40);
	btnConfirm.setFocusPainted(false);
        f1.add(btnConfirm);

        JButton btnBack = new JButton("Back to Home");
        btnBack.setBounds(20,390,150,35);
        btnBack.setFocusPainted(false);
        f1.add(btnBack);

        // Receipt Display Area
        JTextArea receiptArea = new JTextArea();
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        receiptArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(receiptArea);
        scroll.setBounds(360,20,405,410);
        f1.add(scroll);

        btnConfirm.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                
                    String name = txtName.getText().trim();
                    String phone = txtPhone.getText().trim();
                    int days = Integer.parseInt(txtDays.getText().trim());
                    boolean withDriver = chkDriver.isSelected();

                    if (name.isEmpty() || phone.isEmpty() || cmbVehicles.getSelectedItem() == null) 
                    {
                        JOptionPane.showMessageDialog(f1,"Fill all details and ensure a vehicle is available");
                        return;
                    }

                    String selectedText = cmbVehicles.getSelectedItem().toString();
                    String plateNo = selectedText.split(" - ")[0];

                    Vehicle selectedVehicle = null;
                    for (Vehicle v : DataStore.fleetList) 
                    {
                        if (v.getPlateNo().equals(plateNo))
                        {
                            selectedVehicle = v;
                            break;
                        }
                    }

                    if (selectedVehicle != null) 
                    {
                        selectedVehicle.setStatus("Rented");
                        String id = "RNT-" + (DataStore.rentalList.size() + 101);
                        RentalRecord record = new RentalRecord(id, name, phone, selectedVehicle, days, withDriver);
                        DataStore.rentalList.add(record);

                        receiptArea.setText(record.getReceiptText());
                        cmbVehicles.removeItem(selectedText);
                        JOptionPane.showMessageDialog(f1, "Booking Confirmed!");
                    }
                 
            }
        });

        btnBack.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                FormHome home = new FormHome();
                home.open();
                f1.dispose();
            }
        });

        f1.setLocationRelativeTo(null);
        f1.setVisible(true);
    }
}