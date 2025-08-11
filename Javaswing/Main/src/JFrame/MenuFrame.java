package JFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuFrame extends JFrame {

    public MenuFrame() {
        setTitle("Quản lý Shop Hoa - Menu");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel backgroundPanel = new JPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        backgroundPanel.setBackground(new Color(255, 240, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Quản Lý Cửa Hàng Bán Hoa", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(new Color(80, 0, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0.1;
        backgroundPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.weighty = 0.0;

        JButton btnManageFlowers = createMenuButton("Quản Lý Hoa");
        btnManageFlowers.addActionListener(e -> {
            new InfoFrame().setVisible(true);
            dispose();
        });
        gbc.gridx = 0;
        gbc.gridy = 1;
        backgroundPanel.add(btnManageFlowers, gbc);

        JButton btnManageOrders = createMenuButton("Quản Lý Đơn Hàng");
        btnManageOrders.addActionListener(e -> {
            new OrderFrame().setVisible(true);
            dispose();
        });
        gbc.gridx = 1;
        gbc.gridy = 1;
        backgroundPanel.add(btnManageOrders, gbc);

        JButton btnManageEmployees = createMenuButton("Quản Lý Nhân Viên");
        btnManageEmployees.addActionListener(e -> {
            new EmployeeFrame().setVisible(true);
            dispose();
        });
        gbc.gridx = 0;
        gbc.gridy = 2;
        backgroundPanel.add(btnManageEmployees, gbc);

        JButton btnManagePromotions = createMenuButton("Quản Lý Khuyến Mãi");
        btnManagePromotions.addActionListener(e -> {
            new PromotionFrame().setVisible(true);
            dispose();
        });
        gbc.gridx = 1;
        gbc.gridy = 2;
        backgroundPanel.add(btnManagePromotions, gbc);

        JButton btnManageFinance = createMenuButton("Quản Lý Thu Chi");
        btnManageFinance.addActionListener(e -> {
            JFrame financeFrame = new JFrame("Quản Lý Thu Chi");
            financeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            financeFrame.setSize(1200, 700);
            financeFrame.setLocationRelativeTo(null);
            financeFrame.add(new FinancePanel());
            financeFrame.setVisible(true);
            dispose();
        });
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        backgroundPanel.add(btnManageFinance, gbc);

        JButton btnLogout = createMenuButton("Đăng Xuất");
        btnLogout.setBackground(new Color(200, 50, 50));
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn đăng xuất?", "Xác nhận đăng xuất", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                JOptionPane.showMessageDialog(null, "Đã đăng xuất.");
            }
        });
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        backgroundPanel.add(btnLogout, gbc);

        add(backgroundPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 18));
        button.setBackground(new Color(255, 105, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(200, 50, 120));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 105, 180));
            }
        });
        return button;
    }

    public static class InfoFrame extends JFrame {
        public InfoFrame() {
            setTitle("Quản Lý Hoa");
            setSize(1000, 700);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
            add(new Info());
        }
    }
    public static class OrderFrame extends JFrame {
        public OrderFrame() {
            setTitle("Quản Lý Đơn Hàng");
            setSize(1000, 700);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
        }
    }
    public static class EmployeeFrame extends JFrame {
        public EmployeeFrame() {
            setTitle("Quản Lý Nhân Viên");
            setSize(1000, 700);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
        }
    }
    public static class PromotionFrame extends JFrame {
        public PromotionFrame() {
            setTitle("Quản Lý Khuyến Mãi");
            setSize(1000, 700);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuFrame().setVisible(true));
    }
}