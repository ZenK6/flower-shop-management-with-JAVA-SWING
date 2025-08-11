USE Hoa;
GO

CREATE TABLE CSDL (
    txtTenHoa NVARCHAR(255) PRIMARY KEY NOT NULL, -- Tên hoa là khóa chính
    txtGia INT NOT NULL,
    SoLuong INT NOT NULL,
    ngayNhap DATE NOT NULL,
    mauSac NVARCHAR(100),
    loaiSanPham NVARCHAR(100),
    tenFileAnh NVARCHAR(255) -- L?u tên file ?nh (ví d?: rose.jpg)
);
GO