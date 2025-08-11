// File: JFrame/EmployeeManagementFrame.java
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

public class EmployeeManagementFrame extends JFrame {

    private static final Logger LOGGER = Logger.getLogger(EmployeeManagementFrame.class.getName());

    private final DAO employeeDAO;
    private DefaultTableModel employeeTableModel;
    private JTable employeeTable;

    private JTextField txtEmployeeId, txtUsername, txtPassword, txtFullName, txtPosition, txtPhoneNumber, txtAddress;
    private JComboBox<String> cmbRole;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnBackToMenu;

    private static final Color PRIMARY_COLOR = new Color(139, 195, 74);
    private static final Color ACCENT_COLOR = new Color(255, 193, 7);
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private static final Color TEXT_COLOR = new Color(50, 50, 50);
    private static final Color TABLE_HEADER_COLOR = new Color(102, 187, 106);
    private static final Color BUTTON_BACKGROUND_COLOR = new Color(76, 175, 80);

    public EmployeeManagementFrame() {
        super("Quản Lý Nhân Viên (Flower Shop)");
        employeeDAO = DAO.getInstance();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(BACKGROUND_COLOR);

        initializeUI();
        loadEmployeeData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        JLabel titleLabel = new JLabel("QUẢN LÝ NHÂN VIÊN", SwingConstants.CENTER);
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
                                                                 "Danh Sách Nhân Viên",
                                                                 0, 0,
                                                                 new Font("Segoe UI", Font.BOLD, 16),
                                                                 TEXT_COLOR));

        String[] columnNames = {"ID", "Tên Đăng Nhập", "Mật Khẩu", "Họ Tên", "Vị Trí", "Quyền", "SĐT", "Địa chỉ"};
        employeeTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return Integer.class;
                }
                return Object.class;
            }
        };
        employeeTable = new JTable(employeeTableModel);
        employeeTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        employeeTable.setRowHeight(30);
        employeeTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        employeeTable.getTableHeader().setBackground(TABLE_HEADER_COLOR);
        employeeTable.getTableHeader().setForeground(Color.WHITE);
        employeeTable.setSelectionBackground(ACCENT_COLOR.brighter());
        employeeTable.setSelectionForeground(TEXT_COLOR);
        employeeTable.setGridColor(new Color(220, 220, 220));
        employeeTable.setFillsViewportHeight(true);

        employeeTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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

        JScrollPane scrollPane = new JScrollPane(employeeTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        mainContentPanel.add(tablePanel);

        employeeTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = employeeTable.getSelectedRow();
                if (selectedRow >= 0) {
                    txtEmployeeId.setText(employeeTableModel.getValueAt(selectedRow, 0).toString());
                    txtUsername.setText(employeeTableModel.getValueAt(selectedRow, 1).toString());
                    txtPassword.setText(employeeTableModel.getValueAt(selectedRow, 2).toString());
                    txtFullName.setText(employeeTableModel.getValueAt(selectedRow, 3).toString());
                    txtPosition.setText(employeeTableModel.getValueAt(selectedRow, 4).toString());
                    cmbRole.setSelectedItem(employeeTableModel.getValueAt(selectedRow, 5).toString());
                    txtPhoneNumber.setText(employeeTableModel.getValueAt(selectedRow, 6).toString());
                    txtAddress.setText(employeeTableModel.getValueAt(selectedRow, 7).toString());
                    txtEmployeeId.setEditable(false);
                }
            }
        });

        JPanel detailAndActionPanel = new JPanel(new BorderLayout(10, 10));
        detailAndActionPanel.setBackground(Color.WHITE);
        detailAndActionPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                          "Thông Tin Nhân Viên",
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
        inputPanel.add(createLabel("ID Nhân Viên:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8;
        txtEmployeeId = createTextField(textFieldFont);
        txtEmployeeId.setEditable(false);
        inputPanel.add(txtEmployeeId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(createLabel("Tên Đăng Nhập:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtUsername = createTextField(textFieldFont);
        inputPanel.add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(createLabel("Mật Khẩu:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        txtPassword = createTextField(textFieldFont);
        inputPanel.add(txtPassword, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(createLabel("Họ Tên:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        txtFullName = createTextField(textFieldFont);
        inputPanel.add(txtFullName, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(createLabel("Vị Trí:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        txtPosition = createTextField(textFieldFont);
        inputPanel.add(txtPosition, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(createLabel("Quyền:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        String[] roles = {"Admin", "User", "Tester"};
        cmbRole = new JComboBox<>(roles);
        cmbRole.setFont(textFieldFont);
        cmbRole.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        inputPanel.add(cmbRole, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        inputPanel.add(createLabel("Số Điện Thoại:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        txtPhoneNumber = createTextField(textFieldFont);
        inputPanel.add(txtPhoneNumber, gbc);

        gbc.gridx = 0; gbc.gridy = 7;
        inputPanel.add(createLabel("Địa chỉ:", labelFont), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        txtAddress = createTextField(textFieldFont);
        inputPanel.add(txtAddress, gbc);

        detailAndActionPanel.add(inputPanel, BorderLayout.CENTER);
        mainContentPanel.add(detailAndActionPanel);
        add(mainContentPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(PRIMARY_COLOR.darker());

        btnAdd = createButton("Thêm Nhân Viên", ImageUtils.loadImageIcon("/images/add_icon.png", 20, 20));
        btnUpdate = createButton("Cập Nhật Nhân Viên", ImageUtils.loadImageIcon("/images/edit_icon.png", 20, 20));
        btnDelete = createButton("Xóa Nhân Viên", ImageUtils.loadImageIcon("/images/delete_icon.png", 20, 20));
        btnRefresh = createButton("Làm Mới Dữ Liệu", ImageUtils.loadImageIcon("/images/refresh_icon.png", 20, 20));
        btnBackToMenu = createButton("Quay Lại Menu Chính", ImageUtils.loadImageIcon("/images/back_icon.png", 20, 20));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnBackToMenu);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnRefresh.addActionListener(e -> refreshData());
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

    private void loadEmployeeData() {
        employeeTableModel.setRowCount(0);
        try {
            List<DAO.Employee> employees = employeeDAO.getAllEmployees();
            for (DAO.Employee emp : employees) {
                employeeTableModel.addRow(new Object[]{
                    emp.getEmployeeId(),
                    emp.getUsername(),
                    emp.getPassword(),
                    emp.getFullName(),
                    emp.getPosition(),
                    emp.getRole(),
                    emp.getPhoneNumber(),
                    emp.getAddress()
                });
            }
            LOGGER.info("Đã tải dữ liệu nhân viên thành công.");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu nhân viên", e);
            showError("Lỗi khi tải dữ liệu nhân viên: " + e.getMessage());
        }
    }

    private void addEmployee() {
        try {
            String username = txtUsername.getText().trim();
            String password = txtPassword.getText().trim();
            String fullName = txtFullName.getText().trim();
            String position = txtPosition.getText().trim();
            String role = (String) cmbRole.getSelectedItem();
            String phoneNumber = txtPhoneNumber.getText().trim();
            String address = txtAddress.getText().trim();

            if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || position.isEmpty() || role.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ các trường bắt buộc (Tên Đăng Nhập, Mật Khẩu, Họ Tên, Vị Trí, Quyền).", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (employeeDAO.addEmployee(username, password, fullName, position, role, phoneNumber, address)) {
                JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
                refreshData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm nhân viên thất bại. Có thể tên đăng nhập đã tồn tại hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm nhân viên", ex);
            showError("Lỗi khi thêm nhân viên: " + ex.getMessage());
        }
    }

    private void updateEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một nhân viên để cập nhật.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int employeeId = (int) employeeTableModel.getValueAt(selectedRow, 0);
            String username = txtUsername.getText().trim();
            String password = txtPassword.getText().trim();
            String fullName = txtFullName.getText().trim();
            String position = txtPosition.getText().trim();
            String role = (String) cmbRole.getSelectedItem();
            String phoneNumber = txtPhoneNumber.getText().trim();
            String address = txtAddress.getText().trim();

            if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || position.isEmpty() || role.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ các trường bắt buộc (Tên Đăng Nhập, Mật Khẩu, Họ Tên, Vị Trí, Quyền).", "Lỗi nhập liệu", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (employeeDAO.updateEmployee(employeeId, username, password, fullName, position, role, phoneNumber, address)) {
                JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thành công!");
                refreshData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật nhân viên thất bại. Không tìm thấy nhân viên có ID này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showError("ID nhân viên không hợp lệ.");
            LOGGER.log(Level.WARNING, "Lỗi định dạng ID nhân viên khi cập nhật", ex);
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật nhân viên", ex);
            showError("Lỗi khi cập nhật nhân viên: " + ex.getMessage());
        }
    }

    private void deleteEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một nhân viên để xóa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int employeeIdToDelete = (int) employeeTableModel.getValueAt(selectedRow, 0);
        String fullName = employeeTableModel.getValueAt(selectedRow, 3).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa nhân viên '" + fullName + "' (ID: " + employeeIdToDelete + ") không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (employeeDAO.deleteEmployee(employeeIdToDelete)) {
                    JOptionPane.showMessageDialog(this, "Xóa nhân viên thành công!");
                    refreshData();
                    clearInputFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa nhân viên thất bại. Không tìm thấy nhân viên có ID này hoặc lỗi CSDL.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "Lỗi khi xóa nhân viên", ex);
                showError("Lỗi khi xóa nhân viên: " + ex.getMessage());
            }
        }
    }

    private void refreshData() {
        clearInputFields();
        loadEmployeeData();
    }

    private void backToMenu() {
        dispose();
        MenuFrame menuFrame = new MenuFrame();
        menuFrame.setVisible(true);
    }

    private void clearInputFields() {
        txtEmployeeId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullName.setText("");
        txtPosition.setText("");
        cmbRole.setSelectedIndex(0);
        txtPhoneNumber.setText("");
        txtAddress.setText("");
        txtEmployeeId.setEditable(false);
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
            new EmployeeManagementFrame().setVisible(true);
        });
    }
}