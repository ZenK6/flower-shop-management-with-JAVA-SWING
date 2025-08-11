-- Ch?n c? s? d? li?u ?? làm vi?c
USE Hoa;
GO

-- Xóa b?ng Promotions n?u nó ?ã t?n t?i ?? tránh l?i khi t?o l?i
IF OBJECT_ID('Promotions', 'U') IS NOT NULL
    DROP TABLE Promotions;
GO

-- T?o b?ng Promotions
CREATE TABLE Promotions (
    promotion_id INT IDENTITY(1,1) PRIMARY KEY,     -- Khóa chính t? ??ng t?ng
    code NVARCHAR(50) NOT NULL UNIQUE,              -- Mã khuy?n mãi (duy nh?t)
    name NVARCHAR(255) NOT NULL,                    -- ?ã ??i t? 'promotion_name' thành 'name'
    description NVARCHAR(MAX),                      -- Mô t? chi ti?t khuy?n mãi
    discount_percentage DECIMAL(5,2),               -- Ph?n tr?m gi?m giá (ví d?: 10.50 cho 10.5%)
    discount_amount DECIMAL(18,2),                  -- Giá tr? gi?m giá c? ??nh (ví d?: 50000 cho 50.000 VND)
    start_date DATE,                                -- Ngày b?t ??u áp d?ng
    end_date DATE,                                  -- Ngày k?t thúc áp d?ng
    status NVARCHAR(20) NOT NULL                    -- Tr?ng thái (ví d?: 'Active', 'Inactive', 'Expired')
);
GO

-- Thêm m?t s? d? li?u m?u vào b?ng Promotions (tùy ch?n)
-- ?ã c?p nh?t tên c?t t? 'promotion_name' thành 'name' trong VALUES
INSERT INTO Promotions (code, name, description, discount_percentage, discount_amount, start_date, end_date, status)
VALUES
(N'SUMMER2024', N'Khuy?n Mãi Hè 2024', N'Gi?m giá 15% cho t?t c? các lo?i hoa t??i', 15.00, NULL, '2024-06-01', '2024-08-31', N'Active'),
(N'FREESHIP', N'Mi?n Phí Giao Hàng', N'Mi?n phí v?n chuy?n cho ??n hàng trên 200.000 VND', NULL, 0.00, '2024-01-01', '2025-12-31', N'Active'),
(N'NEWCUSTOMER', N'?u ?ãi Khách Hàng M?i', N'Gi?m 50.000 VND cho ??n hàng ??u tiên', NULL, 50000.00, '2024-05-15', '2024-07-15', N'Active'),
(N'FLASH24H', N'Flash Sale 24H', N'Gi?m 20% cho hoa h?ng trong 24 gi?', 20.00, NULL, '2024-06-14', '2024-06-15', N'Inactive');
GO

-- Ki?m tra d? li?u trong b?ng (tùy ch?n)
SELECT * FROM Promotions;
GO