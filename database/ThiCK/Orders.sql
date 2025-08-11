-- Ch?n c? s? d? li?u ?? làm vi?c
USE Hoa;
GO

-- Xóa b?ng Orders n?u nó ?ã t?n t?i ?? tránh l?i khi t?o l?i
IF OBJECT_ID('Orders', 'U') IS NOT NULL
    DROP TABLE Orders;
GO

-- T?o b?ng Orders
CREATE TABLE Orders (
    order_id INT IDENTITY(1,1) PRIMARY KEY, -- Khóa chính t? ??ng t?ng
    customer_name NVARCHAR(255) NOT NULL,   -- Tên khách hàng
    phone_number VARCHAR(20) NOT NULL,      -- S? ?i?n tho?i khách hàng
    address NVARCHAR(500) NOT NULL,         -- ??a ch? giao hàng
    order_date DATE NOT NULL,               -- Ngày ??t hàng
    total_amount DECIMAL(18, 2) NOT NULL,   -- T?ng s? ti?n c?a ??n hàng
    status NVARCHAR(50) NOT NULL,           -- Tr?ng thái ??n hàng (ví d?: '?ang x? lý', '?ã giao', '?ã h?y')
    flower_name NVARCHAR(255) NOT NULL,     -- Tên hoa trong ??n hàng (??n gi?n hóa, có th? c?n b?ng OrderDetails riêng trong h? th?ng l?n h?n)
    quantity INT NOT NULL                   -- S? l??ng hoa
);
GO

-- Thêm m?t s? d? li?u m?u vào b?ng Orders (tùy ch?n)
INSERT INTO Orders (customer_name, phone_number, address, order_date, total_amount, status, flower_name, quantity)
VALUES
('Nguy?n V?n A', '0912345678', N'123 ???ng Tr?n H?ng ??o, Q1, TP.HCM', '2023-01-15', 250000.00, N'?ang x? lý', N'Hoa h?ng ??', 10),
('Tr?n Th? B', '0987654321', N'456 ???ng Lê L?i, Q3, TP.HCM', '2023-01-20', 150000.00, N'?ã giao', N'Hoa h??ng d??ng', 5),
('Lê V?n C', '0901122334', N'789 ???ng Nguy?n Hu?, Q.Bình Th?nh, TP.HCM', '2023-02-01', 300000.00, N'?ang x? lý', N'Hoa ly', 8),
('Ph?m Th? D', '0909888777', N'101 ???ng Phan Chu Trinh, Q.Hoàn Ki?m, Hà N?i', '2023-02-05', 180000.00, N'?ã h?y', N'Hoa c?m tú c?u', 12),
('Hoàng V?n E', '0977666555', N'202 ???ng Ba ?ình, Q.??ng ?a, Hà N?i', '2023-02-10', 400000.00, N'?ã giao', N'Hoa tulip', 15);
GO

-- Ki?m tra d? li?u trong b?ng (tùy ch?n)
SELECT * FROM Orders;
GO