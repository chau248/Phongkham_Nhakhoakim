package ui;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import controller.CauHinhController;

// Thông tin phòng khám in trên hóa đơn và thuế VAT
@SuppressWarnings("serial") // Lớp giao diện Swing
public class ThongTinPhongKham extends JPanel {

    private CauHinhController cauHinhController = new CauHinhController();

    private JTextField txtTen = TienIch.oNhap(30);
    private JTextField txtDiaChi = TienIch.oNhap(30);
    private JTextField txtSdt = TienIch.oNhap(30);
    private JTextField txtMaSoThue = TienIch.oNhap(30);

    public ThongTinPhongKham() {
        JButton btnLuu = TienIch.nutChinh("Lưu");
        btnLuu.addActionListener(e -> luu());
        txtTen.setText(cauHinhController.layThamSo(CauHinhController.TEN_PHONG_KHAM));
        txtDiaChi.setText(cauHinhController.layThamSo(CauHinhController.DIA_CHI));
        txtSdt.setText(cauHinhController.layThamSo(CauHinhController.SO_DIEN_THOAI));
        txtMaSoThue.setText(cauHinhController.layThamSo(CauHinhController.MA_SO_THUE));
        TienIch.xepManHinh(this, TienIch.tieuDe("Thông tin phòng khám"),
                TienIch.doanChu("Các thông tin này in ở đầu hóa đơn. Thuế VAT cố định 8%.",
                        TienIch.MAU_XAM),
                TienIch.the(TienIch.taoForm(new String[] {"Tên phòng khám", "Địa chỉ", "Số điện thoại", "Mã số thuế"},
                        new java.awt.Component[] {txtTen, txtDiaChi, txtSdt, txtMaSoThue}), TienIch.dong(btnLuu)));
    }

    private void luu() {
        try {
            cauHinhController.luuThongTin(txtTen.getText(), txtDiaChi.getText(), txtSdt.getText(), txtMaSoThue.getText());
            TienIch.thongTin("Đã lưu thông tin phòng khám.");
        } catch (RuntimeException e) {
            TienIch.baoLoi(e);
        }
    }
}
