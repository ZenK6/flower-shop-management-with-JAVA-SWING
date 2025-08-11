package JFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Info extends JPanel {

    private static final Logger LOGGER = Logger.getLogger(Info.class.getName());

    private DAO dao;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtTenHoa, txtGia, txtSoLuong, txtNgayNhap, txtMauSac;
    private JComboBox<String> comboLoaiSP;
    private JLabel lblPreview;
    private JButton btnChonAnh;
    private String tenFileAnh = "default_flower.jpg";

    private static final Color PRIMARY_COLOR = new Color(255, 105, 180);
    private static final Color ACCENT_COLOR = new Color(255, 220, 230);
    private static final Color BACKGROUND_COLOR = new Color(255, 240, 245);
    private static final Color TEXT_COLOR = new Color(80, 0, 40);
    private static final Color TABLE_HEADER_COLOR = new Color(200, 50, 120);
    private static final Color BUTTON_COLOR = new Color(255, 50, 150);

    private static final Color MENU_BUTTON_TEXT_COLOR = new Color(50, 50, 50);
    private static final Color CHON_ANH_BUTTON_TEXT_COLOR = new Color(50, 50, 50);
    private static final Color ACTION_BUTTON_TEXT_COLOR = new Color(50, 50, 50);

    private static final Dimension PREVIEW_IMAGE_SIZE = new Dimension(150, 150);
    private static final int TABLE_ICON_SIZE = 50;

    public Info() {
        dao = DAO.getInstance();
        initializeUI();
        loadDuLieu();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setOpaque(false);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton btnMenu = createStyledButton("Menu", () -> {
            Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof JFrame) {
                ((JFrame) window).dispose();
            }
            new MenuFrame().setVisible(true);
        }, MENU_BUTTON_TEXT_COLOR);
        btnMenu.setPreferredSize(new Dimension(100, 40));

        JLabel titleLabel = new JLabel("QUẢN LÝ SHOP HOA", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(btnMenu, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        JPanel contentAreaPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentAreaPanel.setOpaque(false);

        contentAreaPanel.add(createFormPanel());
        contentAreaPanel.add(createTablePanel());

        add(contentAreaPanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel() {
        JPanel wrapperPanel = new JPanel(new BorderLayout(10, 10));
        wrapperPanel.setBackground(Color.WHITE);
        wrapperPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                 "Danh Sách Hoa",
                                                                 0, 0,
                                                                 new Font("Segoe UI", Font.BOLD, 16),
                                                                 TEXT_COLOR));

        model = new DefaultTableModel(new Object[]{"TÊN HOA", "GIÁ (VNĐ)", "SỐ LƯỢNG", "NGÀY NHẬP", "MÀU SẮC", "LOẠI SP", "ẢNH"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 6 ? ImageIcon.class : Object.class;
            }
        };

        table = new JTable(model) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                ((JComponent)c).setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

                Color bg = row % 2 == 0 ? ACCENT_COLOR.brighter() : Color.WHITE;
                String loaiSP = (String) model.getValueAt(row, 5);
                if ("Hàng bán chạy".equals(loaiSP)) {
                    bg = new Color(255, 220, 220);
                } else if ("Hàng mới nhất".equals(loaiSP)) {
                    bg = new Color(220, 255, 220);
                }

                c.setBackground(bg);
                c.setForeground(TEXT_COLOR.darker());

                if (isRowSelected(row)) {
                    c.setBackground(PRIMARY_COLOR.brighter());
                    c.setForeground(Color.WHITE);
                }
                return c;
            }
        };

        table.setDefaultRenderer(ImageIcon.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = new JLabel();
                if (value instanceof ImageIcon) {
                    label.setIcon((ImageIcon) value);
                }
                label.setHorizontalAlignment(JLabel.CENTER);
                Color bg = row % 2 == 0 ? ACCENT_COLOR.brighter() : Color.WHITE;
                String loaiSP = (String) model.getValueAt(row, 5);
                if ("Hàng bán chạy".equals(loaiSP)) {
                    bg = new Color(255, 220, 220);
                } else if ("Hàng mới nhất".equals(loaiSP)) {
                    bg = new Color(220, 255, 220);
                }
                label.setBackground(bg);
                label.setOpaque(true);
                if (isSelected) {
                    label.setBackground(PRIMARY_COLOR.brighter());
                }
                return label;
            }
        });

        table.setRowHeight(TABLE_ICON_SIZE + 10);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(ACCENT_COLOR.brighter());
        table.setSelectionForeground(TEXT_COLOR);
        table.setGridColor(new Color(220, 220, 220));
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setBackground(TABLE_HEADER_COLOR);
        header.setForeground(Color.WHITE);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                setHorizontalAlignment(SwingConstants.CENTER);
                return this;
            }
        });
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtTenHoa.setText(model.getValueAt(selectedRow, 0).toString());
                    txtGia.setText(model.getValueAt(selectedRow, 1).toString());
                    txtSoLuong.setText(model.getValueAt(selectedRow, 2).toString());
                    txtNgayNhap.setText(model.getValueAt(selectedRow, 3).toString());
                    txtMauSac.setText(model.getValueAt(selectedRow, 4).toString());
                    comboLoaiSP.setSelectedItem(model.getValueAt(selectedRow, 5).toString());
                    
                    ImageIcon icon = (ImageIcon) model.getValueAt(selectedRow, 6);
                    if (icon != null) {
                        lblPreview.setIcon(new ImageIcon(icon.getImage().getScaledInstance(PREVIEW_IMAGE_SIZE.width, PREVIEW_IMAGE_SIZE.height, Image.SCALE_SMOOTH)));
                        tenFileAnh = icon.getDescription() != null ? icon.getDescription() : "default_flower.jpg";
                    } else {
                        loadDefaultImage();
                        tenFileAnh = "default_flower.jpg";
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        wrapperPanel.add(scrollPane, BorderLayout.CENTER);
        return wrapperPanel;
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblAnh = new JLabel("Ảnh sản phẩm:");
        JLabel lblTenHoa = new JLabel("Tên hoa:");
        JLabel lblGia = new JLabel("Giá (VNĐ):");
        JLabel lblSoLuong = new JLabel("Số lượng:");
        JLabel lblNgayNhap = new JLabel("Ngày nhập (yyyy-MM-dd):");
        JLabel lblMauSac = new JLabel("Màu sắc:");
        JLabel lblLoaiSP = new JLabel("Loại sản phẩm:");

        for (JLabel lbl : new JLabel[]{lblAnh, lblTenHoa, lblGia, lblSoLuong, lblNgayNhap, lblMauSac, lblLoaiSP}) {
            lbl.setFont(new Font("Arial", Font.BOLD, 14));
            lbl.setForeground(TEXT_COLOR);
        }

        txtTenHoa = new JTextField(18);
        txtGia = new JTextField(18);
        txtSoLuong = new JTextField(18);
        txtNgayNhap = new JTextField(18);
        txtMauSac = new JTextField(18);

        for (JTextField txt : new JTextField[]{txtTenHoa, txtGia, txtSoLuong, txtNgayNhap, txtMauSac}) {
            styleTextField(txt);
        }

        String[] loaiSPOptions = {"Không có", "Hàng bán chạy", "Hàng mới nhất"};
        comboLoaiSP = new JComboBox<>(loaiSPOptions);
        comboLoaiSP.setFont(new Font("Arial", Font.PLAIN, 14));
        comboLoaiSP.setBackground(Color.WHITE);
        comboLoaiSP.setForeground(TEXT_COLOR);
        comboLoaiSP.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR.brighter(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        lblPreview = new JLabel();
        lblPreview.setPreferredSize(PREVIEW_IMAGE_SIZE);
        lblPreview.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 2));
        lblPreview.setHorizontalAlignment(SwingConstants.CENTER);
        lblPreview.setVerticalAlignment(SwingConstants.CENTER);
        loadDefaultImage();

        btnChonAnh = createStyledButton("Chọn ảnh", this::chonAnh, CHON_ANH_BUTTON_TEXT_COLOR);
        btnChonAnh.setPreferredSize(new Dimension(140, 40));

        JPanel imageControlPanel = new JPanel(new BorderLayout(5, 5));
        imageControlPanel.setOpaque(false);
        imageControlPanel.add(lblPreview, BorderLayout.CENTER);
        imageControlPanel.add(btnChonAnh, BorderLayout.SOUTH);

        JButton btnThem = createStyledButton("THÊM", this::themHoa, ACTION_BUTTON_TEXT_COLOR);
        JButton btnXoa = createStyledButton("XÓA", this::xoaHoa, ACTION_BUTTON_TEXT_COLOR);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnThem);
        buttonPanel.add(btnXoa);

        int row = 0;
        gbc.gridx = 0; gbc.gridy = row++;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(imageControlPanel, gbc);

        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblTenHoa, gbc);
        gbc.gridx = 1;
        formPanel.add(txtTenHoa, gbc);

        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblGia, gbc);
        gbc.gridx = 1;
        formPanel.add(txtGia, gbc);

        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblSoLuong, gbc);
        gbc.gridx = 1;
        formPanel.add(txtSoLuong, gbc);

        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblNgayNhap, gbc);
        gbc.gridx = 1;
        formPanel.add(txtNgayNhap, gbc);

        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblMauSac, gbc);
        gbc.gridx = 1;
        formPanel.add(txtMauSac, gbc);

        gbc.gridx = 0; gbc.gridy = row++;
        formPanel.add(lblLoaiSP, gbc);
        gbc.gridx = 1;
        formPanel.add(comboLoaiSP, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        return formPanel;
    }

    private void loadDefaultImage() {
        try {
            BufferedImage img = ImageIO.read(new File("resources/images/default_flower.jpg"));
            ImageIcon icon = new ImageIcon(img.getScaledInstance(
                PREVIEW_IMAGE_SIZE.width, PREVIEW_IMAGE_SIZE.height, Image.SCALE_SMOOTH));
            lblPreview.setIcon(icon);
            lblPreview.setText("");
        } catch (Exception e) {
            lblPreview.setIcon(null);
            lblPreview.setText("Không tìm thấy ảnh mặc định");
            LOGGER.log(Level.WARNING, "Lỗi tải ảnh mặc định: " + e.getMessage(), e);
        }
    }

    private void chonAnh() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn ảnh sản phẩm");
        fileChooser.setAcceptAllFileFilterUsed(false);
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Image files", ImageIO.getReaderFileSuffixes());
        fileChooser.addChoosableFileFilter(filter);
        
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            tenFileAnh = selectedFile.getName();
            
            try {
                BufferedImage img = ImageIO.read(selectedFile);
                ImageIcon icon = new ImageIcon(img.getScaledInstance(
                    PREVIEW_IMAGE_SIZE.width, PREVIEW_IMAGE_SIZE.height, Image.SCALE_SMOOTH));
                lblPreview.setIcon(icon);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Không thể tải ảnh: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                LOGGER.log(Level.SEVERE, "Lỗi khi chọn ảnh: " + e.getMessage(), e);
                lblPreview.setIcon(null);
                lblPreview.setText("Lỗi tải ảnh");
            }
        }
    }

    private void styleTextField(JTextField textField) {
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR.brighter(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        textField.setBackground(Color.WHITE);
        textField.setForeground(TEXT_COLOR);
    }

    private JButton createStyledButton(String text, Runnable action, Color textColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(BUTTON_COLOR);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BUTTON_COLOR.darker(), 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(BUTTON_COLOR.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(BUTTON_COLOR);
            }
        });
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private JButton createStyledButton(String text, Runnable action) {
        return createStyledButton(text, action, Color.WHITE);
    }

    private void loadDuLieu() {
        model.setRowCount(0);
        try {
            List<DAO.Flower> flowers = dao.getAllFlowers();
            for (DAO.Flower flower : flowers) {
                ImageIcon icon = null;
                try {
                    BufferedImage img = ImageIO.read(new File("resources/images/" + flower.getTenFileAnh()));
                    icon = new ImageIcon(img.getScaledInstance(TABLE_ICON_SIZE, TABLE_ICON_SIZE, Image.SCALE_SMOOTH));
                    icon.setDescription(flower.getTenFileAnh());
                } catch (Exception e) {
                    LOGGER.log(Level.WARNING, "Không thể tải ảnh cho hoa '" + flower.getTxtTenHoa() + "': " + e.getMessage());
                    try {
                        BufferedImage img = ImageIO.read(new File("resources/images/default_flower.jpg"));
                        icon = new ImageIcon(img.getScaledInstance(TABLE_ICON_SIZE, TABLE_ICON_SIZE, Image.SCALE_SMOOTH));
                        icon.setDescription("default_flower.jpg");
                    } catch (Exception ex) {
                        LOGGER.log(Level.WARNING, "Không thể tải ảnh mặc định: " + ex.getMessage());
                        icon = null;
                    }
                }
                
                model.addRow(new Object[]{
                    flower.getTxtTenHoa(),
                    flower.getTxtGia(),
                    flower.getSoLuong(),
                    flower.getNgayNhap(),
                    flower.getMauSac(),
                    flower.getLoaiSanPham(),
                    icon
                });
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu hoa: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu hoa từ CSDL: " + e.getMessage(), "Lỗi Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void themHoa() {
        String tenHoa = txtTenHoa.getText().trim();
        String giaStr = txtGia.getText().trim();
        String soLuongStr = txtSoLuong.getText().trim();
        String ngayNhapStr = txtNgayNhap.getText().trim();
        String mauSac = txtMauSac.getText().trim();
        String loaiSanPham = (String) comboLoaiSP.getSelectedItem();

        if (tenHoa.isEmpty() || giaStr.isEmpty() || soLuongStr.isEmpty() || ngayNhapStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int gia = Integer.parseInt(giaStr);
            int soLuong = Integer.parseInt(soLuongStr);
            Date ngayNhap = Date.valueOf(ngayNhapStr);

            if (dao.addFlower(tenHoa, gia, soLuong, ngayNhap, mauSac, loaiSanPham, tenFileAnh)) {
                JOptionPane.showMessageDialog(this, "Thêm hoa thành công!");
                loadDuLieu();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm hoa thất bại. Có thể tên hoa đã tồn tại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá và số lượng phải là số nguyên", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Ngày nhập không đúng định dạng YYYY-MM-dd", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi SQL khi thêm hoa: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi database khi thêm hoa: " + e.getMessage(), "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Lỗi không xác định khi thêm hoa: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi không xác định khi thêm hoa: " + e.getMessage(), "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaHoa() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hoa cần xóa", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tenHoa = (String) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa hoa '" + tenHoa + "' không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (dao.deleteFlower(tenHoa)) {
                    JOptionPane.showMessageDialog(this, "Xóa hoa thành công!");
                    loadDuLieu();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa hoa thất bại. Không tìm thấy hoa có tên này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                LOGGER.log(Level.SEVERE, "Lỗi SQL khi xóa hoa: " + ex.getMessage(), ex);
                JOptionPane.showMessageDialog(this, "Lỗi database khi xóa hoa: " + ex.getMessage(), "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Lỗi không xác định khi xóa hoa: " + ex.getMessage(), ex);
                JOptionPane.showMessageDialog(this, "Lỗi không xác định khi xóa hoa: " + ex.getMessage(), "Lỗi hệ thống", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearFields() {
        txtTenHoa.setText("");
        txtGia.setText("");
        txtSoLuong.setText("");
        txtNgayNhap.setText("");
        txtMauSac.setText("");
        comboLoaiSP.setSelectedIndex(0);
        tenFileAnh = "default_flower.jpg";
        loadDefaultImage();
        table.clearSelection();
    }
}