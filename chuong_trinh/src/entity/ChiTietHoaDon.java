package entity;

import java.math.BigDecimal;

// Một dòng dịch vụ trong hóa đơn
public class ChiTietHoaDon {

    private HoaDon maHoaDon; // Hóa đơn chứa dòng này
    private DichVu maDichVu; // Dịch vụ
    private int soLuong; // Số lượng
    private BigDecimal donGia; // Đơn giá lúc lập hóa đơn
    private BigDecimal giamGia; // Giảm giá của dòng
    private int soFDIRang; // Số răng (0 nếu dịch vụ không gắn răng)
    private String ghiChu; // Ghi chú

    public HoaDon getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(HoaDon maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public DichVu getMaDichVu() {
        return maDichVu;
    }

    public void setMaDichVu(DichVu maDichVu) {
        this.maDichVu = maDichVu;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }

    public BigDecimal getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(BigDecimal giamGia) {
        this.giamGia = giamGia;
    }

    public int getSoFDIRang() {
        return soFDIRang;
    }

    public void setSoFDIRang(int soFDIRang) {
        this.soFDIRang = soFDIRang;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    // Tiền gốc của dòng = đơn giá x số lượng
    public BigDecimal tinhTienGoc() {
        return donGia.multiply(BigDecimal.valueOf(soLuong));
    }

    // Thành tiền của dòng = tiền gốc - giảm giá
    public BigDecimal tinhThanhTien() {
        BigDecimal tien = donGia.multiply(BigDecimal.valueOf(soLuong));
        return giamGia == null ? tien : tien.subtract(giamGia);
    }

}
