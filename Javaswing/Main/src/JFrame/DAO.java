package JFrame;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane; // Có thể bỏ nếu không dùng trực tiếp trong DAO

public class DAO {
    private static DAO instance;

    private static final String DB_URL = "jdbc:sqlserver://localhost:1433;" +
                                         "databaseName=Hoa;" +
                                         "encrypt=true;" +
                                         "trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASS = "1102";

    private static final Logger LOGGER = Logger.getLogger(DAO.class.getName());

    // --- Các lớp dữ liệu (Data Classes) ---

    public static class Flower {
        private String txtTenHoa;
        private int txtGia;
        private int SoLuong;
        private Date ngayNhap;
        private String mauSac;
        private String loaiSanPham;
        private String tenFileAnh;

        public Flower(String txtTenHoa, int txtGia, int SoLuong, Date ngayNhap,
                      String mauSac, String loaiSanPham, String tenFileAnh) {
            this.txtTenHoa = txtTenHoa;
            this.txtGia = txtGia;
            this.SoLuong = SoLuong;
            this.ngayNhap = ngayNhap;
            this.mauSac = mauSac;
            this.loaiSanPham = loaiSanPham;
            this.tenFileAnh = tenFileAnh;
        }

        public String getTxtTenHoa() { return txtTenHoa; }
        public int getTxtGia() { return txtGia; }
        public int getSoLuong() { return SoLuong; }
        public Date getNgayNhap() { return ngayNhap; }
        public String getMauSac() { return mauSac; }
        public String getLoaiSanPham() { return loaiSanPham; }
        public String getTenFileAnh() { return tenFileAnh; }
    }

    public static class Order {
        private int orderId;
        private String customerName;
        private String phoneNumber;
        private String address;
        private Date orderDate;
        private double totalAmount;
        private String status;
        private String flowerName;
        private int quantity;

        public Order(int orderId, String customerName, String phoneNumber, String address, Date orderDate, double totalAmount, String status, String flowerName, int quantity) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.phoneNumber = phoneNumber;
            this.address = address;
            this.orderDate = orderDate;
            this.totalAmount = totalAmount;
            this.status = status;
            this.flowerName = flowerName;
            this.quantity = quantity;
        }

        public int getOrderId() { return orderId; }
        public String getCustomerName() { return customerName; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getAddress() { return address; }
        public Date getOrderDate() { return orderDate; }
        public double getTotalAmount() { return totalAmount; }
        public String getStatus() { return status; }
        public String getFlowerName() { return flowerName; }
        public int getQuantity() { return quantity; }
    }

    public static class Employee {
        private int employeeId;
        private String username;
        private String password;
        private String fullName;
        private String position;
        private String role;
        private String phoneNumber;
        private String address;

        public Employee(int employeeId, String username, String password, String fullName,
                        String position, String role, String phoneNumber, String address) {
            this.employeeId = employeeId;
            this.username = username;
            this.password = password;
            this.fullName = fullName;
            this.position = position;
            this.role = role;
            this.phoneNumber = phoneNumber;
            this.address = address;
        }

