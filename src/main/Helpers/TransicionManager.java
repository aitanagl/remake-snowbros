package Helpers;

import javax.swing.*;
import java.awt.*;

public class TransicionManager {
    private final JLayeredPane layeredPane;

    public TransicionManager(JLayeredPane layeredPane) {
        this.layeredPane = layeredPane;
    }

    public void reproducirTransicion(Runnable cambioDeNivel) {
        OverlayPanel overlay = new OverlayPanel();
        overlay.setBounds(0, 0, layeredPane.getWidth(), layeredPane.getHeight());
        layeredPane.add(overlay, JLayeredPane.DRAG_LAYER);
        layeredPane.repaint();

        new Thread(() -> {
            try {
                //FADE-IN
                for (int i = 0; i <= 255; i += 5) {
                    overlay.setAlpha(i);
                    Thread.sleep(15);
                }

                SwingUtilities.invokeAndWait(cambioDeNivel);
                Thread.sleep(300);

                // FADE-OUT
                for (int j = 255; j >= 0; j -= 5) {
                    overlay.setAlpha(j);
                    Thread.sleep(15);
                }

                SwingUtilities.invokeLater(() -> {
                    layeredPane.remove(overlay);
                    layeredPane.repaint();
                });
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
        }).start();

    }

    class OverlayPanel extends JPanel {
        private int alpha = 0;

        public OverlayPanel() {
            setOpaque(false);
        }

        public void setAlpha(int a) {
            alpha = a;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setComposite(AlphaComposite.SrcOver.derive(alpha / 255f));
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }
}

