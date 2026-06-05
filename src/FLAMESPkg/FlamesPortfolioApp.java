package FLAMESPkg;

import javax.swing.*;
import java.awt.*;

public class FlamesPortfolioApp extends JFrame {

    private JTextField name1Field;
    private JTextField name2Field;
    private JLabel resultLabel;

    public FlamesPortfolioApp() {
        setTitle("FLAMES Relationship Calculator");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        // Main Panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 32, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("🔥 FLAMES Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        // Name 1
        name1Field = createTextField("Enter First Name");
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(name1Field, gbc);

        // Name 2
        name2Field = createTextField("Enter Second Name");
        gbc.gridy = 2;
        panel.add(name2Field, gbc);

        // Button
        JButton calculateBtn = new JButton("Calculate");
        calculateBtn.setFocusPainted(false);
        calculateBtn.setBackground(new Color(209, 203, 31));
        calculateBtn.setForeground(Color.BLACK);
        calculateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        calculateBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridy = 3;
        panel.add(calculateBtn, gbc);

        // Result
        resultLabel = new JLabel(" ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setForeground(new Color(255, 193, 7));

        gbc.gridy = 4;
        panel.add(resultLabel, gbc);

        calculateBtn.addActionListener(e -> calculateFlames());

        add(panel);
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(200, 35));
        field.setBorder(BorderFactory.createTitledBorder(placeholder));
        return field;
    }

    private void calculateFlames() {

        String name1 = name1Field.getText().toLowerCase().replaceAll("\\s+", "");
        String name2 = name2Field.getText().toLowerCase().replaceAll("\\s+", "");

        if (name1.isEmpty() || name2.isEmpty()) {
            resultLabel.setText("Please enter both names");
            return;
        }

        // Remove common letters
        StringBuilder sb1 = new StringBuilder(name1);
        StringBuilder sb2 = new StringBuilder(name2);

        for (int i = 0; i < sb1.length(); i++) {
            char ch = sb1.charAt(i);
            for (int j = 0; j < sb2.length(); j++) {
                if (ch == sb2.charAt(j)) {
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i--;
                    break;
                }
            }
        }

        int count = sb1.length() + sb2.length();

        String flames = "FLAMES";
        while (flames.length() > 1) {
            int index = (count % flames.length()) - 1;
            if (index >= 0) {
                flames = flames.substring(index + 1) + flames.substring(0, index);
            } else {
                flames = flames.substring(0, flames.length() - 1);
            }
        }

        resultLabel.setText(getMeaning(flames.charAt(0)));
    }

    private String getMeaning(char c) {
        switch (c) {
            case 'F': return "Friends 🤝";
            case 'L': return "Love ❤️";
            case 'A': return "Affection 💛";
            case 'M': return "Marriage 💍";
            case 'E': return "Enemies ⚡";
            case 'S': return "Siblings 👨‍👩‍👧";
            default: return "";
        }
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new FlamesPortfolioApp().setVisible(true);
        });
    }
}

