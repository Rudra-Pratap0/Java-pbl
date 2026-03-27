import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class AdminDashboard extends JFrame {

    JTextArea area;
    JButton loadBtn, resolveBtn;

    AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(400,300);
        setLayout(null);

        area = new JTextArea();
        area.setBounds(20,20,340,150);
        add(area);

        loadBtn = new JButton("Load Complaints");
        loadBtn.setBounds(50,200,130,30);
        add(loadBtn);

        resolveBtn = new JButton("Mark Resolved");
        resolveBtn.setBounds(200,200,130,30);
        add(resolveBtn);

        loadBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    BufferedReader br = new BufferedReader(new FileReader("complaints.txt"));
                    String line;
                    area.setText("");
                    while((line = br.readLine()) != null) {
                        area.append(line + "\n");
                    }
                    br.close();
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error loading file");
                }
            }
        });

        resolveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Marked as Resolved");
            }
        });

        setVisible(true);
    }
}