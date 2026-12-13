import javax.swing.*;
import java.awt.Color;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FleetForm 
{
    private DefaultTableModel tableModel;

    public void open() 
    {
        JFrame f1 = new JFrame("Fleet Management");
        f1.setSize(950,600);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(null);

        JLabel heading = new JLabel("Vehicle Fleet Management");
        heading.setBounds(20,10,450,30);
        heading.setFont(new Font("Arial",Font.BOLD,20));
        f1.add(heading);

        JLabel lblPlate = new JLabel("Plate No:");
        lblPlate.setBounds(20,55,80,25);
        f1.add(lblPlate);
        JTextField txtPlate = new JTextField();
        txtPlate.setBounds(105,55,130,25);
        f1.add(txtPlate);

        JLabel lblModel = new JLabel("Model:");
        lblModel.setBounds(255,55,60,25);
        f1.add(lblModel);
        JTextField txtModel = new JTextField();
        txtModel.setBounds(335,55,140,25);
        f1.add(txtModel);

        JLabel lblCat = new JLabel("Category:");
        lblCat.setBounds(495,55,70,25);
        f1.add(lblCat);
        JComboBox<String> cmbCat = new JComboBox<>(new String[]{"Hatchback","Sedan","SUV","Van","Motorbike","EV"});
        cmbCat.setBounds(580,55,130,25);
        f1.add(cmbCat);

        JLabel lblGrade = new JLabel("Grade:");
        lblGrade.setBounds(20,95,80,25);
        f1.add(lblGrade);
        JComboBox<String> cmbGrade =new JComboBox<>(new String[]{"Budget","Higher"});
        cmbGrade.setBounds(105,95,130,25);
        f1.add(cmbGrade);

        JLabel lblYear = new JLabel("Year:");
        lblYear.setBounds(255,95,60,25);
        f1.add(lblYear);
        JTextField txtYear = new JTextField();
        txtYear.setBounds(335,95,140,25);
        f1.add(txtYear);

        JLabel lblMileage = new JLabel("Mileage (km):");
        lblMileage.setBounds(495,95,85,25);
        f1.add(lblMileage);
        JTextField txtMileage = new JTextField();
        txtMileage.setBounds(580,95,130,25);
        f1.add(txtMileage);

        JLabel lblTrans = new JLabel("Transmission:");
        lblTrans.setBounds(20,135,85,25);
        f1.add(lblTrans);
        JComboBox<String> cmbTrans = new JComboBox<>(new String[]{"Auto", "Manual"});
        cmbTrans.setBounds(105,135,130,25);
        f1.add(cmbTrans);

        JLabel lblRate = new JLabel("Daily Rate:");
        lblRate.setBounds(255,135,80,25);
        f1.add(lblRate);
        JTextField txtRate = new JTextField();
        txtRate.setBounds(335,135,140,25);
        f1.add(txtRate);

        JLabel lblFixed = new JLabel("100km Fixed:");
        lblFixed.setBounds(495,135,85,25);
        f1.add(lblFixed);
        JTextField txtFixed = new JTextField();
        txtFixed.setBounds(580,135,130,25);
        f1.add(txtFixed);

        JButton btnAdd = new JButton("Add Vehicle");
        btnAdd.setBounds(730,55,180,105);
        btnAdd.setFont(new Font("Arial",Font.BOLD,15));
        btnAdd.setBackground(Color.CYAN);
        btnAdd.setForeground(Color.BLACK);
        btnAdd.setFocusPainted(false);
        f1.add(btnAdd);

        // Table
        String[] columns = {"Plate No","Model","Category","Grade","Year","Mileage","Transmission","Daily Rate","100km Fixed","Status"};
        tableModel = new DefaultTableModel(columns,0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane =new JScrollPane(table);
        scrollPane.setBounds(20,180,890,300);
        f1.add(scrollPane);
        loadTableData();

        JButton btnAvailable = new JButton("Mark Available");
        btnAvailable.setBounds(20,500,150,35);
        btnAvailable.setBackground(Color.CYAN);
        btnAvailable.setForeground(Color.BLACK);
        btnAvailable.setFocusPainted(false);
        f1.add(btnAvailable);

        JButton btnMaint = new JButton("Mark Maintenance");
        btnMaint.setBounds(185,500,160,35);
        btnMaint.setBackground(Color.CYAN);
        btnMaint.setForeground(Color.BLACK);
        btnMaint.setFocusPainted(false);
        f1.add(btnMaint);

        JButton btnDelete = new JButton("Delete Vehicle");
        btnDelete.setBounds(360,500,150,35);
        btnDelete.setBackground(Color.CYAN);
        btnDelete.setForeground(Color.BLACK);
        btnDelete.setFocusPainted(false);
        f1.add(btnDelete);

        JButton btnBack = new JButton("Back to Home");
        btnBack.setBounds(760,500,150,35);
        btnBack.setBackground(Color.CYAN);
        btnBack.setForeground(Color.BLACK);
        btnBack.setFocusPainted(false);
        f1.add(btnBack);

        // CREATE Event
        btnAdd.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e) 
            {
                
                    String plate =txtPlate.getText().trim();
                    String model= txtModel.getText().trim();
                    String cat = cmbCat.getSelectedItem().toString();
                    String grade = cmbGrade.getSelectedItem().toString();
                    int year = Integer.parseInt(txtYear.getText().trim());
                    int mileage = Integer.parseInt(txtMileage.getText().trim());
                    String trans = cmbTrans.getSelectedItem().toString();
                    double rate = Double.parseDouble(txtRate.getText().trim());
                    double fixed = Double.parseDouble(txtFixed.getText().trim());

                    if (plate.isEmpty() || model.isEmpty()) 
                    {
                        JOptionPane.showMessageDialog(f1, "Please fill Plate No and Model");
                        return;
                    }

                    Vehicle v;
                    if (cat.equals("Motorbike")) 
                    {
                        v = new Bike(plate, model, grade, year, mileage, trans, rate, fixed);
                    }
                    else 
                    {
                        v = new Car(plate, model, cat, grade, year, mileage, trans, rate, fixed);
                    }

                    DataStore.fleetList.add(v);
                    loadTableData();
                    txtPlate.setText("");
                    txtModel.setText("");
                    txtYear.setText("");
                    txtMileage.setText("");
                    txtRate.setText("");
                    txtFixed.setText("");
                    JOptionPane.showMessageDialog(f1, "Vehicle Added!");
                
               
            }
        });

        // UPDATE Events
        btnAvailable.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                int row = table.getSelectedRow();
                if (row >= 0) 
                {
                    DataStore.fleetList.get(row).setStatus("Available");
                    loadTableData();
                } 
                else 
                {
                    JOptionPane.showMessageDialog(f1, "Select a vehicle row first");
                }
            }
        });

        btnMaint.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                int row = table.getSelectedRow();
                if (row >= 0) 
                {
                    DataStore.fleetList.get(row).setStatus("Maintenance");
                    loadTableData();
                } 
                else 
                {
                    JOptionPane.showMessageDialog(f1, "Select a vehicle row first");
                }
            }
        });

        // DELETE Event
        btnDelete.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                int row = table.getSelectedRow();
                if (row >= 0) 
                {
                    DataStore.fleetList.remove(row);
                    loadTableData();
                } 
                else 
                {
                    JOptionPane.showMessageDialog(f1, "Select a vehicle row to delete");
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

    private void loadTableData() 
    {
        tableModel.setRowCount(0);
        for (Vehicle v :DataStore.fleetList) 
        {
            tableModel.addRow(new Object[]
            {
                v.getPlateNo(),v.getModel(),v.getCategory(),
                v.getGrade(),v.getYear(),v.getMileage(),v.getTransmission(),
                v.getDailyRate(),v.getFixed100KmFee(),v.getStatus()
            });
        }
    }
}