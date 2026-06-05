package FLAMESPkg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FlamesGUI extends JFrame {

    private JTextField name1Field;
    private JTextField name2Field;
    private JLabel resultLabel;

    public FlamesGUI() {
        setTitle("FLAMES Game 🔥");
        setSize(400, 300);
        setLocationRelativeTo(null); // Center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        name1Field = new JTextField();
        name2Field = new JTextField();
        JButton calculateButton = new JButton("Calculate FLAMES");
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);

        panel.add(new JLabel("Enter First Name:"));
        panel.add(name1Field);
        panel.add(new JLabel("Enter Second Name:"));
        panel.add(name2Field);
        panel.add(calculateButton);
        panel.add(resultLabel);

        add(panel);

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateFlames();
            }
        });
    }

    private void calculateFlames() {

        String name1 = name1Field.getText().toLowerCase().replaceAll("\\s+", "");
        String name2 = name2Field.getText().toLowerCase().replaceAll("\\s+", "");

        if (name1.isEmpty() || name2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both names!");
            return;
        }

        int count = getRemainingLetterCount(name1, name2);
        String result = getFlamesResult(count);

        resultLabel.setText("Result: " + result);
    }

    private int getRemainingLetterCount(String name1, String name2) {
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

        return sb1.length() + sb2.length();
    }

    private String getFlamesResult(int count) {
        StringBuilder flames = new StringBuilder("FLAMES");

        while (flames.length() > 1) {
            int index = (count % flames.length()) - 1;

            if (index >= 0) {
                flames.deleteCharAt(index);
                flames = new StringBuilder(
                        flames.substring(index) + flames.substring(0, index)
                );
            } else {
                flames.deleteCharAt(flames.length() - 1);
            }
        }

        switch (flames.charAt(0)) {
            case 'F': return "Friends";
            case 'L': return "Love";
            case 'A': return "Affection";
            case 'M': return "Marriage";
            case 'E': return "Enemies";
            case 'S': return "Siblings";
            default: return "";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FlamesGUI().setVisible(true);
            }
        });
    }
}