        public int getEmployeeId() { return employeeId; }
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getFullName() { return fullName; }
        public String getPosition() { return position; }
        public String getRole() { return role; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getAddress() { return address; }

        public void setUsername(String username) { this.username = username; }
        public void setPassword(String password) { this.password = password; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public void setPosition(String position) { this.position = position; }
        public void setRole(String role) { this.role = role; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
        public void setAddress(String address) { this.address = address; }
    }

    public static class Promotion {
        private int promotionId;
        private String promotionCode;
        private String promotionName;
        private String description;
        private double discountPercentage;
        private double discountAmount;
        private Date startDate;
        private Date endDate;
        private String status;

        public Promotion(int promotionId, String promotionCode, String promotionName, String description,
                         double discountPercentage, double discountAmount, Date startDate, Date endDate, String status) {
            this.promotionId = promotionId;
            this.promotionCode = promotionCode;
            this.promotionName = promotionName;
            this.description = description;
            this.discountPercentage = discountPercentage;
            this.discountAmount = discountAmount;
            this.startDate = startDate;
            this.endDate = endDate;
            this.status = status;
        }

        public int getPromotionId() { return promotionId; }
        public void setPromotionId(int promotionId) { this.promotionId = promotionId; }
        public String getPromotionCode() { return promotionCode; }
        public void setPromotionCode(String promotionCode) { this.promotionCode = promotionCode; }
        public String getPromotionName() { return promotionName; }
        public void setPromotionName(String promotionName) { this.promotionName = promotionName; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public double getDiscountPercentage() { return discountPercentage; }
        public void setDiscountPercentage(double discountPercentage) { this.discountPercentage = discountPercentage; }
        public double getDiscountAmount() { return discountAmount; }
        public void setDiscountAmount(double discountAmount) { this.discountAmount = discountAmount; }
        public Date getStartDate() { return startDate; }
        public void setStartDate(Date startDate) { this.startDate = startDate; }
        public Date getEndDate() { return endDate; }
        public void setEndDate(Date endDate) { this.endDate = endDate; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static class Income {
        private int incomeId;
        private String description;
        private double amount;
        private Date incomeDate;
        private String source;

        public Income(int incomeId, String description, double amount, Date incomeDate, String source) {
            this.incomeId = incomeId;
            this.description = description;
            this.amount = amount;
            this.incomeDate = incomeDate;
            this.source = source;
        }

        public int getIncomeId() { return incomeId; }
        public String getDescription() { return description; }
        public double getAmount() { return amount; }
        public Date getIncomeDate() { return incomeDate; }
        public String getSource() { return source; }

        public void setDescription(String description) { this.description = description; }
        public void setAmount(double amount) { this.amount = amount; }
        public void setIncomeDate(Date incomeDate) { this.incomeDate = incomeDate; }
        public void setSource(String source) { this.source = source; }
    }

    public static class Expense {
        private int expenseId;
        private String description;
        private double amount;
        private Date expenseDate;
        private String category;

        public Expense(int expenseId, String description, double amount, Date expenseDate, String category) {
            this.expenseId = expenseId;
            this.description = description;
            this.amount = amount;
            this.expenseDate = expenseDate;
            this.category = category;
        }

        public int getExpenseId() { return expenseId; }
        public String getDescription() { return description; }
        public double getAmount() { return amount; }
        public Date getExpenseDate() { return expenseDate; }
        public String getCategory() { return category; }

        public void setDescription(String description) { this.description = description; }
        public void setAmount(double amount) { this.amount = amount; }
        public void setExpenseDate(Date expenseDate) { this.expenseDate = expenseDate; }
        public void setCategory(String category) { this.category = category; }
    }

    private DAO() {
        // Private constructor để triển khai Singleton Pattern
    }

    public static DAO getInstance() {
        if (instance == null) {
            synchronized (DAO.class) {
                if (instance == null) {
                    instance = new DAO();
                }
            }
        }
        return instance;
    }

    /**
     * Phương thức nội bộ để tạo một đối tượng Connection mới.
     * Mỗi lần gọi sẽ trả về một kết nối độc lập, được đóng tự động bởi try-with-resources.
     * @return Connection đối tượng kết nối database
     */
    private Connection createConnection() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection newConnection = DriverManager.getConnection(DB_URL, USER, PASS);
            LOGGER.info("Kết nối thành công đến database: Hoa");
            return newConnection;
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Không tìm thấy JDBC Driver: " + e.getMessage(), e);
            throw new SQLException("Không tìm thấy JDBC Driver. Vui lòng kiểm tra classpath.", e);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi kết nối database: " + e.getMessage(), e);
            throw new SQLException("Kết nối CSDL thất bại: " + e.getMessage() +
                                   "\nVui lòng kiểm tra lại thông tin kết nối và trạng thái SQL Server.", e);
        }
    }

    // --- Các phương thức CRUD cho Flower ---

    public boolean addFlower(String txtTenHoa, int txtGia, int SoLuong, Date ngayNhap,
                             String mauSac, String loaiSanPham, String tenFileAnh) throws SQLException {
        String sql = "INSERT INTO CSDL (txtTenHoa, txtGia, SoLuong, ngayNhap, mauSac, loaiSanPham, tenFileAnh) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement pst = currentConnection.prepareStatement(sql)) {
            pst.setString(1, txtTenHoa);
            pst.setInt(2, txtGia);
            pst.setInt(3, SoLuong);
            pst.setDate(4, ngayNhap);
            pst.setString(5, mauSac);
            pst.setString(6, loaiSanPham);
            pst.setString(7, tenFileAnh);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm hoa: " + e.getMessage(), e);
            throw e;
        }
    }

    public List<Flower> getAllFlowers() throws SQLException {
        List<Flower> flowers = new ArrayList<>();
        String sql = "SELECT txtTenHoa, txtGia, SoLuong, ngayNhap, mauSac, loaiSanPham, tenFileAnh FROM CSDL";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             Statement st = currentConnection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                flowers.add(new Flower(
                    rs.getString("txtTenHoa"),
                    rs.getInt("txtGia"),
                    rs.getInt("SoLuong"),
                    rs.getDate("ngayNhap"),
                    rs.getString("mauSac"),
                    rs.getString("loaiSanPham"),
                    rs.getString("tenFileAnh")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách hoa: " + e.getMessage(), e);
            throw e;
        }
        return flowers;
    }

    public boolean deleteFlower(String txtTenHoa) throws SQLException {
        String sql = "DELETE FROM CSDL WHERE txtTenHoa = ?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement pst = currentConnection.prepareStatement(sql)) {
            pst.setString(1, txtTenHoa);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa hoa: " + e.getMessage(), e);
            throw e;
        }
    }

    // --- Các phương thức CRUD cho Order ---

    public List<Order> getAllOrders() throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT order_id, customer_name, phone_number, address, order_date, total_amount, status, flower_name, quantity FROM Orders";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                orders.add(new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("address"),
                    rs.getDate("order_date"),
                    rs.getDouble("total_amount"),
                    rs.getString("status"),
                    rs.getString("flower_name"),
                    rs.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách đơn hàng: " + e.getMessage(), e);
            throw e;
        }
        return orders;
    }

