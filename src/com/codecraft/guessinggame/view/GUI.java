package com.codecraft.guessinggame.view;

import javax.swing.JOptionPane;

public class GUI {

    public static int acceptNumber(String options) {
        String s = JOptionPane.showInputDialog(options);
        // Basic error handling for empty input or cancel
        if (s == null) return -1; // Handle cancel
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            display("Invalid input. Please enter a number.");
            return acceptNumber(options); // Recursive retry
        }
    }

    public static void display(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    public static int acceptNumbers(String menus) {
        String s1 = JOptionPane.showInputDialog(menus);
        if (s1 == null) return -1; 
        try {
            return Integer.parseInt(s1);
        } catch (NumberFormatException e) {
            display("Invalid input. Please enter a number.");
            return acceptNumbers(menus);
        }
    }
}