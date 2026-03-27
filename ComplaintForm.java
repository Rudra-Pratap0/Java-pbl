import javax.swing.*;
import java.awt.event.*;

public class ComplaintForm extends JFrame {

    JTextArea area;
    JButton submitBtn;

    ComplaintForm() {
        setTitle("Complaint Form");
        setSize(300,250);   // ✅ Important
        setLayout(null);

        area = new JTextArea();
        area.setBounds(30,30,200,80);
        add(area);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(80,130,100,30);
        add(submitBtn);

        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = area.getText();

                int id = (int)(Math.random() * 1000);
                Complaint c = new Complaint(id, text, "user1");

                DataManager dm = new DataManager();
                dm.saveComplaint(c);

                JOptionPane.showMessageDialog(null, "Complaint Saved!");
            }
        });

        setVisible(true);
    }
}