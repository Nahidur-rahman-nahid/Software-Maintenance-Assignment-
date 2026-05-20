package edu.cmu.hcii.paint;

import javax.swing.SwingUtilities;

public class PaintMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaintWindow(800, 600));
    }
}
