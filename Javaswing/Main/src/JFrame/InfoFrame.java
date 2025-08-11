package JFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class InfoFrame extends JFrame {

    private BufferedImage backgroundImage;
    private static final Color BACKGROUND_COLOR = new Color(255, 240, 245);

    public InfoFrame() {
        setupFrame();
        setupBackground();
        addInfoPanel();
    }

    private void setupFrame() {
        setTitle("QUẢN LÝ THÔNG TIN HOA");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void setupBackground() {
        try {
            backgroundImage = ImageIO.read(new File("resources/images/background.jpg"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy ảnh nền: resources/images/background.jpg", "Lỗi", JOptionPane.ERROR_MESSAGE);
            System.err.println("Lỗi tải ảnh nền: " + e.getMessage());
        }

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(BACKGROUND_COLOR);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);
    }

    private void addInfoPanel() {
        Info infoPanel = new Info();
        ((JPanel)getContentPane()).add(infoPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new InfoFrame().setVisible(true);
        });
    }
}