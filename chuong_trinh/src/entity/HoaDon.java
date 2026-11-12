package entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Hóa đơn thanh toán của một lượt khám
public class HoaDon {

    private String maHoaDon; // Mã hóa đơn, dạng HD000001
    private BenhNhan maBenhNhan; // Bệnh nhân
    private NhanVien maNhanVien; // Nhân viên lập hóa đơn
    private LocalDateTime ngayLap; // Ngày lập
    private LocalDateTime ngayThanhToan; // Ngày thanh toán
    private String hinhThucThanhToan; // Tiền mặt, Chuyển khoản, Thẻ hoặc Ví điện tử
    private String trangThai; // Chưa thanh toán, Đã thanh toán hoặc Đã hủy
    private String ghiChu; // Ghi chú
    private List<ChiTietHoaDon> dsChiTiet = new ArrayList<>(); // Các dòng chi tiết

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public BenhNhan getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(BenhNhan maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public NhanVien getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(NhanVien maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public LocalDateTime getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(LocalDateTime ngayLap) {
        this.ngayLap = ngayLap;
    }

    public LocalDateTime getNgayThanhToan() {
        return ngayThanhToan;
    }

    public void setNgayThanhToan(LocalDateTime ngayThanhToan) {
        this.ngayThanhToan = ngayThanhToan;
    }

    // Thuế VAT cố định 8%
    public static final int PHAN_TRAM_THUE = 8;

    public BigDecimal getPhanTramThue() {
        return BigDecimal.valueOf(PHAN_TRAM_THUE);
    }

    // Tiền dịch vụ chưa giảm: cộng đơn giá x số lượng của các dòng
    public BigDecimal getTongTienDichVu() {
        BigDecimal tong = BigDecimal.ZERO;
        for (ChiTietHoaDon ct : dsChiTiet) {
            tong = tong.add(ct.tinhTienGoc());
        }
        return tong;
    }

    // Tiền giảm giá: cộng giảm giá của các dòng
    public BigDecimal getTienGiamGia() {
        BigDecimal tong = BigDecimal.ZERO;
        for (ChiTietHoaDon ct : dsChiTiet) {
            tong = ct.getGiamGia() == null ? tong : tong.add(ct.getGiamGia());
        }
        return tong;
    }

    // Tổng tiền trước thuế = tiền dịch vụ - giảm giá
    public BigDecimal getTongTienTruocThue() {
        return getTongTienDichVu().subtract(getTienGiamGia());
    }

    // Tổng tiền phải trả = trước thuế cộng VAT, làm tròn đến đồng
    public BigDecimal getTongTien() {
        return getTongTienTruocThue().multiply(BigDecimal.valueOf(100 + PHAN_TRAM_THUE)).divide(BigDecimal.valueOf(100), 0, java.math.RoundingMode.HALF_UP);
    }

    public String getHinhThucThanhToan() {
        return hinhThucThanhToan;
    }

    public void setHinhThucThanhToan(String hinhThucThanhToan) {
        this.hinhThucThanhToan = hinhThucThanhToan;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public List<ChiTietHoaDon> getDsChiTiet() {
        return dsChiTiet;
    }

    public void setDsChiTiet(List<ChiTietHoaDon> dsChiTiet) {
        this.dsChiTiet = dsChiTiet;
    }

}
