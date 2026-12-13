import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginForm 
{
    public void open() 
   {
        JFrame f1 = new JFrame("Login Form - KWVH Rentals");
        f1.setSize(700, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.getContentPane().setBackground(new Color(240,244,248));
        f1.setLayout(null);

        JLabel welcomeLabel = new JLabel("KWVH Vehicle Rentals", SwingConstants.CENTER);
        welcomeLabel.setBounds(100, 20, 500, 40);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        welcomeLabel.setForeground(new Color(25, 55, 109));
        f1.add(welcomeLabel);

        JLabel userLabel = new JLabel("User Name:", SwingConstants.LEFT);
        userLabel.setBounds(140,100,180,35);
        userLabel.setFont(new Font("Arial",Font.BOLD,22));
        f1.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(330,100,220,35);
        f1.add(userText);

        JLabel pwLabel = new JLabel("Password:", SwingConstants.LEFT);
        pwLabel.setBounds(140, 170, 180, 35);
        pwLabel.setFont(new Font("Arial", Font.BOLD, 22));
        f1.add(pwLabel);

        JPasswordField pwText = new JPasswordField();
        pwText.setBounds(330,170,220,35);
        f1.add(pwText);

        JButton jbtn = new JButton("Login");
        jbtn.setBounds(280,250,130,40);
        jbtn.setBackground(new Color(25,55,109));
        jbtn.setForeground(Color.WHITE);
        jbtn.setFont(new Font("Arial",Font.BOLD,16));
        jbtn.setFocusPainted(false);
        f1.add(jbtn);

        jbtn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e) 
            {
                String username=userText.getText().trim();
                String password= new String(pwText.getPassword()).trim();
                Login l1 = new Login(username, password);

                if (l1.validate()) 
               {
                    DataStore.loadSampleVehicles();
                    JOptionPane.showMessageDialog(f1,"Login successful");
                    FormHome home = new FormHome();
                    home.open();
                    f1.dispose();
               } 
 	        else 
               {
                    JOptionPane.showMessageDialog(f1,"Login unsuccessful,Use admin /admin123");
               }
            }
        });

        f1.setLocationRelativeTo(null);
        f1.setVisible(true);
    }
}