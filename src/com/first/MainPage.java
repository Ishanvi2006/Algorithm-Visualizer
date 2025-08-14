package com.first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainPage extends JFrame {

    public MainPage() {
        setTitle("Algorithm Visualizer");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Set soft background color
        getContentPane().setBackground(new Color(240, 248, 255));

        // Title label
        JLabel titleLabel = new JLabel("Algorithm Visualizer", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(60, 60, 60));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        // Create and style buttons
        JButton sortingButton = createStyledButton("Sorting Algorithms");
        JButton searchingButton = createStyledButton("Searching Algorithms");
        JButton graphButton = createStyledButton("Graph Algorithms");
        JButton treeButton = createStyledButton("Tree Algorithms");
        JButton linkedListButton = createStyledButton("Linked List Algorithms");

        // Add action to Sorting Button
        sortingButton.addActionListener(e -> {
            SortingVisualizer sortingVisualizer = new SortingVisualizer();
            sortingVisualizer.setVisible(true);
            dispose();
        });

        // Placeholder actions
        ActionListener comingSoon = e -> JOptionPane.showMessageDialog(this, "Coming Soon!");

        searchingButton.addActionListener(comingSoon);
        graphButton.addActionListener(comingSoon);
        treeButton.addActionListener(comingSoon);
        linkedListButton.addActionListener(comingSoon);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 15, 15));
        buttonPanel.setBackground(new Color(240, 248, 255));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        buttonPanel.add(sortingButton);
        buttonPanel.add(searchingButton);
        buttonPanel.add(graphButton);
        buttonPanel.add(treeButton);
        buttonPanel.add(linkedListButton);

        // Layout setup
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(100, 149, 237));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(65, 105, 225));
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(new Color(100, 149, 237));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainPage().setVisible(true);
        });
    }
} 