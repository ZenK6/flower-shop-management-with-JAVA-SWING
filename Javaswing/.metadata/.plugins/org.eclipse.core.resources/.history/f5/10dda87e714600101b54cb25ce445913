// File: JFrame/FinancePanel.java
package JFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.sql.SQLException;
import java.text.DecimalFormat; // Import DecimalFormat
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FinancePanel extends JPanel {

    private static final Logger LOGGER = Logger.getLogger(FinancePanel.class.getName());
    private DAO dao;

    // UI Components for Income
    private JTable incomeTable;
    private DefaultTableModel incomeModel;
    private JTextField txtIncomeDesc, txtIncomeAmount, txtIncomeDate;
    private JComboBox<String> comboIncomeSource;
    private JButton btnAddIncome, btnUpdateIncome, btnDeleteIncome, btnClearIncome;

    // UI Components for Expense
    private JTable expenseTable;
    private DefaultTableModel expenseModel;
    private JTextField txtExpenseDesc, txtExpenseAmount, txtExpenseDate;
    private JComboBox<String> comboExpenseCategory;
    private JButton btnAddExpense, btnUpdateExpense, btnDeleteExpense, btnClearExpense;

    // Summary Labels
    private JLabel lblTotalIncomes, lblTotalExpenses, lblNetProfit;

    // Colors (consistent with Info and Order frames)
    private static final Color PRIMARY_COLOR = new Color(255, 105, 180); // HotPink
    private static final Color ACCENT_COLOR = new Color(255, 220, 230);  // Light Pink
    private static final Color BACKGROUND_COLOR = new Color(255, 240, 245); // MistyRose
    private static final Color TEXT_COLOR = new Color(80, 0, 40); // Darker text for contrast
    private static final Color TABLE_HEADER_COLOR = new Color(200, 50, 120); // Darker Pink
    private static final Color BUTTON_COLOR = new Color(255, 50, 150); // Medium Pink
    private static final Color ACTION_BUTTON_TEXT_COLOR = new Color(50, 50, 50); // Dark Gray for action buttons

    // For currency formatting (for summary)
    private static final NumberFormat CURRENCY_FORMAT = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    // For plain number formatting (for tables and text fields)
    private static final DecimalFormat PLAIN_NUMBER_FORMAT = new DecimalFormat("#,##0.00"); // Định dạng số có dấu phẩy và 2 chữ số thập phân

    public FinancePanel() {
        dao = DAO.getInstance();
        initializeUI();
        loadIncomeData();
        loadExpenseData();
        updateSummary();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setOpaque(false);
        setBackground(BACKGROUND_COLOR); // Set background for the panel
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // --- Header Panel ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel titleLabel = new JLabel("QUẢN LÝ THU CHI", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // Nút Menu (quay lại MenuFrame)
        JButton btnMenu = createStyledButton("Menu", () -> {
            Window window = SwingUtilities.getWindowAncestor(this);
            if (window instanceof JFrame) {
                ((JFrame) window).dispose();
            }
            new MenuFrame().setVisible(true);
        }, Color.WHITE); // Menu button text color
        headerPanel.add(btnMenu, BorderLayout.WEST);

        add(headerPanel, BorderLayout.NORTH);

        // --- Main Content Area (Horizontal Split) ---
        JSplitPane mainSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        mainSplitPane.setResizeWeight(0.4); // 40% cho phần nhập liệu, 60% cho phần hiển thị
        mainSplitPane.setOpaque(false);
        mainSplitPane.setBorder(null); // Remove default border

        // Left Panel: Forms
        JPanel leftFormsPanel = new JPanel();
        leftFormsPanel.setLayout(new BoxLayout(leftFormsPanel, BoxLayout.Y_AXIS)); // Stack forms vertically
        leftFormsPanel.setOpaque(false);
        leftFormsPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Add some padding

        leftFormsPanel.add(createIncomeFormPanel());
        leftFormsPanel.add(Box.createVerticalStrut(20)); // Khoảng trống giữa hai form
        leftFormsPanel.add(createExpenseFormPanel());

        // Right Panel: Tables
        JPanel rightTablesPanel = new JPanel();
        rightTablesPanel.setLayout(new BoxLayout(rightTablesPanel, BoxLayout.Y_AXIS)); // Stack tables vertically
        rightTablesPanel.setOpaque(false);
        rightTablesPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Add some padding

        rightTablesPanel.add(createIncomeTablePanel());
        rightTablesPanel.add(Box.createVerticalStrut(20)); // Khoảng trống giữa hai bảng
        rightTablesPanel.add(createExpenseTablePanel());


        mainSplitPane.setLeftComponent(leftFormsPanel);
        mainSplitPane.setRightComponent(rightTablesPanel);

        add(mainSplitPane, BorderLayout.CENTER);

        // --- Summary Panel ---
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        summaryPanel.setOpaque(false);
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        lblTotalIncomes = createSummaryLabel("Tổng Thu:");
        lblTotalExpenses = createSummaryLabel("Tổng Chi:");
        lblNetProfit = createSummaryLabel("Lợi Nhuận:");

        summaryPanel.add(lblTotalIncomes);
        summaryPanel.add(lblTotalExpenses);
        summaryPanel.add(lblNetProfit);

        add(summaryPanel, BorderLayout.SOUTH);
    }

    private JLabel createSummaryLabel(String prefix) {
        JLabel label = new JLabel(prefix + " 0 VNĐ", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(TEXT_COLOR);
        label.setBackground(ACCENT_COLOR.brighter());
        label.setOpaque(true);
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR.darker(), 1),
            BorderFactory.createEmptyBorder(10, 5, 10, 5)
        ));
        return label;
    }

    // --- New Method: Create Income Form Panel ---
    private JPanel createIncomeFormPanel() {
        JPanel incomeFormContainer = new JPanel(new BorderLayout(10, 10));
        incomeFormContainer.setOpaque(false);
        incomeFormContainer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                               "FORM NHẬP THU",
                                                               0, 0,
                                                               new Font("Segoe UI", Font.BOLD, 16),
                                                               TEXT_COLOR));

        // Income Form
        JPanel incomeFormPanel = new JPanel(new GridBagLayout());
        incomeFormPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        incomeFormPanel.add(createLabel("Mô tả:"), gbc(0, row));
        txtIncomeDesc = createTextField(20);
        incomeFormPanel.add(txtIncomeDesc, gbc(1, row++));

        incomeFormPanel.add(createLabel("Số tiền:"), gbc(0, row));
        txtIncomeAmount = createTextField(20);
        incomeFormPanel.add(txtIncomeAmount, gbc(1, row++));

        incomeFormPanel.add(createLabel("Ngày (yyyy-MM-dd):"), gbc(0, row));
        txtIncomeDate = createTextField(20);
        txtIncomeDate.setText(LocalDate.now().toString()); // Default to today
        incomeFormPanel.add(txtIncomeDate, gbc(1, row++));

        incomeFormPanel.add(createLabel("Nguồn:"), gbc(0, row));
        comboIncomeSource = new JComboBox<>(new String[]{"Sale", "Other", "Refund"});
        styleComboBox(comboIncomeSource);
        incomeFormPanel.add(comboIncomeSource, gbc(1, row++));

        // Income Buttons
        JPanel incomeButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        incomeButtonPanel.setOpaque(false);
        btnAddIncome = createStyledButton("Thêm", this::addIncome, ACTION_BUTTON_TEXT_COLOR);
        btnUpdateIncome = createStyledButton("Cập Nhật", this::updateIncome, ACTION_BUTTON_TEXT_COLOR);
        btnDeleteIncome = createStyledButton("Xóa", this::deleteIncome, ACTION_BUTTON_TEXT_COLOR);
        btnClearIncome = createStyledButton("Làm Mới", this::clearIncomeFields, ACTION_BUTTON_TEXT_COLOR);
        incomeButtonPanel.add(btnAddIncome);
        incomeButtonPanel.add(btnUpdateIncome);
        incomeButtonPanel.add(btnDeleteIncome);
        incomeButtonPanel.add(btnClearIncome);

        incomeFormContainer.add(incomeFormPanel, BorderLayout.CENTER);
        incomeFormContainer.add(incomeButtonPanel, BorderLayout.SOUTH);

        return incomeFormContainer;
    }

    // --- New Method: Create Income Table Panel ---
    private JPanel createIncomeTablePanel() {
        JPanel incomeTableContainer = new JPanel(new BorderLayout(10,10));
        incomeTableContainer.setOpaque(false);
        incomeTableContainer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                               "BẢNG DỮ LIỆU THU",
                                                               0, 0,
                                                               new Font("Segoe UI", Font.BOLD, 16),
                                                               TEXT_COLOR));

        incomeModel = new DefaultTableModel(new Object[]{"ID", "MÔ TẢ", "SỐ TIỀN", "NGÀY", "NGUỒN"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        incomeTable = new JTable(incomeModel);
        setupTable(incomeTable);
        incomeTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = incomeTable.getSelectedRow();
                if (selectedRow >= 0) {
                    txtIncomeDesc.setText(incomeModel.getValueAt(selectedRow, 1).toString());
                    // ĐỊNH DẠNG LẠI SỐ TIỀN KHI LẤY TỪ BẢNG VÀ ĐẶT VÀO TEXTFIELD
                    txtIncomeAmount.setText(PLAIN_NUMBER_FORMAT.format(incomeModel.getValueAt(selectedRow, 2)));
                    txtIncomeDate.setText(incomeModel.getValueAt(selectedRow, 3).toString());
                    comboIncomeSource.setSelectedItem(incomeModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
        incomeTableContainer.add(new JScrollPane(incomeTable), BorderLayout.CENTER);
        return incomeTableContainer;
    }

    // --- New Method: Create Expense Form Panel ---
    private JPanel createExpenseFormPanel() {
        JPanel expenseFormContainer = new JPanel(new BorderLayout(10, 10));
        expenseFormContainer.setOpaque(false);
        expenseFormContainer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                "FORM NHẬP CHI",
                                                                0, 0,
                                                                new Font("Segoe UI", Font.BOLD, 16),
                                                                TEXT_COLOR));

        // Expense Form
        JPanel expenseFormPanel = new JPanel(new GridBagLayout());
        expenseFormPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        expenseFormPanel.add(createLabel("Mô tả:"), gbc(0, row));
        txtExpenseDesc = createTextField(20);
        expenseFormPanel.add(txtExpenseDesc, gbc(1, row++));

        expenseFormPanel.add(createLabel("Số tiền:"), gbc(0, row));
        txtExpenseAmount = createTextField(20);
        expenseFormPanel.add(txtExpenseAmount, gbc(1, row++));

        expenseFormPanel.add(createLabel("Ngày (yyyy-MM-dd):"), gbc(0, row));
        txtExpenseDate = createTextField(20);
        txtExpenseDate.setText(LocalDate.now().toString()); // Default to today
        expenseFormPanel.add(txtExpenseDate, gbc(1, row++));

        expenseFormPanel.add(createLabel("Danh mục:"), gbc(0, row));
        comboExpenseCategory = new JComboBox<>(new String[]{"Nhap_hang", "Luong_nhan_vien", "Van_hanh", "Marketing", "Other"});
        styleComboBox(comboExpenseCategory);
        expenseFormPanel.add(comboExpenseCategory, gbc(1, row++));

        // Expense Buttons
        JPanel expenseButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        expenseButtonPanel.setOpaque(false);
        btnAddExpense = createStyledButton("Thêm", this::addExpense, ACTION_BUTTON_TEXT_COLOR);
        btnUpdateExpense = createStyledButton("Cập Nhật", this::updateExpense, ACTION_BUTTON_TEXT_COLOR);
        btnDeleteExpense = createStyledButton("Xóa", this::deleteExpense, ACTION_BUTTON_TEXT_COLOR);
        btnClearExpense = createStyledButton("Làm Mới", this::clearExpenseFields, ACTION_BUTTON_TEXT_COLOR);
        expenseButtonPanel.add(btnAddExpense);
        expenseButtonPanel.add(btnUpdateExpense);
        expenseButtonPanel.add(btnDeleteExpense);
        expenseButtonPanel.add(btnClearExpense);

        expenseFormContainer.add(expenseFormPanel, BorderLayout.CENTER);
        expenseFormContainer.add(expenseButtonPanel, BorderLayout.SOUTH);

        return expenseFormContainer;
    }

    // --- New Method: Create Expense Table Panel ---
    private JPanel createExpenseTablePanel() {
        JPanel expenseTableContainer = new JPanel(new BorderLayout(10,10));
        expenseTableContainer.setOpaque(false);
        expenseTableContainer.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                                                                "BẢNG DỮ LIỆU CHI",
                                                                0, 0,
                                                                new Font("Segoe UI", Font.BOLD, 16),
                                                                TEXT_COLOR));

        expenseModel = new DefaultTableModel(new Object[]{"ID", "MÔ TẢ", "SỐ TIỀN", "NGÀY", "DANH MỤC"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        expenseTable = new JTable(expenseModel);
        setupTable(expenseTable);
        expenseTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = expenseTable.getSelectedRow();
                if (selectedRow >= 0) {
                    txtExpenseDesc.setText(expenseModel.getValueAt(selectedRow, 1).toString());
                    // ĐỊNH DẠNG LẠI SỐ TIỀN KHI LẤY TỪ BẢNG VÀ ĐẶT VÀO TEXTFIELD
                    txtExpenseAmount.setText(PLAIN_NUMBER_FORMAT.format(expenseModel.getValueAt(selectedRow, 2)));
                    txtExpenseDate.setText(expenseModel.getValueAt(selectedRow, 3).toString());
                    comboExpenseCategory.setSelectedItem(expenseModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });
        expenseTableContainer.add(new JScrollPane(expenseTable), BorderLayout.CENTER);
        return expenseTableContainer;
    }


    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JTextField createTextField(int columns) {
        JTextField textField = new JTextField(columns);
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR.brighter(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        textField.setBackground(Color.WHITE);
        textField.setForeground(TEXT_COLOR);
        return textField;
    }

    private <T> void styleComboBox(JComboBox<T> comboBox) {
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setBackground(Color.WHITE);
        comboBox.setForeground(TEXT_COLOR);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR.brighter(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }

    private GridBagConstraints gbc(int gridx, int gridy) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(5, 5, 5, 5);
        return gbc;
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

    private void setupTable(JTable table) {
        table.setRowHeight(30);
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
                // Định dạng cột 'SỐ TIỀN' (cột thứ 2, index 2)
                if (column == 2 && value instanceof Double) {
                    setText(PLAIN_NUMBER_FORMAT.format(value));
                    setHorizontalAlignment(SwingConstants.RIGHT); // Căn phải cho số tiền
                } else if (column == 2 && value instanceof String) {
                    // Nếu giá trị đã là chuỗi (do đã được định dạng từ loadData), thử parse và định dạng lại
                    try {
                        setText(PLAIN_NUMBER_FORMAT.format(Double.parseDouble(value.toString().replace(",", "")))); // Loại bỏ dấu phẩy để parse
                        setHorizontalAlignment(SwingConstants.RIGHT);
                    } catch (NumberFormatException ex) {
                        // Giữ nguyên nếu không phải số
                        setText(value.toString());
                        setHorizontalAlignment(SwingConstants.LEFT);
                    }
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT); // Căn trái cho các cột khác
                }
                return this;
            }
        });
    }

    // --- Income Methods ---
    private void loadIncomeData() {
        incomeModel.setRowCount(0);
        try {
            List<DAO.Income> incomes = dao.getAllIncomes();
            for (DAO.Income income : incomes) {
                incomeModel.addRow(new Object[]{
                    income.getIncomeId(),
                    income.getDescription(),
                    PLAIN_NUMBER_FORMAT.format(income.getAmount()), // ĐỊNH DẠNG SỐ TIỀN KHI THÊM VÀO BẢNG
                    income.getIncomeDate(),
                    income.getSource()
                });
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu thu: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu thu từ CSDL: " + e.getMessage(), "Lỗi Database", JOptionPane.ERROR_MESSAGE);
        }
        updateSummary();
    }

    private void addIncome() {
        String description = txtIncomeDesc.getText().trim();
        // Cần loại bỏ dấu phẩy nếu người dùng nhập có dấu phẩy
        String amountStr = txtIncomeAmount.getText().trim().replace(",", "");
        String dateStr = txtIncomeDate.getText().trim();
        String source = (String) comboIncomeSource.getSelectedItem();

        if (description.isEmpty() || amountStr.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin thu nhập.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date incomeDate = Date.valueOf(dateStr);

            if (dao.addIncome(description, amount, incomeDate, source)) {
                JOptionPane.showMessageDialog(this, "Thêm khoản thu thành công!");
                clearIncomeFields();
                loadIncomeData();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm khoản thu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tiền không hợp lệ. Vui lòng nhập số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Ngày không hợp lệ. Vui lòng nhập theo định dạng Букмекерлар-MM-dd.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi SQL khi thêm khoản thu: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi database khi thêm khoản thu: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateIncome() {
        int selectedRow = incomeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một khoản thu để cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int incomeId = (int) incomeModel.getValueAt(selectedRow, 0);
        // Cần loại bỏ dấu phẩy nếu người dùng nhập có dấu phẩy
        String description = txtIncomeDesc.getText().trim();
        String amountStr = txtIncomeAmount.getText().trim().replace(",", "");
        String dateStr = txtIncomeDate.getText().trim();
        String source = (String) comboIncomeSource.getSelectedItem();

        if (description.isEmpty() || amountStr.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin thu nhập.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date incomeDate = Date.valueOf(dateStr);

            if (dao.updateIncome(incomeId, description, amount, incomeDate, source)) {
                JOptionPane.showMessageDialog(this, "Cập nhật khoản thu thành công!");
                clearIncomeFields();
                loadIncomeData();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật khoản thu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tiền không hợp lệ. Vui lòng nhập số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Ngày không hợp lệ. Vui lòng nhập theo định dạng Букмекерлар-MM-dd.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi SQL khi cập nhật khoản thu: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi database khi cập nhật khoản thu: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteIncome() {
        int selectedRow = incomeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một khoản thu để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int incomeId = (int) incomeModel.getValueAt(selectedRow, 0);
        String description = (String) incomeModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa khoản thu '" + description + "' (ID: " + incomeId + ") không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (dao.deleteIncome(incomeId)) {
                    JOptionPane.showMessageDialog(this, "Xóa khoản thu thành công!");
                    clearIncomeFields();
                    loadIncomeData();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa khoản thu thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Lỗi SQL khi xóa khoản thu: " + e.getMessage(), e);
                JOptionPane.showMessageDialog(this, "Lỗi database khi xóa khoản thu: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearIncomeFields() {
        txtIncomeDesc.setText("");
        txtIncomeAmount.setText("");
        txtIncomeDate.setText(LocalDate.now().toString());
        comboIncomeSource.setSelectedIndex(0);
        incomeTable.clearSelection();
    }

    // --- Expense Methods ---
    private void loadExpenseData() {
        expenseModel.setRowCount(0);
        try {
            List<DAO.Expense> expenses = dao.getAllExpenses();
            for (DAO.Expense expense : expenses) {
                expenseModel.addRow(new Object[]{
                    expense.getExpenseId(),
                    expense.getDescription(),
                    PLAIN_NUMBER_FORMAT.format(expense.getAmount()), // ĐỊNH DẠNG SỐ TIỀN KHI THÊM VÀO BẢNG
                    expense.getExpenseDate(),
                    expense.getCategory()
                });
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tải dữ liệu chi: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu chi từ CSDL: " + e.getMessage(), "Lỗi Database", JOptionPane.ERROR_MESSAGE);
        }
        updateSummary();
    }

    private void addExpense() {
        String description = txtExpenseDesc.getText().trim();
        // Cần loại bỏ dấu phẩy nếu người dùng nhập có dấu phẩy
        String amountStr = txtExpenseAmount.getText().trim().replace(",", "");
        String dateStr = txtExpenseDate.getText().trim();
        String category = (String) comboExpenseCategory.getSelectedItem();

        if (description.isEmpty() || amountStr.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin chi tiêu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date expenseDate = Date.valueOf(dateStr);

            if (dao.addExpense(description, amount, expenseDate, category)) {
                JOptionPane.showMessageDialog(this, "Thêm khoản chi thành công!");
                clearExpenseFields();
                loadExpenseData();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm khoản chi thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tiền không hợp lệ. Vui lòng nhập số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Ngày không hợp lệ. Vui lòng nhập theo định dạng Букмекерлар-MM-dd.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi SQL khi thêm khoản chi: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi database khi thêm khoản chi: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateExpense() {
        int selectedRow = expenseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một khoản chi để cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int expenseId = (int) expenseModel.getValueAt(selectedRow, 0);
        String description = txtExpenseDesc.getText().trim();
        // Cần loại bỏ dấu phẩy nếu người dùng nhập có dấu phẩy
        String amountStr = txtExpenseAmount.getText().trim().replace(",", "");
        String dateStr = txtExpenseDate.getText().trim();
        String category = (String) comboExpenseCategory.getSelectedItem();

        if (description.isEmpty() || amountStr.isEmpty() || dateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin chi tiêu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date expenseDate = Date.valueOf(dateStr);

            if (dao.updateExpense(expenseId, description, amount, expenseDate, category)) {
                JOptionPane.showMessageDialog(this, "Cập nhật khoản chi thành công!");
                clearExpenseFields();
                loadExpenseData();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật khoản chi thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tiền không hợp lệ. Vui lòng nhập số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Ngày không hợp lệ. Vui lòng nhập theo định dạng Букмекерлар-MM-dd.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi SQL khi cập nhật khoản chi: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Lỗi database khi cập nhật khoản chi: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteExpense() {
        int selectedRow = expenseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một khoản chi để xóa.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int expenseId = (int) expenseModel.getValueAt(selectedRow, 0);
        String description = (String) expenseModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa khoản chi '" + description + "' (ID: " + expenseId + ") không?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (dao.deleteExpense(expenseId)) {
                    JOptionPane.showMessageDialog(this, "Xóa khoản chi thành công!");
                    clearExpenseFields();
                    loadExpenseData();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa khoản chi thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Lỗi SQL khi xóa khoản chi: " + e.getMessage(), e);
                JOptionPane.showMessageDialog(this, "Lỗi database khi xóa khoản chi: " + e.getMessage(), "Lỗi Hệ thống", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearExpenseFields() {
        txtExpenseDesc.setText("");
        txtExpenseAmount.setText("");
        txtExpenseDate.setText(LocalDate.now().toString());
        comboExpenseCategory.setSelectedIndex(0);
        expenseTable.clearSelection();
    }

    private void updateSummary() {
        try {
            double totalIncomes = dao.getTotalIncomes();
            double totalExpenses = dao.getTotalExpenses();
            double netProfit = dao.getNetProfit();

            lblTotalIncomes.setText("Tổng Thu: " + CURRENCY_FORMAT.format(totalIncomes));
            lblTotalExpenses.setText("Tổng Chi: " + CURRENCY_FORMAT.format(totalExpenses));
            lblNetProfit.setText("Lợi Nhuận: " + CURRENCY_FORMAT.format(netProfit));

            if (netProfit < 0) {
                lblNetProfit.setForeground(Color.RED);
            } else {
                lblNetProfit.setForeground(TEXT_COLOR);
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật tổng kết tài chính: " + e.getMessage(), e);
            // Có thể không hiển thị JOptionPane ở đây để tránh làm phiền người dùng quá nhiều
        }
    }
}