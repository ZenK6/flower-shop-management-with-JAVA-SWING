-- Ki?m tra n?u database 'Hoa' ?ã t?n t?i thì xóa nó (Tùy ch?n, c?n th?n khi ch?y trên môi tr??ng th?t)
IF DB_ID('Hoa') IS NOT NULL
BEGIN
    ALTER DATABASE Hoa SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE Hoa;
END
GO

-- T?o Database Hoa
CREATE DATABASE Hoa;
GO

-- S? d?ng database Hoa
USE Hoa;
GO