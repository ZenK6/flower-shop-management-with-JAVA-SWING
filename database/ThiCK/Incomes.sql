-- ??m b?o b?n ?ang s? d?ng database 'Hoa'
USE Hoa;
GO

-- Xóa b?ng Incomes n?u nó ?ã t?n t?i ?? tránh l?i khi t?o l?i, nh?ng ch? trong database Hoa
IF OBJECT_ID('Hoa.dbo.Incomes', 'U') IS NOT NULL
    DROP TABLE Hoa.dbo.Incomes;
GO

-- T?o b?ng Incomes trong database Hoa
CREATE TABLE Incomes (
    income_id INT IDENTITY(1,1) PRIMARY KEY, -- T? ??ng t?ng, khóa chính
    description NVARCHAR(255) NOT NULL,
    amount DECIMAL(18, 2) NOT NULL CHECK (Amount >= 0), -- S? d?ng DECIMAL cho ti?n t?
    income_date DATE NOT NULL,
    source NVARCHAR(100) -- ?ã thay ??i t? NVARCHAR(50) sang NVARCHAR(100) ?? phù h?p v?i code Java
);
GO

-- Xóa b?ng Expenses n?u nó ?ã t?n t?i ?? tránh l?i khi t?o l?i, nh?ng ch? trong database Hoa
IF OBJECT_ID('Hoa.dbo.Expenses', 'U') IS NOT NULL
    DROP TABLE Hoa.dbo.Expenses;
GO

-- T?o b?ng Expenses trong database Hoa
CREATE TABLE Expenses (
    expense_id INT IDENTITY(1,1) PRIMARY KEY, -- T? ??ng t?ng, khóa chính
    description NVARCHAR(255) NOT NULL,
    amount DECIMAL(18, 2) NOT NULL CHECK (Amount >= 0), -- S? d?ng DECIMAL cho ti?n t?
    expense_date DATE NOT NULL,
    category NVARCHAR(100) -- ?ã thay ??i t? NVARCHAR(50) sang NVARCHAR(100) ?? phù h?p v?i code Java
);
GO

-- Thêm m?t s? d? li?u m?u vào b?ng Incomes (tùy ch?n)
INSERT INTO Incomes (description, amount, income_date, source) VALUES
(N'Bán hàng tháng 5', 15000000.00, '2024-05-20', N'Sale'),
(N'Hoàn ti?n khách hàng', 500000.00, '2024-05-25', N'Refund'),
(N'Doanh thu d?ch v?', 7500000.00, '2024-06-01', N'Sale'),
(N'Thu nh?p ph?', 200000.00, '2024-06-05', N'Other');
GO

-- Thêm m?t s? d? li?u m?u vào b?ng Expenses (tùy ch?n)
INSERT INTO Expenses (description, amount, expense_date, category) VALUES
(N'Nh?p hàng hóa m?i', 8000000.00, '2024-05-15', N'Nhap_hang'),
(N'L??ng nhân viên tháng 5', 4500000.00, '2024-05-30', N'Luong_nhan_vien'),
(N'Chi phí ?i?n n??c', 750000.00, '2024-06-03', N'Van_hanh'),
(N'Chi phí qu?ng cáo Facebook', 1200000.00, '2024-06-07', N'Marketing'),
(N'S?a ch?a thi?t b?', 300000.00, '2024-06-10', N'Other');
GO

-- Xác minh các b?ng và d? li?u
SELECT * FROM Incomes;
SELECT * FROM Expenses;