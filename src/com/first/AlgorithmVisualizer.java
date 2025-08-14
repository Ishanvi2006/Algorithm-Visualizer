package com.first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class AlgorithmVisualizer extends JFrame{
	private JComboBox<String> algorithmComboBox;
    private JButton startButton, resetButton;
    private SortPanel sortPanel;

    public AlgorithmVisualizer() {
        setTitle("Algorithm Visualizer");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top control panel
        JPanel controlPanel = new JPanel();
        algorithmComboBox = new JComboBox<>(new String[]{
            "Bubble Sort", "Selection Sort", "Insertion Sort",
            "Merge Sort", "Quick Sort", "Heap Sort", "Radix Sort", "Counting Sort"
        });

        startButton = new JButton("Start");
        resetButton = new JButton("Reset");

        controlPanel.add(new JLabel("Choose Algorithm:"));
        controlPanel.add(algorithmComboBox);
        controlPanel.add(startButton);
        controlPanel.add(resetButton);

        add(controlPanel, BorderLayout.NORTH);

        // Sort panel (visualization area)
        sortPanel = new SortPanel();
        add(sortPanel, BorderLayout.CENTER);

        // Add button actions (for now, just prints to console)
        startButton.addActionListener(e -> startSorting());
        resetButton.addActionListener(e -> sortPanel.resetArray());

        setVisible(true);
    }

    private void startSorting() {
        String selectedAlgo = (String) algorithmComboBox.getSelectedItem();
        System.out.println("Starting: " + selectedAlgo);
        // Here you’ll call the sorting algorithm and visualize it using sortPanel
    }

    // Custom panel to draw array bars
    class SortPanel extends JPanel {
        private int[] array;

        public SortPanel() {
            setBackground(Color.WHITE);
            resetArray();
        }

        public void resetArray() {
            array = new int[50];
            for (int i = 0; i < array.length; i++) {
                array[i] = (int)(Math.random() * getHeight());
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (array == null) return;

            int width = getWidth() / array.length;
            for (int i = 0; i < array.length; i++) {
                g.setColor(Color.BLUE);
                g.fillRect(i * width, getHeight() - array[i], width - 2, array[i]);
            }
        }

        public void setArray(int[] newArray) {
            this.array = newArray;
            repaint();
        }

        public int[] getArray() {
            return array;
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 SwingUtilities.invokeLater(() -> new AlgorithmVisualizer());

	}

}
