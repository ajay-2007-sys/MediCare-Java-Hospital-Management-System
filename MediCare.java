
import javax.swing.*;

import java.awt.*;

public class MediCare extends JFrame {

    private final Color green = new Color(24, 130, 95);
    private final Color lightGreen = new Color(232, 247, 239);

    public MediCare() {
        setTitle("MediCare | Hospital Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        showLogin();
    }

    private void showLogin() {
        JPanel main = new JPanel(new GridLayout(1, 2));
        main.setBackground(Color.WHITE);

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(green);
        left.setBorder(BorderFactory.createEmptyBorder(100, 45, 80, 45));

        JLabel logo = new JLabel("MEDICARE");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 34));

        JLabel subtitle = new JLabel("HOSPITAL MANAGEMENT");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel message = new JLabel(
                "<html><div style='width:260px;color:white;'>" +
                "<h2>Care with confidence.</h2>" +
                "<p>Manage hospital operations, patient records, " +
                "doctors and appointments in one place.</p></div></html>"
        );
        message.setFont(new Font("Arial", Font.PLAIN, 17));

        left.add(logo);
        left.add(Box.createVerticalStrut(10));
        left.add(subtitle);
        left.add(Box.createVerticalStrut(65));
        left.add(message);

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Color.WHITE);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(Color.WHITE);
        form.setPreferredSize(new Dimension(330, 350));

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Arial", Font.BOLD, 29));
        title.setForeground(new Color(35, 65, 55));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("Sign in to your admin account");
        description.setForeground(Color.GRAY);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        styleField(username);
        styleField(password);

        JButton login = new JButton("LOGIN");
        login.setBackground(green);
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Arial", Font.BOLD, 15));
        login.setFocusPainted(false);
        login.setBorderPainted(false);
        login.setAlignmentX(Component.LEFT_ALIGNMENT);
        login.setMaximumSize(new Dimension(330, 45));
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));

        form.add(title);
        form.add(Box.createVerticalStrut(10));
        form.add(description);
        form.add(Box.createVerticalStrut(35));
        form.add(new JLabel("Username"));
        form.add(Box.createVerticalStrut(7));
        form.add(username);
        form.add(Box.createVerticalStrut(20));
        form.add(new JLabel("Password"));
        form.add(Box.createVerticalStrut(7));
        form.add(password);
        form.add(Box.createVerticalStrut(30));
        form.add(login);

        right.add(form);

        login.addActionListener(e -> {
            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("admin123")) {
                new Dashboard().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        password.addActionListener(e -> login.doClick());

        main.add(left);
        main.add(right);

        setContentPane(main);
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(330, 42));
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 215)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception ignored) {
            }

            new MediCare().setVisible(true);
        });
    }
}
