-- Ch?n c? s? d? li?u ?? làm vi?c
USE Hoa;
GO

-- Xóa b?ng Employees n?u nó ?ã t?n t?i ?? tránh l?i khi t?o l?i
IF OBJECT_ID('Employees', 'U') IS NOT NULL
    DROP TABLE Employees;
GO

-- T?o b?ng Employees
CREATE TABLE Employees (
    EmployeeId INT IDENTITY(1,1) PRIMARY KEY,     -- ?ã ??i thành 'EmployeeId' ?? kh?p v?i code Java
    Username NVARCHAR(50) NOT NULL UNIQUE,       -- Gi? ??nh tên c?t là 'Username'
    Password NVARCHAR(255) NOT NULL,             -- Gi? ??nh tên c?t là 'Password'
    FullName NVARCHAR(100) NOT NULL,             -- Gi? ??nh tên c?t là 'FullName'
    Position NVARCHAR(50),                       -- Gi? ??nh tên c?t là 'Position'
    Role NVARCHAR(20) NOT NULL,                  -- Gi? ??nh tên c?t là 'Role' (Admin, User, Tester)
    PhoneNumber NVARCHAR(20),                    -- Gi? ??nh tên c?t là 'PhoneNumber'
    Address NVARCHAR(255)                        -- Gi? ??nh tên c?t là 'Address'
);
GO

-- Thêm m?t s? d? li?u m?u vào b?ng Employees (tùy ch?n)
-- ??m b?o các tên c?t trong INSERT kh?p v?i tên c?t ?ã t?o ? trên
INSERT INTO Employees (Username, Password, FullName, Position, Role, PhoneNumber, Address)
VALUES
(N'admin_user', N'hashed_admin_pass', N'Nguy?n V?n An', N'Qu?n lý c?a hàng', N'Admin', N'0901234567', N'123 ???ng Tr?n Phú, Q.1, TP.HCM'),
(N'staff_01', N'staff_pass_123', N'Lê Th? Bình', N'Nhân viên bán hàng', N'User', N'0902345678', N'456 ???ng Lê L?i, Q. Bình Th?nh, TP.HCM'),
(N'tester_01', N'test_pass', N'Ph?m V?n C??ng', N'Ki?m th? viên', N'Tester', N'0903456789', N'789 ???ng Nam K? Kh?i Ngh?a, Q.3, TP.HCM');
GO

-- Ki?m tra d? li?u trong b?ng (tùy ch?n)
SELECT * FROM Employees;
GO