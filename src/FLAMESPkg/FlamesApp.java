package FLAMESPkg;

import javax.swing.*;
import java.awt.*;

public class FlamesApp {

    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame("🔥 FLAMES Game");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Create Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245));

        // Title
        JLabel title = new JLabel("FLAMES Game", SwingConstants.CENTER);
        title.setBounds(100, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // Name 1
        JTextField name1 = new JTextField();
        name1.setBounds(100, 80, 200, 30);
        name1.setBorder(BorderFactory.createTitledBorder("First Name"));

        // Name 2
        JTextField name2 = new JTextField();
        name2.setBounds(100, 130, 200, 30);
        name2.setBorder(BorderFactory.createTitledBorder("Second Name"));

        // Button
        JButton button = new JButton("Check Relationship");
        button.setBounds(100, 180, 200, 35);

        // Result Label
        JLabel result = new JLabel("", SwingConstants.CENTER);
        result.setBounds(100, 230, 200, 30);
        result.setFont(new Font("Arial", Font.BOLD, 16));
        result.setForeground(Color.RED);

        // Button Action
        button.addActionListener(e -> {

            String n1 = name1.getText().toLowerCase().replaceAll("\\s+", "");
            String n2 = name2.getText().toLowerCase().replaceAll("\\s+", "");

            if (n1.isEmpty() || n2.isEmpty()) {
                result.setText("Enter both names!");
                return;
            }

            // Remove common letters
            StringBuilder sb1 = new StringBuilder(n1);
            StringBuilder sb2 = new StringBuilder(n2);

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

            // FLAMES logic
            String flames = "FLAMES";
            int index;

            while (flames.length() > 1) {
                index = (count % flames.length()) - 1;
                if (index >= 0) {
                    flames = flames.substring(index + 1) + flames.substring(0, index);
                } else {
                    flames = flames.substring(0, flames.length() - 1);
                }
            }

            switch (flames) {
                case "F": result.setText("Friends"); break;
                case "L": result.setText("Love"); break;
                case "A": result.setText("Affection"); break;
                case "M": result.setText("Marriage"); break;
                case "E": result.setText("Enemies"); break;
                case "S": result.setText("Siblings"); break;
            }
        });

        // Add Components
        panel.add(title);
        panel.add(name1);
        panel.add(name2);
        panel.add(button);
        panel.add(result);

        frame.add(panel);
        frame.setVisible(true);
    }
}

