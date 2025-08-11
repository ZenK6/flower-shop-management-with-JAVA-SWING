USE Hoa;
GO

CREATE TABLE Expenses (
    expense_id INT IDENTITY(1,1) PRIMARY KEY,
    description NVARCHAR(MAX) NOT NULL,
    amount DECIMAL(18, 2) NOT NULL,
    expense_date DATE NOT NULL,
    category NVARCHAR(100) -- Ví d?: Rent, Salaries, Utilities, Supplies
);
GO