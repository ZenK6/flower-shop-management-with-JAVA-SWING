// File: JFrame/PromotionManagementFrame.java
package JFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Date; // Để xử lý ngày tháng

public class PromotionManagementFrame extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(PromotionManagementFrame.class.getName());

    private final DAO promotionDAO; // Sử dụng DAO chung để tương tác database
    private DefaultTableModel promotionTableModel;
    private JTable promotionTable;

    // Input fields for Promotion details
    private JTextField txtPromotionId, txtPromotionCode, txtPromotionName, txtDescription, txtDiscountPercentage, txtDiscountAmount;
    private JTextField txtStartDate, txtEndDate; // Sử dụng JTextField cho ngày tháng, có thể dùng JDatePicker nếu muốn tốt hơn
    private JComboBox<String> cmbStatus; // Trạng thái: Active, Inactive

    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnBackToMenu;

    // Bảng màu tương tự để giữ phong cách nhất quán
    private static final Color PRIMARY_COLOR = new Color(139, 195, 74); // Xanh lá cây nhạt (Leaf Green)
    private static final Color ACCENT_COLOR = new Color(255, 193, 7);  // Vàng cam (Amber)
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245); // Xám nhạt
    private static final Color TEXT_COLOR = new Color(50, 50, 50); // Xám đậm (Dùng cho tiêu đề và label)
    private static final Color TABLE_HEADER_COLOR = new Color(102, 187, 106); // Xanh lá cây đậm hơn
    private static final Color BUTTON_BACKGROUND_COLOR = new Color(76, 175, 80); // Xanh lá cây đậm (Màu nền nút)

    public PromotionManagementFrame() {
        super("Quản Lý Khuyến Mãi & Ưu Đãi (Flower Shop)");
        promotionDAO = DAO.getInstance(); // Khởi tạo DAO

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1400, 750); // Tăng kích thước để chứa nhiều trường hơn
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BACKGROUND_COLOR);

        initializeUI();
        loadPromotionData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

        // --- Header Panel ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel titleLabel = new JLabel("QUẢN LÝ KHUYẾN MÃI & ƯU ĐÃI", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // --- Main Content Panel (Left: Data Table, Right: Detail & Actions) ---
        JPanel mainContentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContentPanel.setBackground(BACKGROUND_COLOR);

        // --- Left Panel: Promotion Data Table ---
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                               "Danh Sách Chương Trình Khuyến Mãi",
                                                               0, 0,
                                                               new Font("Segoe UI", Font.BOLD, 16),
                                                               TEXT_COLOR));

        String[] columnNames = {"ID", "Mã KM", "Tên Chương Trình", "Mô Tả", "% Giảm", "Giá Trị Giảm", "Ngày Bắt Đầu", "Ngày Kết Thúc", "Trạng Thái"};
        promotionTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép chỉnh sửa trực tiếp trên bảng
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) { // Promotion ID
                    return Integer.class;
                } else if (columnIndex == 4) { // Discount Percentage
                    return Double.class;
                } else if (columnIndex == 5) { // Discount Amount
                    return Double.class;
                }
                return Object.class;
            }
        };
        promotionTable = new JTable(promotionTableModel);
        promotionTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        promotionTable.setRowHeight(30);
        promotionTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        promotionTable.getTableHeader().setBackground(TABLE_HEADER_COLOR);
        promotionTable.getTableHeader().setForeground(Color.WHITE);
        promotionTable.setSelectionBackground(ACCENT_COLOR.brighter());
        promotionTable.setSelectionForeground(TEXT_COLOR);
        promotionTable.setGridColor(new Color(220, 220, 220));
        promotionTable.setFillsViewportHeight(true);

        // Căn giữa tiêu đề cột
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < promotionTable.getColumnCount(); i++) {
            promotionTable.getColumnModel().getColumn(i).setHeaderRenderer(centerRenderer);
        }

        promotionTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (c instanceof JLabel) {
                    JLabel label = (JLabel) c;
                    label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
                    // Căn giữa cho các cột số
                    if (column == 0 || column == 4 || column == 5) {
                        label.setHorizontalAlignment(SwingConstants.CENTER);
                    } else {
                        label.setHorizontalAlignment(SwingConstants.LEFT);
                    }
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(promotionTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainContentPanel.add(tablePanel);

        // Xử lý sự kiện khi click vào bảng
        promotionTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = promotionTable.getSelectedRow();
                if (selectedRow >= 0) {
                    txtPromotionId.setText(promotionTableModel.getValueAt(selectedRow, 0).toString());
                    txtPromotionCode.setText(promotionTableModel.getValueAt(selectedRow, 1).toString());
                    txtPromotionName.setText(promotionTableModel.getValueAt(selectedRow, 2).toString());
                    txtDescription.setText(promotionTableModel.getValueAt(selectedRow, 3).toString());
                    txtDiscountPercentage.setText(promotionTableModel.getValueAt(selectedRow, 4).toString());
                    txtDiscountAmount.setText(promotionTableModel.getValueAt(selectedRow, 5).toString());
                    txtStartDate.setText(promotionTableModel.getValueAt(selectedRow, 6).toString());
                    txtEndDate.setText(promotionTableModel.getValueAt(selectedRow, 7).toString());
                    cmbStatus.setSelectedItem(promotionTableModel.getValueAt(selectedRow, 8).toString());
                    txtPromotionId.setEditable(false); // ID không được chỉnh sửa
                }
            }
        });

        // --- Right Panel: Detail Input & Action Buttons ---
        JPanel detailAndActionPanel = new JPanel(new BorderLayout(10, 10));
        detailAndActionPanel.setBackground(Color.WHITE);
        detailAndActionPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                         "Thông Tin Chương Trình Khuyến Mãi",
                                                                         0, 0,
                                                                         new Font("Segoe UI", Font.BOLD, 16),
                                                                         TEXT_COLOR));

        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font textFieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        // Row 0: Promotion ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        inputPanel.add(createLabel("ID KM:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8;
        txtPromotionId = createTextField(textFieldFont);
        txtPromotionId.setEditable(false);
        inputPanel.add(txtPromotionId, gbc);

        // Row 1: Promotion Code
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(createLabel("Mã Khuyến Mãi:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtPromotionCode = createTextField(textFieldFont);
        inputPanel.add(txtPromotionCode, gbc);

        // Row 2: Promotion Name
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(createLabel("Tên Chương Trình:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        txtPromotionName = createTextField(textFieldFont);
        inputPanel.add(txtPromotionName, gbc);

        // Row 3: Description
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(createLabel("Mô Tả:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        txtDescription = createTextField(textFieldFont);
        inputPanel.add(txtDescription, gbc);

        // Row 4: Discount Percentage
        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(createLabel("% Giảm Giá:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        txtDiscountPercentage = createTextField(textFieldFont);
        inputPanel.add(txtDiscountPercentage, gbc);

        // Row 5: Discount Amount
        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(createLabel("Giá Trị Giảm:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        txtDiscountAmount = createTextField(textFieldFont);
        inputPanel.add(txtDiscountAmount, gbc);

        // Row 6: Start Date
        gbc.gridx = 0; gbc.gridy = 6;
        inputPanel.add(createLabel("Ngày Bắt Đầu (YYYY-MM-DD):", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        txtStartDate = createTextField(textFieldFont);
        inputPanel.add(txtStartDate, gbc);

        // Row 7: End Date
        gbc.gridx = 0; gbc.gridy = 7;
        inputPanel.add(createLabel("Ngày Kết Thúc (YYYY-MM-DD):", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        txtEndDate = createTextField(textFieldFont);
        inputPanel.add(txtEndDate, gbc);

        // Row 8: Status
        gbc.gridx = 0; gbc.gridy = 8;
        inputPanel.add(createLabel("Trạng Thái:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 8;
        String[] statuses = {"Active", "Inactive"};
        cmbStatus = new JComboBox<>(statuses);
        cmbStatus.setFont(textFieldFont);
        cmbStatus.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        inputPanel.add(cmbStatus, gbc);


        detailAndActionPanel.add(inputPanel, BorderLayout.CENTER);
        mainContentPanel.add(detailAndActionPanel);
        add(mainContentPanel, BorderLayout.CENTER);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(PRIMARY_COLOR.darker());

        btnAdd = createButton("Thêm Khuyến Mãi", ImageUtils.loadImageIcon("/images/add_icon.png", 20, 20));
        btnUpdate = createButton("Cập Nhật Khuyến Mãi", ImageUtils.loadImageIcon("/images/edit_icon.png", 20, 20));
        btnDelete = createButton("Xóa Khuyến Mãi", ImageUtils.loadImageIcon("/images/delete_icon.png", 20, 20));
        btnRefresh = createButton("Làm Mới Dữ Liệu", ImageUtils.loadImageIcon("/images/refresh_icon.png", 20, 20));
        btnBackToMenu = createButton("Quay Lại Menu Chính", ImageUtils.loadImageIcon("/images/back_icon.png", 20, 20));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnBackToMenu);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- Add Action Listeners ---
        btnAdd.addActionListener(e -> addPromotion());
        btnUpdate.addActionListener(e -> updatePromotion());
        btnDelete.addActionListener(e -> deletePromotion());
        btnRefresh.addActionListener(e -> refreshData());
        btnBackToMenu.addActionListener(e -> backToMenu());
    }

    // Helper methods for UI components (tái sử dụng từ các frame khác)
    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JTextField createTextField(Font font) {
        JTextField textField = new JTextField(20);
        textField.setFont(font);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return textField;
    }

    private JButton createButton(String text, ImageIcon icon) {
        JButton button = new JButton(text, icon);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(BUTTON_BACKGROUND_COLOR);
        button.setForeground(BUTTON_BACKGROUND_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BUTTON_BACKGROUND_COLOR.darker(), 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BUTTON_BACKGROUND_COLOR.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(BUTTON_BACKGROUND_COLOR);
            }
        });
        return button;
    }

    // --- Database Operations for Promotions ---

    private void loadPromotionData() {
        promotionTableModel.setRowCount(0); // Xóa tất cả các hàng hiện có
        try {
            List<DAO.Promotion> promotions = promotionDAO.getAllPromotions(); // Cần thêm phương thức này vào DAO
            for (DAO.Promotion promo : promotions) {
                promotionTableModel.addRow(new Object[]{
                    promo.getPromotionId(),
                    promo.getPromotionCode(),
                    promo.getPromotionName(),
                    promo.getDescription(),
                    promo.getDiscountPercentage(),
                    promo.getDiscountAmount(),
                    promo.getStartDate(),
                    promo.getEndDate(),
                    promo.getStatus()
                });
            }
            LOGGER.info("Đã tải dữ liệu khuyến mãi thành công.");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu khuyến mãi", e);
            showError("Lỗi khi tải dữ liệu khuyến mãi: " + e.getMessage());
        }
    }

    private void addPromotion() {
        try {
            String code = txtPromotionCode.getText().trim();
            String name = txtPromotionName.getText().trim();
            String description = txtDescription.getText().trim();
            double discountPercentage = 0.0;
            double discountAmount = 0.0;
            Date startDate = null;
            Date endDate = null;
            String status = (String) cmbStatus.getSelectedItem();

            if (code.isEmpty() || name.isEmpty() || status.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ Mã Khuyến Mãi, Tên Chương Trình và Trạng Thái.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Xử lý giá trị giảm giá
            try {
                if (!txtDiscountPercentage.getText().trim().isEmpty()) {
                    discountPercentage = Double.parseDouble(txtDiscountPercentage.getText().trim());
                }
                if (!txtDiscountAmount.getText().trim().isEmpty()) {
                    discountAmount = Double.parseDouble(txtDiscountAmount.getText().trim());
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Phần trăm giảm giá hoặc Giá trị giảm không hợp lệ. Vui lòng nhập số.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Xử lý ngày tháng
            try {
                if (!txtStartDate.getText().trim().isEmpty()) {
                    startDate = Date.valueOf(txtStartDate.getText().trim());
                }
                if (!txtEndDate.getText().trim().isEmpty()) {
                    endDate = Date.valueOf(txtEndDate.getText().trim());
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Định dạng ngày tháng không hợp lệ. Vui lòng sử dụng định dạng YYYY-MM-DD.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Tạo đối tượng Promotion (cần định nghĩa lớp này trong DAO)
            DAO.Promotion newPromo = new DAO.Promotion(0, code, name, description, discountPercentage, discountAmount, startDate, endDate, status);

            if (promotionDAO.addPromotion(newPromo)) { // Cần thêm phương thức này vào DAO
                JOptionPane.showMessageDialog(this, "Thêm chương trình khuyến mãi thành công!");
                refreshData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm chương trình khuyến mãi thất bại. Có thể mã khuyến mãi đã tồn tại hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm chương trình khuyến mãi", ex);
            showError("Lỗi khi thêm chương trình khuyến mãi: " + ex.getMessage());
        }
    }

    private void updatePromotion() {
        int selectedRow = promotionTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chương trình khuyến mãi để cập nhật.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int promotionId = (int) promotionTableModel.getValueAt(selectedRow, 0);
            String code = txtPromotionCode.getText().trim();
            String name = txtPromotionName.getText().trim();
            String description = txtDescription.getText().trim();
            double discountPercentage = 0.0;
            double discountAmount = 0.0;
            Date startDate = null;
            Date endDate = null;
            String status = (String) cmbStatus.getSelectedItem();

            if (code.isEmpty() || name.isEmpty() || status.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ Mã Khuyến Mãi, Tên Chương Trình và Trạng Thái.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Xử lý giá trị giảm giá
            try {
                if (!txtDiscountPercentage.getText().trim().isEmpty()) {
                    discountPercentage = Double.parseDouble(txtDiscountPercentage.getText().trim());
                }
                if (!txtDiscountAmount.getText().trim().isEmpty()) {
                    discountAmount = Double.parseDouble(txtDiscountAmount.getText().trim());
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Phần trăm giảm giá hoặc Giá trị giảm không hợp lệ. Vui lòng nhập số.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Xử lý ngày tháng
            try {
                if (!txtStartDate.getText().trim().isEmpty()) {
                    startDate = Date.valueOf(txtStartDate.getText().trim());
                }
                if (!txtEndDate.getText().trim().isEmpty()) {
                    endDate = Date.valueOf(txtEndDate.getText().trim());
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Định dạng ngày tháng không hợp lệ. Vui lòng sử dụng định dạng YYYY-MM-DD.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Tạo đối tượng Promotion (cần định nghĩa lớp này trong DAO)
            DAO.Promotion updatedPromo = new DAO.Promotion(promotionId, code, name, description, discountPercentage, discountAmount, startDate, endDate, status);

            if (promotionDAO.updatePromotion(updatedPromo)) { // Cần thêm phương thức này vào DAO
                JOptionPane.showMessageDialog(this, "Cập nhật chương trình khuyến mãi thành công!");
                refreshData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật chương trình khuyến mãi thất bại. Không tìm thấy ID này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showError("ID khuyến mãi không hợp lệ.");
            LOGGER.log(Level.WARNING, "Lỗi định dạng ID khuyến mãi khi cập nhật", ex);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật chương trình khuyến mãi", ex);
            showError("Lỗi khi cập nhật chương trình khuyến mãi: " + ex.getMessage());
        }
    }

    private void deletePromotion() {
        int selectedRow = promotionTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chương trình khuyến mãi để xóa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int promotionIdToDelete = (int) promotionTableModel.getValueAt(selectedRow, 0);
        String promoCode = promotionTableModel.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa khuyến mãi '" + promoCode + "' (ID: " + promotionIdToDelete + ") không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (promotionDAO.deletePromotion(promotionIdToDelete)) { // Cần thêm phương thức này vào DAO
                    JOptionPane.showMessageDialog(this, "Xóa chương trình khuyến mãi thành công!");
                    refreshData();
                    clearInputFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa chương trình khuyến mãi thất bại. Không tìm thấy ID này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Lỗi khi xóa chương trình khuyến mãi", ex);
                showError("Lỗi khi xóa chương trình khuyến mãi: " + ex.getMessage());
            }
        }
    }

    private void refreshData() {
        clearInputFields();
        loadPromotionData();
    }

    private void backToMenu() {
        dispose();
        MenuFrame menuFrame = new MenuFrame(); // Đảm bảo MenuFrame của bạn tồn tại
        menuFrame.setVisible(true);
    }

    private void clearInputFields() {
        txtPromotionId.setText("");
        txtPromotionCode.setText("");
        txtPromotionName.setText("");
        txtDescription.setText("");
        txtDiscountPercentage.setText("");
        txtDiscountAmount.setText("");
        txtStartDate.setText("");
        txtEndDate.setText("");
        cmbStatus.setSelectedIndex(0); // Đặt lại về lựa chọn đầu tiên
        txtPromotionId.setEditable(false);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new PromotionManagementFrame().setVisible(true);
        });
    }
}