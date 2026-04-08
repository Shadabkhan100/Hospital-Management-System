import java.awt.*;
import javax.swing.*;

public class SplashScreen extends JWindow {

  JProgressBar progress;

  public SplashScreen() {

    // Window size
    setSize(500, 300);
    setLocationRelativeTo(null);

    // Background panel
    JPanel panel = new JPanel();
    panel.setBackground(new Color(30, 144, 255));
    panel.setLayout(new BorderLayout());

    // Title
    JLabel title = new JLabel(
        "Hospital Management System",
        JLabel.CENTER);

    title.setFont(
        new Font("Arial",
            Font.BOLD,
            22));

    title.setForeground(Color.WHITE);

    panel.add(title,
        BorderLayout.CENTER);

    // Progress bar
    progress = new JProgressBar();
    progress.setStringPainted(true);

    panel.add(progress,
        BorderLayout.SOUTH);

    add(panel);

    load();
  }

  private void load() {

    for (int i = 0; i <= 100; i++) {

      progress.setValue(i);

      try {
        Thread.sleep(25);
      } catch (Exception e) {
      }
    }

    dispose();

    new DashboardUI();
  }

  public static void main(String[] args) {

    SplashScreen s = new SplashScreen();

    s.setVisible(true);
  }
}