    // Phương thức thêm đơn hàng có giao dịch với việc thêm thu nhập
    public boolean addOrder(String customerName, String phoneNumber, String address, Date orderDate, double totalAmount, String status, String flowerName, int quantity) throws SQLException {
        String insertOrderSql = "INSERT INTO Orders (customer_name, phone_number, address, order_date, total_amount, status, flower_name, quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        Connection conn = null; // Khai báo Connection ở đây để có thể đóng trong finally
        try {
            conn = createConnection(); // Mở kết nối mới cho giao dịch
            conn.setAutoCommit(false); // Bắt đầu giao dịch

            try (PreparedStatement stmt = conn.prepareStatement(insertOrderSql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, customerName);
                stmt.setString(2, phoneNumber);
                stmt.setString(3, address);
                stmt.setDate(4, orderDate);
                stmt.setDouble(5, totalAmount);
                stmt.setString(6, status);
                stmt.setString(7, flowerName);
                stmt.setInt(8, quantity);

                int rowsAffected = stmt.executeUpdate();

                if (rowsAffected > 0) {
                    int generatedOrderId = getGeneratedOrderId(stmt);
                    // Sử dụng phương thức nội bộ để thêm thu nhập với cùng một kết nối
                    addIncomeInternal(conn, "Thu từ đơn hàng #" + generatedOrderId, totalAmount, orderDate, "Sale");
                    conn.commit(); // Hoàn tất giao dịch
                    LOGGER.info("Thêm đơn hàng và ghi nhận thu nhập thành công.");
                    return true;
                } else {
                    conn.rollback(); // Hủy bỏ giao dịch nếu không có hàng nào được thêm
                    LOGGER.warning("Thêm đơn hàng thất bại, không có hàng nào được thêm.");
                    return false;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm đơn hàng và ghi nhận thu nhập: " + e.getMessage(), e);
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback nếu có lỗi
                } catch (SQLException ex) {
                    LOGGER.log(Level.SEVERE, "Lỗi khi rollback giao dịch: " + ex.getMessage(), ex);
                }
            }
            throw e; // Ném lại ngoại lệ để lớp gọi xử lý
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true); // Đặt lại auto-commit về true
                    conn.close(); // Đóng kết nối giao dịch
                    LOGGER.info("Đã đóng kết nối giao dịch cho addOrder.");
                } catch (SQLException e) {
                    LOGGER.log(Level.SEVERE, "Lỗi khi đóng kết nối sau giao dịch: " + e.getMessage(), e);
                }
            }
        }
    }

    private int getGeneratedOrderId(PreparedStatement stmt) throws SQLException {
        try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
            return -1; // Trả về -1 nếu không lấy được ID
        }
    }

    public boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM Orders WHERE order_id = ?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setInt(1, orderId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa đơn hàng: " + e.getMessage(), e);
            throw e;
        }
    }

    // --- Các phương thức CRUD cho Employee ---

    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT EmployeeId, Username, Password, FullName, Position, Role, PhoneNumber, Address FROM Employees";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                employees.add(new Employee(
                    rs.getInt("EmployeeId"),
                    rs.getString("Username"),
                    rs.getString("Password"),
                    rs.getString("FullName"),
                    rs.getString("Position"),
                    rs.getString("Role"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Address")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách nhân viên: " + e.getMessage(), e);
            throw e;
        }
        return employees;
    }

    public boolean addEmployee(String username, String password, String fullName,
                               String position, String role, String phoneNumber, String address) throws SQLException {
        String sql = "INSERT INTO Employees (Username, Password, FullName, Position, Role, PhoneNumber, Address) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, fullName);
            stmt.setString(4, position);
            stmt.setString(5, role);
            stmt.setString(6, phoneNumber);
            stmt.setString(7, address);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm nhân viên: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean updateEmployee(int employeeId, String username, String password, String fullName,
                                  String position, String role, String phoneNumber, String address) throws SQLException {
        String sql = "UPDATE Employees SET Username = ?, Password = ?, FullName = ?, Position = ?, Role = ?, PhoneNumber = ?, Address = ? WHERE EmployeeId = ?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, fullName);
            stmt.setString(4, position);
            stmt.setString(5, role);
            stmt.setString(6, phoneNumber);
            stmt.setString(7, address);
            stmt.setInt(8, employeeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật nhân viên: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean deleteEmployee(int employeeId) throws SQLException {
        String sql = "DELETE FROM Employees WHERE EmployeeId = ?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setInt(1, employeeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa nhân viên: " + e.getMessage(), e);
            throw e;
        }
    }

    public Employee authenticateUser(String username, String password) throws SQLException {
        String sql = "SELECT EmployeeId, Username, Password, FullName, Position, Role, PhoneNumber, Address FROM Employees WHERE Username = ? AND Password = ?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                        rs.getInt("EmployeeId"),
                        rs.getString("Username"),
                        rs.getString("Password"),
                        rs.getString("FullName"),
                        rs.getString("Position"),
                        rs.getString("Role"),
                        rs.getString("PhoneNumber"),
                        rs.getString("Address")
                    );
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xác thực người dùng: " + e.getMessage(), e);
            throw e;
        }
        return null;
    }

    // --- Các phương thức CRUD cho Promotion ---

    public List<Promotion> getAllPromotions() throws SQLException {
        List<Promotion> promotions = new ArrayList<>();
        String sql = "SELECT promotion_id, code, name, description, discount_percentage, discount_amount, start_date, end_date, status FROM Promotions";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                promotions.add(new Promotion(
                    rs.getInt("promotion_id"),
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDouble("discount_percentage"),
                    rs.getDouble("discount_amount"),
                    rs.getDate("start_date"),
                    rs.getDate("end_date"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách khuyến mãi: " + e.getMessage(), e);
            throw e;
        }
        return promotions;
    }

    public boolean addPromotion(Promotion promo) throws SQLException {
        String sql = "INSERT INTO Promotions (code, name, description, discount_percentage, discount_amount, start_date, end_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, promo.getPromotionCode());
            stmt.setString(2, promo.getPromotionName());
            stmt.setString(3, promo.getDescription());
            stmt.setDouble(4, promo.getDiscountPercentage());
            stmt.setDouble(5, promo.getDiscountAmount());
            stmt.setDate(6, promo.getStartDate());
            stmt.setDate(7, promo.getEndDate());
            stmt.setString(8, promo.getStatus());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getSQLState() != null && e.getSQLState().startsWith("23")) { // Mã lỗi SQLSTATE cho ràng buộc duy nhất (Unique Constraint)
                LOGGER.log(Level.WARNING, "Mã khuyến mãi đã tồn tại: " + promo.getPromotionCode(), e);
                throw new SQLException("Mã khuyến mãi '" + promo.getPromotionCode() + "' đã tồn tại. Vui lòng chọn mã khác.", e);
            }
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm chương trình khuyến mãi: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean updatePromotion(Promotion promo) throws SQLException {
        String sql = "UPDATE Promotions SET code=?, name=?, description=?, discount_percentage=?, discount_amount=?, start_date=?, end_date=?, status=? WHERE promotion_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, promo.getPromotionCode());
            stmt.setString(2, promo.getPromotionName());
            stmt.setString(3, promo.getDescription());
            stmt.setDouble(4, promo.getDiscountPercentage());
            stmt.setDouble(5, promo.getDiscountAmount());
            stmt.setDate(6, promo.getStartDate());
            stmt.setDate(7, promo.getEndDate());
            stmt.setString(8, promo.getStatus());
            stmt.setInt(9, promo.getPromotionId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getSQLState() != null && e.getSQLState().startsWith("23")) { // Mã lỗi SQLSTATE cho ràng buộc duy nhất
                LOGGER.log(Level.WARNING, "Mã khuyến mãi đã tồn tại khi cập nhật: " + promo.getPromotionCode(), e);
                throw new SQLException("Mã khuyến mãi '" + promo.getPromotionCode() + "' đã tồn tại cho một khuyến mãi khác. Vui lòng chọn mã khác.", e);
            }
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật chương trình khuyến mãi: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean deletePromotion(int promotionId) throws SQLException {
        String sql = "DELETE FROM Promotions WHERE promotion_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setInt(1, promotionId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa khuyến mãi: " + e.getMessage(), e);
            throw e;
        }
    }

    // --- Các phương thức CRUD cho Income ---

    // Phương thức thêm thu nhập (dành cho các trường hợp không phải từ Order)
    public boolean addIncome(String description, double amount, Date incomeDate, String source) throws SQLException {
        String sql = "INSERT INTO Incomes (description, amount, income_date, source) VALUES (?, ?, ?, ?)";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, description);
            stmt.setDouble(2, amount);
            stmt.setDate(3, incomeDate);
            stmt.setString(4, source);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm thu nhập: " + e.getMessage(), e);
            throw e;
        }
    }

    // Phương thức nội bộ để thêm thu nhập, sử dụng một kết nối đã tồn tại (cho giao dịch)
    private boolean addIncomeInternal(Connection conn, String description, double amount, Date incomeDate, String source) throws SQLException {
        String sql = "INSERT INTO Incomes (description, amount, income_date, source) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) { // Sử dụng kết nối đã truyền vào
            stmt.setString(1, description);
            stmt.setDouble(2, amount);
            stmt.setDate(3, incomeDate);
            stmt.setString(4, source);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm thu nhập (internal): " + e.getMessage(), e);
            throw e;
        }
    }

    public List<Income> getAllIncomes() throws SQLException {
        List<Income> incomes = new ArrayList<>();
        String sql = "SELECT income_id, description, amount, income_date, source FROM Incomes ORDER BY income_date DESC";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                incomes.add(new Income(
                    rs.getInt("income_id"),
                    rs.getString("description"),
                    rs.getDouble("amount"),
                    rs.getDate("income_date"),
                    rs.getString("source")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách thu nhập: " + e.getMessage(), e);
            throw e;
        }
        return incomes;
    }

    public boolean updateIncome(int incomeId, String description, double amount, Date incomeDate, String source) throws SQLException {
        String sql = "UPDATE Incomes SET description=?, amount=?, income_date=?, source=? WHERE income_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, description);
            stmt.setDouble(2, amount);
            stmt.setDate(3, incomeDate);
            stmt.setString(4, source);
            stmt.setInt(5, incomeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật thu nhập: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean deleteIncome(int incomeId) throws SQLException {
        String sql = "DELETE FROM Incomes WHERE income_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setInt(1, incomeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa thu nhập: " + e.getMessage(), e);
            throw e;
        }
    }

    // --- Các phương thức CRUD cho Expense ---

    public boolean addExpense(String description, double amount, Date expenseDate, String category) throws SQLException {
        String sql = "INSERT INTO Expenses (description, amount, expense_date, category) VALUES (?, ?, ?, ?)";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, description);
            stmt.setDouble(2, amount);
            stmt.setDate(3, expenseDate);
            stmt.setString(4, category);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi thêm chi phí: " + e.getMessage(), e);
            throw e;
        }
    }

    public List<Expense> getAllExpenses() throws SQLException {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT expense_id, description, amount, expense_date, category FROM Expenses ORDER BY expense_date DESC";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                expenses.add(new Expense(
                    rs.getInt("expense_id"),
                    rs.getString("description"),
                    rs.getDouble("amount"),
                    rs.getDate("expense_date"),
                    rs.getString("category")
                ));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi lấy danh sách chi phí: " + e.getMessage(), e);
            throw e;
        }
        return expenses;
    }

    public boolean updateExpense(int expenseId, String description, double amount, Date expenseDate, String category) throws SQLException {
        String sql = "UPDATE Expenses SET description=?, amount=?, expense_date=?, category=? WHERE expense_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setString(1, description);
            stmt.setDouble(2, amount);
            stmt.setDate(3, expenseDate);
            stmt.setString(4, category);
            stmt.setInt(5, expenseId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi cập nhật chi phí: " + e.getMessage(), e);
            throw e;
        }
    }

    public boolean deleteExpense(int expenseId) throws SQLException {
        String sql = "DELETE FROM Expenses WHERE expense_id=?";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             PreparedStatement stmt = currentConnection.prepareStatement(sql)) {
            stmt.setInt(1, expenseId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi xóa chi phí: " + e.getMessage(), e);
            throw e;
        }
    }
    
    // --- Các phương thức thống kê tài chính ---

    public double getTotalIncomes() throws SQLException {
        double total = 0;
        String sql = "SELECT SUM(amount) AS TotalIncomes FROM Incomes";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             Statement stmt = currentConnection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                total = rs.getDouble("TotalIncomes");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tính tổng thu nhập: " + e.getMessage(), e);
            throw e;
        }
        return total;
    }

    public double getTotalExpenses() throws SQLException {
        double total = 0;
        String sql = "SELECT SUM(amount) AS TotalExpenses FROM Expenses";
        try (Connection currentConnection = createConnection(); // Mở kết nối mới
             Statement stmt = currentConnection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                total = rs.getDouble("TotalExpenses");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Lỗi khi tính tổng chi phí: " + e.getMessage(), e);
            throw e;
        }
        return total;
    }

    public double getNetProfit() throws SQLException {
        // Tái sử dụng các phương thức đã có, chúng sẽ tự động mở và đóng kết nối riêng
        return getTotalIncomes() - getTotalExpenses();
    }
    
    // Đã xóa closeConnection() vì không còn cần thiết với mô hình này.
}