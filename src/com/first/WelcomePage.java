package com.first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomePage extends JFrame {
    private Image backgroundImage;

    public WelcomePage() {
        setTitle("Welcome");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Load background image (make sure file is in the project folder)
        backgroundImage = new ImageIcon(getClass().getResource("/images/background.jpeg")).getImage();


        // Create custom panel with background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainPanel.setLayout(new BorderLayout());

        // Typing text label
        JLabel welcomeLabel = new JLabel("", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 28));
        welcomeLabel.setForeground(Color.WHITE);
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);

        // Button
        JButton startButton = new JButton("Get Started →");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        startButton.setBackground(new Color(30, 144, 255));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // Transparent background
        buttonPanel.add(startButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Typing effect animation
        String message = "✨ Welcome to Algorithm Visualizer ✨";
        new Timer(100, new ActionListener() {
            int i = 0;
            public void actionPerformed(ActionEvent e) {
                if (i < message.length()) {
                    welcomeLabel.setText(message.substring(0, i + 1));
                    i++;
                } else {
                    ((Timer) e.getSource()).stop();
                }
            }
        }).start();

        // Button click → Open Login Page
        startButton.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomePage());
    }
}
