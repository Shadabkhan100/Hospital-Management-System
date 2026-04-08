import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class DashboardUI extends JFrame {

  public DashboardUI() {

    setTitle("Hospital Dashboard");

    setSize(700, 500);

    setDefaultCloseOperation(
        JFrame.EXIT_ON_CLOSE);

    setLocationRelativeTo(null);

    setLayout(new GridLayout(2, 2, 20, 20));

    add(createCard("Add InPatient"));
    add(createCard("Add OutPatient"));
    add(createCard("Show Patients"));
    add(createCard("Save To File"));

    setVisible(true);
  }

  private JButton createCard(
      String title) {

    JButton btn = new JButton(title);

    btn.setFont(
        new Font("Arial",
            Font.BOLD,
            16));

    btn.setBackground(
        new Color(70, 130, 180));

    btn.setForeground(Color.WHITE);

    btn.setFocusPainted(false);

    btn.addActionListener(e -> {

      JOptionPane.showMessageDialog(
          this,
          title + " Clicked");

    });

    return btn;
  }
}