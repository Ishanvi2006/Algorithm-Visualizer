package com.first;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.awt.Color;

import com.first.ThemeManager;  // Adjust this package name if necessary



public class SortingVisualizer extends JFrame {
    private JComboBox<String> algorithmComboBox;
    private JButton startButton, resetButton, stopButton;
    private JSlider speedSlider, sizeSlider;
    private SortPanel sortPanel;
    private volatile boolean shouldStop = false;

    public SortingVisualizer() {
        setTitle("Sorting Algorithm Visualizer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Control Panel at the top
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(230, 240, 255));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        controlPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        algorithmComboBox = new JComboBox<>(new String[]{
            "Bubble Sort", "Selection Sort", "Insertion Sort",
            "Merge Sort", "Quick Sort", "Heap Sort", "Counting Sort", "Radix Sort"
        });

        startButton = new JButton("Start");
        resetButton = new JButton("Reset");
        stopButton = new JButton("Stop");

        speedSlider = new JSlider(1, 100, 50);
        speedSlider.setMajorTickSpacing(25);
        speedSlider.setPaintTicks(true);
        speedSlider.setToolTipText("Adjust speed");

        sizeSlider = new JSlider(10, 150, 50);
        sizeSlider.setMajorTickSpacing(20);
        sizeSlider.setPaintTicks(true);
        sizeSlider.setToolTipText("Adjust array size");
        
      JButton themeButton = new JButton("Toggle Theme");
//        themeButton.addActionListener(e -> {
//            ThemeManager.toggleTheme();
//            ThemeManager.applyTheme(this);
//            sortPanel.repaint();
//        });

        

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.1;
        controlPanel.add(new JLabel("Algorithm:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.5;
        controlPanel.add(algorithmComboBox, gbc);
        gbc.gridx = 2; gbc.weightx = 0.1;
        controlPanel.add(startButton, gbc);
        gbc.gridx = 3;
        controlPanel.add(resetButton, gbc);
        gbc.gridx = 4;
        controlPanel.add(stopButton, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        controlPanel.add(new JLabel("Speed:"), gbc);
        gbc.gridx = 1;
        controlPanel.add(speedSlider, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        controlPanel.add(new JLabel("Size:"), gbc);
        gbc.gridx = 1;
        controlPanel.add(sizeSlider, gbc);
        
        gbc.gridx = 5;
        controlPanel.add(themeButton, gbc);


        add(controlPanel, BorderLayout.NORTH);

        sortPanel = new SortPanel();
        add(sortPanel, BorderLayout.CENTER);

        startButton.addActionListener(e -> {
            shouldStop = false; // Reset stop flag
            String algo = (String) algorithmComboBox.getSelectedItem();

            switch (algo) {
            case "Bubble Sort":
                runBubbleSort();
                break;
            case "Selection Sort":
                runSelectionSort();
                break;
            case "Insertion Sort":
                runInsertionSort();
                break;
            case "Merge Sort":
                runMergeSort();
                break;
            case "Quick Sort":
                runQuickSort();
                break;
            case "Heap Sort":
                runHeapSort();
                break;
            case "Counting Sort":
                runCountingSort();
                break;
            case "Radix Sort":
                runRadixSort();
                break;
            default:
                JOptionPane.showMessageDialog(this, algo + " will be implemented soon!");
        }

        });

        stopButton.addActionListener(e -> shouldStop = true);

        resetButton.addActionListener(e -> {
            shouldStop = true;
            sortPanel.resetArray(sizeSlider.getValue());
        });

        sizeSlider.addChangeListener(e -> {
            if (!sizeSlider.getValueIsAdjusting()) {
                sortPanel.resetArray(sizeSlider.getValue());
            }
        });

        setVisible(true);
    }

    private void runBubbleSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();
            int n = array.length;
            try {
                for (int i = 0; i < n - 1 && !shouldStop; i++) {
                    for (int j = 0; j < n - i - 1 && !shouldStop; j++) {
                        if (array[j] > array[j + 1]) {
                            int temp = array[j];
                            array[j] = array[j + 1];
                            array[j + 1] = temp;
                            sortPanel.repaint();
                            Thread.sleep(getDelay());
                        }
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void runSelectionSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();
            int n = array.length;

            try {
                for (int i = 0; i < n - 1 && !shouldStop; i++) {
                    int minIdx = i;
                    for (int j = i + 1; j < n && !shouldStop; j++) {
                        if (array[j] < array[minIdx]) {
                            minIdx = j;
                        }
                        sortPanel.repaint();
                        Thread.sleep(getDelay());
                    }

                    // Swap if needed
                    if (minIdx != i) {
                        int temp = array[i];
                        array[i] = array[minIdx];
                        array[minIdx] = temp;
                        sortPanel.repaint();
                        Thread.sleep(getDelay());
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void runInsertionSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();
            int n = array.length;

            try {
                for (int i = 1; i < n && !shouldStop; i++) {
                    int key = array[i];
                    int j = i - 1;

                    while (j >= 0 && array[j] > key && !shouldStop) {
                        array[j + 1] = array[j];
                        j--;
                        sortPanel.repaint();
                        Thread.sleep(getDelay());
                    }
                    array[j + 1] = key;
                    sortPanel.repaint();
                    Thread.sleep(getDelay());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    private void runMergeSort() {
        new Thread(() -> {
            shouldStop = false;
            int[] array = sortPanel.getArray();

            try {
                mergeSort(array, 0, array.length - 1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            startButton.setEnabled(true);
            stopButton.setEnabled(false);
        }).start();

        startButton.setEnabled(false);
        stopButton.setEnabled(true);
    }

    private void mergeSort(int[] array, int left, int right) throws InterruptedException {
        if (shouldStop) return;

        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
            sortPanel.repaint();
            Thread.sleep(getDelay());
        }
    }

    private void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = array[left + i];
        for (int j = 0; j < n2; j++) R[j] = array[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (shouldStop) return;

            if (L[i] <= R[j]) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
            sortPanel.repaint();
            try {
                Thread.sleep(getDelay());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        while (i < n1) {
            if (shouldStop) return;
            array[k++] = L[i++];
            sortPanel.repaint();
            try {
                Thread.sleep(getDelay());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        while (j < n2) {
            if (shouldStop) return;
            array[k++] = R[j++];
            sortPanel.repaint();
            try {
                Thread.sleep(getDelay());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    private void runQuickSort() {
        new Thread(() -> {
            shouldStop = false;
            int[] array = sortPanel.getArray();

            try {
                quickSort(array, 0, array.length - 1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            startButton.setEnabled(true);
            stopButton.setEnabled(false);
        }).start();

        startButton.setEnabled(false);
        stopButton.setEnabled(true);
    }

    private void quickSort(int[] array, int low, int high) throws InterruptedException {
        if (shouldStop) return;

        if (low < high) {
            int pi = partition(array, low, high);
            sortPanel.repaint();
            Thread.sleep(getDelay());

            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) throws InterruptedException {
        int pivot = array[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (shouldStop) return i;

            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                sortPanel.repaint();
                Thread.sleep(getDelay());
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        sortPanel.repaint();
        Thread.sleep(getDelay());

        return i + 1;
    }
    private void runHeapSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();
            int n = array.length;

            try {
                for (int i = n / 2 - 1; i >= 0 && !shouldStop; i--) {
                    heapify(array, n, i);
                }

                for (int i = n - 1; i >= 0 && !shouldStop; i--) {
                    int temp = array[0];
                    array[0] = array[i];
                    array[i] = temp;

                    sortPanel.repaint();
                    Thread.sleep(getDelay());

                    heapify(array, i, 0);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void heapify(int[] array, int n, int i) throws InterruptedException {
        if (shouldStop) return;

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && array[left] > array[largest])
            largest = left;

        if (right < n && array[right] > array[largest])
            largest = right;

        if (largest != i) {
            int swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

            sortPanel.repaint();
            Thread.sleep(getDelay());

            heapify(array, n, largest);
        }
    }
    private void runCountingSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();

            try {
                int max = Integer.MIN_VALUE;
                for (int num : array) {
                    if (num > max) max = num;
                }

                int[] count = new int[max + 1];
                for (int num : array) {
                    count[num]++;
                    Thread.sleep(getDelay() / 2);
                    sortPanel.repaint();
                }

                int index = 0;
                for (int i = 0; i <= max && !shouldStop; i++) {
                    while (count[i]-- > 0 && !shouldStop) {
                        array[index++] = i;
                        sortPanel.repaint();
                        Thread.sleep(getDelay());
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    private void runRadixSort() {
        new Thread(() -> {
            int[] array = sortPanel.getArray();

            try {
                int max = array[0];
                for (int i = 1; i < array.length; i++) {
                    if (array[i] > max)
                        max = array[i];
                }

                for (int exp = 1; max / exp > 0 && !shouldStop; exp *= 10) {
                    countingSortByDigit(array, exp);
                    sortPanel.repaint();
                    Thread.sleep(getDelay());
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void countingSortByDigit(int[] array, int exp) throws InterruptedException {
        int n = array.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n && !shouldStop; i++) {
            count[(array[i] / exp) % 10]++;
            sortPanel.repaint();
            Thread.sleep(getDelay() / 2);
        }

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0 && !shouldStop; i--) {
            int idx = (array[i] / exp) % 10;
            output[count[idx] - 1] = array[i];
            count[idx]--;
        }

        System.arraycopy(output, 0, array, 0, n);
    }



    private int getDelay() {
        return 101 - speedSlider.getValue();
    }

    class SortPanel extends JPanel {
        private int[] array;

        public SortPanel() {
            setBackground(Color.WHITE);
            resetArray(50);
        }

        public void resetArray(int size) {
            array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = (int) (Math.random() * (getHeight() - 50)) + 50;
            }
            repaint();
        }

        public int[] getArray() {
            return array;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Set background color using ThemeManager
            setBackground(ThemeManager.getBackgroundColor());

            // Don't do anything if array is null
            if (array == null) return;

            // Calculate width of each bar based on the panel width and array length
            int width = getWidth() / array.length;

            // Loop through the array and draw the bars
            for (int i = 0; i < array.length; i++) {
                // Set the color for the bars using ThemeManager
                g.setColor(ThemeManager.getBarColor());  
                
                // Draw the bar, with width determined by panel size and array length
                g.fillRect(i * width, getHeight() - array[i], width - 2, array[i]);

                // Set the color for the font using ThemeManager
                g.setColor(ThemeManager.getFontColor()); 
                
                // Set font style and size for the numbers above the bars
                g.setFont(new Font("Arial", Font.BOLD, 12)); 
                
                // Draw the number representing the value above each bar
                g.drawString(String.valueOf(array[i]), i * width + (width / 4), getHeight() - array[i] - 5);
            }
        }

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SortingVisualizer::new);
    }
}