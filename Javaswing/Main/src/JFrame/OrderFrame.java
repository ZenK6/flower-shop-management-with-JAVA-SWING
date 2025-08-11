package JFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderFrame extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(OrderFrame.class.getName());
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    private final DAO orderDAO;
    private DefaultTableModel orderTableModel;
    private JTable orderTable;

    private JTextField txtOrderId;
    private JTextField txtCustomerName, txtPhoneNumber, txtAddress, txtOrderDate, txtTotalAmount, txtStatus, txtFlowerName, txtQuantity;
    private JButton btnAddOrder, btnDeleteOrder, btnRefreshOrders, btnBackToMenu;

    private static final Color PRIMARY_COLOR = new Color(139, 195, 74);
    private static final Color ACCENT_COLOR = new Color(255, 193, 7);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color TEXT_COLOR = new Color(50, 50, 50);
    private static final Color TABLE_HEADER_COLOR = new Color(102, 187, 106);
    private static final Color BUTTON_COLOR = new Color(76, 175, 80);

    public OrderFrame() {
        super("Quản Lý Đơn Hàng (Flower Shop)");
        orderDAO = DAO.getInstance();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BACKGROUND_COLOR);

        initializeUI();
        loadOrderData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel titleLabel = new JLabel("QUẢN LÝ ĐƠN HÀNG");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainContentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContentPanel.setBackground(BACKGROUND_COLOR);

        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                              "Danh Sách Đơn Hàng",
                                                              0, 0,
                                                              new Font("Segoe UI", Font.BOLD, 16),
                                                              TEXT_COLOR));

        String[] columnNames = {"ID Đơn", "Tên KH", "SĐT", "Địa chỉ", "Ngày Đặt", "Tổng tiền", "Trạng thái", "Tên Hoa", "Số lượng"};
        orderTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0 || columnIndex == 8) {
                    return Integer.class;
                } else if (columnIndex == 5) {
                    return Double.class;
                }
                return Object.class;
            }
        };
        orderTable = new JTable(orderTableModel);
        orderTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        orderTable.setRowHeight(30);
        orderTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        orderTable.getTableHeader().setBackground(TABLE_HEADER_COLOR);
        orderTable.getTableHeader().setForeground(Color.WHITE);
        orderTable.setSelectionBackground(ACCENT_COLOR.brighter());
        orderTable.setSelectionForeground(TEXT_COLOR);
        orderTable.setGridColor(new Color(220, 220, 220));
        orderTable.setFillsViewportHeight(true);

        orderTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (c instanceof JLabel) {
                    JLabel label = (JLabel) c;
                    label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(orderTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainContentPanel.add(tablePanel);

        orderTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = orderTable.getSelectedRow();
                if (selectedRow >= 0) {
                    txtOrderId.setText(orderTableModel.getValueAt(selectedRow, 0).toString());
                    txtCustomerName.setText(orderTableModel.getValueAt(selectedRow, 1).toString());
                    txtPhoneNumber.setText(orderTableModel.getValueAt(selectedRow, 2).toString());
                    txtAddress.setText(orderTableModel.getValueAt(selectedRow, 3).toString());
                    txtOrderDate.setText(orderTableModel.getValueAt(selectedRow, 4).toString());
                    txtTotalAmount.setText(orderTableModel.getValueAt(selectedRow, 5).toString());
                    txtStatus.setText(orderTableModel.getValueAt(selectedRow, 6).toString());
                    txtFlowerName.setText(orderTableModel.getValueAt(selectedRow, 7).toString());
                    txtQuantity.setText(orderTableModel.getValueAt(selectedRow, 8).toString());

                    txtOrderId.setEditable(false);
                }
            }
        });

        JPanel detailAndActionPanel = new JPanel(new BorderLayout(10, 10));
        detailAndActionPanel.setBackground(Color.WHITE);
        detailAndActionPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                        "Thông Tin Đơn Hàng",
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

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        inputPanel.add(createLabel("ID Đơn Hàng:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8;
        txtOrderId = createTextField(textFieldFont);
        txtOrderId.setEditable(false);
        inputPanel.add(txtOrderId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(createLabel("Tên Khách Hàng:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtCustomerName = createTextField(textFieldFont);
        inputPanel.add(txtCustomerName, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(createLabel("Số Điện Thoại:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        txtPhoneNumber = createTextField(textFieldFont);
        inputPanel.add(txtPhoneNumber, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(createLabel("Địa chỉ:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        txtAddress = createTextField(textFieldFont);
        inputPanel.add(txtAddress, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(createLabel("Ngày Đặt (YYYY-MM-DD):", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        txtOrderDate = createTextField(textFieldFont);
        inputPanel.add(txtOrderDate, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(createLabel("Tổng tiền:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        txtTotalAmount = createTextField(textFieldFont);
        inputPanel.add(txtTotalAmount, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        inputPanel.add(createLabel("Trạng thái:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        txtStatus = createTextField(textFieldFont);
        inputPanel.add(txtStatus, gbc);

        gbc.gridx = 0; gbc.gridy = 7;
        inputPanel.add(createLabel("Tên Hoa:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        txtFlowerName = createTextField(textFieldFont);
        inputPanel.add(txtFlowerName, gbc);

        gbc.gridx = 0; gbc.gridy = 8;
        inputPanel.add(createLabel("Số lượng:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 8;
        txtQuantity = createTextField(textFieldFont);
        inputPanel.add(txtQuantity, gbc);

        detailAndActionPanel.add(inputPanel, BorderLayout.CENTER);
        mainContentPanel.add(detailAndActionPanel);
        add(mainContentPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(PRIMARY_COLOR.darker());

        btnAddOrder = createButton("Thêm Đơn", ImageUtils.loadImageIcon("/images/add_icon.png", 20, 20));
        btnDeleteOrder = createButton("Xóa Đơn", ImageUtils.loadImageIcon("/images/delete_icon.png", 20, 20));
        btnRefreshOrders = createButton("Làm Mới", ImageUtils.loadImageIcon("/images/refresh_icon.png", 20, 20));
        btnBackToMenu = createButton("Quay Lại Menu", ImageUtils.loadImageIcon("/images/back_icon.png", 20, 20));

        buttonPanel.add(btnAddOrder);
        buttonPanel.add(btnDeleteOrder);
        buttonPanel.add(btnRefreshOrders);
        buttonPanel.add(btnBackToMenu);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAddOrder.addActionListener(e -> addOrder());
        btnDeleteOrder.addActionListener(e -> deleteOrder());
        btnRefreshOrders.addActionListener(e -> refreshData());
        btnBackToMenu.addActionListener(e -> backToMenu());
    }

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
        button.setBackground(BUTTON_COLOR);
        button.setForeground(BUTTON_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BUTTON_COLOR.darker(), 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BUTTON_COLOR.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(BUTTON_COLOR);
            }
        });
        return button;
    }

    private void loadOrderData() {
        orderTableModel.setRowCount(0);
        try {
            List<DAO.Order> orders = orderDAO.getAllOrders();
            for (DAO.Order order : orders) {
                orderTableModel.addRow(new Object[]{
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getPhoneNumber(),
                    order.getAddress(),
                    DATE_FORMAT.format(order.getOrderDate()),
                    order.getTotalAmount(),
                    order.getStatus(),
                    order.getFlowerName(),
                    order.getQuantity()
                });
            }
            LOGGER.info("Đã tải dữ liệu đơn hàng thành công.");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu đơn hàng", e);
            showError("Lỗi khi tải dữ liệu đơn hàng: " + e.getMessage());
        }
    }

    private void addOrder() {
        try {
            String customerName = txtCustomerName.getText().trim();
            String phoneNumber = txtPhoneNumber.getText().trim();
            String address = txtAddress.getText().trim();
            String orderDateStr = txtOrderDate.getText().trim();
            double totalAmount = Double.parseDouble(txtTotalAmount.getText().trim());
            String status = txtStatus.getText().trim();
            String flowerName = txtFlowerName.getText().trim();
            int quantity = Integer.parseInt(txtQuantity.getText().trim());

            if (customerName.isEmpty() || phoneNumber.isEmpty() || address.isEmpty() || orderDateStr.isEmpty() || status.isEmpty() || flowerName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ tất cả các trường thông tin đơn hàng.", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Date orderDate = null;
            try {
                java.util.Date parsedDate = DATE_FORMAT.parse(orderDateStr);
                orderDate = new Date(parsedDate.getTime());
            } catch (ParseException e) {
                showError("Định dạng ngày không hợp lệ. Vui lòng nhập theo định dạng YYYY-MM-DD.");
                LOGGER.log(Level.WARNING, "Lỗi định dạng ngày khi thêm đơn hàng", e);
                return;
            }

            if (orderDAO.addOrder(customerName, phoneNumber, address, orderDate, totalAmount, status, flowerName, quantity)) {
                JOptionPane.showMessageDialog(this, "Thêm đơn hàng thành công!");
                refreshData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm đơn hàng thất bại. Vui lòng kiểm tra lại thông tin.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showError("Vui lòng nhập đúng định dạng số cho Tổng tiền và Số lượng.");
            LOGGER.log(Level.WARNING, "Lỗi định dạng số khi thêm đơn hàng", ex);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm đơn hàng", ex);
            showError("Lỗi khi thêm đơn hàng: " + ex.getMessage());
        }
    }

    private void deleteOrder() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đơn hàng để xóa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object orderIdObj = orderTableModel.getValueAt(selectedRow, 0);
        int orderIdToDelete;
        try {
            if (orderIdObj instanceof Integer) {
                orderIdToDelete = (int) orderIdObj;
            } else {
                orderIdToDelete = ((Double) orderIdObj).intValue();
            }
        } catch (ClassCastException | NumberFormatException e) {
            showError("Không thể lấy ID đơn hàng từ bảng. Vui lòng kiểm tra dữ liệu.");
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy Order ID từ bảng: " + orderIdObj, e);
            return;
        }

        String customerName = orderTableModel.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa đơn hàng của khách '" + customerName + "' (ID: " + orderIdToDelete + ") không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (orderDAO.deleteOrder(orderIdToDelete)) {
                    JOptionPane.showMessageDialog(this, "Xóa đơn hàng thành công!");
                    refreshData();
                    clearInputFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa đơn hàng thất bại. Không tìm thấy đơn hàng có ID này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Lỗi khi xóa đơn hàng", ex);
                showError("Lỗi khi xóa đơn hàng: " + ex.getMessage());
            }
        }
    }

    private void refreshData() {
        clearInputFields();
        loadOrderData();
    }

    private void backToMenu() {
        dispose();
        MenuFrame menuFrame = new MenuFrame();
        menuFrame.setVisible(true);
    }

    private void clearInputFields() {
        txtOrderId.setText("");
        txtCustomerName.setText("");
        txtPhoneNumber.setText("");
        txtAddress.setText("");
        txtOrderDate.setText("");
        txtTotalAmount.setText("");
        txtStatus.setText("");
        txtFlowerName.setText("");
        txtQuantity.setText("");
        txtOrderId.setEditable(false);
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
            new OrderFrame().setVisible(true);
        });
    }
}