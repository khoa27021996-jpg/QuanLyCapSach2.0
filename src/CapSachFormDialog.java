import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CapSachFormDialog extends JDialog {
    private JComboBox<String> cbLoai;
    private JTextField txtThuongHieu, txtMauSac, txtChatLieu, txtDungTich, txtSoNgan;

    private CardLayout cardLayout;
    private JPanel pnlRieng;

    // Thuộc tính riêng BaloDuLich
    private JTextField txtKieuQuai, txtSoKhoaKeo, txtMaxLaptop;
    private JCheckBox chkDaiNguc, chkNganLaptop;

    // Thuộc tính riêng CapDeoCheo
    private JTextField txtKieuDay, txtDoDaiDay, txtKieuNapCap, txtLoaiKhoaNap;
    private JCheckBox chkDemVai, chkChongTrom;

    private CapSach ketQua;
    private Integer idHienTai;

    public CapSachFormDialog(Frame owner, CapSach itemSua) {
        super(owner, itemSua == null ? "Thêm Cặp Sách" : "Sửa Cặp Sách", true);
        setSize(580, 520);
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(taoFormChung(), BorderLayout.NORTH);
        root.add(taoFormRieng(), BorderLayout.CENTER);
        root.add(taoThanhNut(), BorderLayout.SOUTH);

        cbLoai.addActionListener(e -> doiLoai());
        chkNganLaptop.addActionListener(e -> capNhatTrangThaiLaptop());

        if (itemSua != null) {
            doDuLieu(itemSua);
        } else {
            doiLoai();
            capNhatTrangThaiLaptop();
        }
    }

    private JPanel taoFormChung() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Thuộc tính chung"));

        cbLoai = new JComboBox<>(new String[]{"BaloDuLich", "CapDeoCheo"});
        txtThuongHieu = new JTextField();
        txtMauSac = new JTextField();
        txtChatLieu = new JTextField();
        txtDungTich = new JTextField();
        txtSoNgan = new JTextField();

        panel.add(new JLabel("Loại:"));
        panel.add(cbLoai);
        panel.add(new JLabel("Thương hiệu:"));
        panel.add(txtThuongHieu);
        panel.add(new JLabel("Màu sắc:"));
        panel.add(txtMauSac);
        panel.add(new JLabel("Chất liệu:"));
        panel.add(txtChatLieu);
        panel.add(new JLabel("Dung tích (> 0):"));
        panel.add(txtDungTich);
        panel.add(new JLabel("Số ngăn (>= 1):"));
        panel.add(txtSoNgan);
        return panel;
    }

    private JPanel taoFormRieng() {
        cardLayout = new CardLayout();
        pnlRieng = new JPanel(cardLayout);
        pnlRieng.setBorder(BorderFactory.createTitledBorder("Thuộc tính riêng"));

        // BaloDuLich
        JPanel pnlBalo = new JPanel(new GridLayout(5, 2, 8, 8));
        txtKieuQuai = new JTextField();
        chkDaiNguc = new JCheckBox("Có đai ngực");
        txtSoKhoaKeo = new JTextField();
        chkNganLaptop = new JCheckBox("Có ngăn laptop");
        txtMaxLaptop = new JTextField();

        pnlBalo.add(new JLabel("Kiểu quai:"));
        pnlBalo.add(txtKieuQuai);
        pnlBalo.add(new JLabel("Đai ngực:"));
        pnlBalo.add(chkDaiNguc);
        pnlBalo.add(new JLabel("Số khóa kéo (>= 0):"));
        pnlBalo.add(txtSoKhoaKeo);
        pnlBalo.add(new JLabel("Ngăn laptop:"));
        pnlBalo.add(chkNganLaptop);
        pnlBalo.add(new JLabel("Laptop tối đa (inch):"));
        pnlBalo.add(txtMaxLaptop);

        // CapDeoCheo
        JPanel pnlDeoCheo = new JPanel(new GridLayout(6, 2, 8, 8));
        txtKieuDay = new JTextField();
        txtDoDaiDay = new JTextField();
        txtKieuNapCap = new JTextField();
        chkDemVai = new JCheckBox("Có đệm vai");
        txtLoaiKhoaNap = new JTextField();
        chkChongTrom = new JCheckBox("Có ngăn chống trộm");

        pnlDeoCheo.add(new JLabel("Kiểu dây:"));
        pnlDeoCheo.add(txtKieuDay);
        pnlDeoCheo.add(new JLabel("Độ dài dây (>= 1):"));
        pnlDeoCheo.add(txtDoDaiDay);
        pnlDeoCheo.add(new JLabel("Kiểu nắp cặp:"));
        pnlDeoCheo.add(txtKieuNapCap);
        pnlDeoCheo.add(new JLabel("Đệm vai:"));
        pnlDeoCheo.add(chkDemVai);
        pnlDeoCheo.add(new JLabel("Loại khóa nắp:"));
        pnlDeoCheo.add(txtLoaiKhoaNap);
        pnlDeoCheo.add(new JLabel("Chống trộm:"));
        pnlDeoCheo.add(chkChongTrom);

        pnlRieng.add(pnlBalo, "BaloDuLich");
        pnlRieng.add(pnlDeoCheo, "CapDeoCheo");
        return pnlRieng;
    }

    private JPanel taoThanhNut() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnHuy = new JButton("Hủy");
        JButton btnLuu = new JButton("Lưu");

        btnHuy.addActionListener(e -> {
            ketQua = null;
            dispose();
        });
        btnLuu.addActionListener(e -> xuLyLuu());

        panel.add(btnHuy);
        panel.add(btnLuu);
        return panel;
    }

    private void doiLoai() {
        cardLayout.show(pnlRieng, (String) cbLoai.getSelectedItem());
    }

    private void capNhatTrangThaiLaptop() {
        boolean coLaptop = chkNganLaptop.isSelected();
        txtMaxLaptop.setEnabled(coLaptop);
        if (!coLaptop && txtMaxLaptop.getText().trim().isEmpty()) {
            txtMaxLaptop.setText("0");
        }
    }

    private void doDuLieu(CapSach item) {
        idHienTai = item.getId();
        txtThuongHieu.setText(item.getThuongHieu());
        txtMauSac.setText(item.getMauSac());
        txtChatLieu.setText(item.getChatLieu());
        txtDungTich.setText(String.valueOf(item.kiemTraDungTich()));
        txtSoNgan.setText(String.valueOf(item.getSoNgan()));

        if (item instanceof BaloDuLich b) {
            cbLoai.setSelectedItem("BaloDuLich");
            txtKieuQuai.setText(b.getKieuQuai());
            chkDaiNguc.setSelected(b.isCoDaiNguc());
            txtSoKhoaKeo.setText(String.valueOf(b.getSoKhoaKeo()));
            chkNganLaptop.setSelected(b.isCoNganLaptop());
            txtMaxLaptop.setText(String.valueOf(b.getKichThuocLaptopToiDa()));
        } else if (item instanceof CapDeoCheo c) {
            cbLoai.setSelectedItem("CapDeoCheo");
            txtKieuDay.setText(c.getKieuDay());
            txtDoDaiDay.setText(String.valueOf(c.getDoDaiDay()));
            txtKieuNapCap.setText(c.getKieuNapCap());
            chkDemVai.setSelected(c.isCoDemVai());
            txtLoaiKhoaNap.setText(c.getLoaiKhoaNap());
            chkChongTrom.setSelected(c.isCoNganChongTrom());
        }
        doiLoai();
        capNhatTrangThaiLaptop();
    }

    private void xuLyLuu() {
        try {
            String thuongHieu = batBuoc(txtThuongHieu.getText(), "Thương hiệu");
            String mauSac = batBuoc(txtMauSac.getText(), "Màu sắc");
            String chatLieu = batBuoc(txtChatLieu.getText(), "Chất liệu");
            double dungTich = soThucDuong(txtDungTich.getText(), "Dung tích");
            int soNgan = soNguyenMin(txtSoNgan.getText(), "Số ngăn", 1);

            CapSach item;
            if ("BaloDuLich".equals(cbLoai.getSelectedItem())) {
                String kieuQuai = batBuoc(txtKieuQuai.getText(), "Kiểu quai");
                boolean daiNguc = chkDaiNguc.isSelected();
                int soKhoaKeo = soNguyenMin(txtSoKhoaKeo.getText(), "Số khóa kéo", 0);
                boolean nganLaptop = chkNganLaptop.isSelected();
                double maxLaptop = nganLaptop
                        ? soThucDuong(txtMaxLaptop.getText(), "Laptop tối đa")
                        : soThucMin(txtMaxLaptop.getText(), "Laptop tối đa", 0);

                item = new BaloDuLich(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                        kieuQuai, daiNguc, soKhoaKeo, nganLaptop, maxLaptop);
            } else {
                String kieuDay = batBuoc(txtKieuDay.getText(), "Kiểu dây");
                int doDaiDay = soNguyenMin(txtDoDaiDay.getText(), "Độ dài dây", 1);
                String kieuNap = batBuoc(txtKieuNapCap.getText(), "Kiểu nắp cặp");
                boolean demVai = chkDemVai.isSelected();
                String loaiKhoa = batBuoc(txtLoaiKhoaNap.getText(), "Loại khóa nắp");
                boolean chongTrom = chkChongTrom.isSelected();

                item = new CapDeoCheo(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                        kieuDay, doDaiDay, kieuNap, demVai, loaiKhoa, chongTrom);
            }

            item.setId(idHienTai);
            ketQua = item;
            dispose();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    public CapSach getKetQua() {
        return ketQua;
    }

    private String batBuoc(String raw, String ten) {
        String s = raw == null ? "" : raw.trim();
        if (s.isEmpty()) throw new IllegalArgumentException(ten + " không được để trống.");
        return s;
    }

    private int soNguyenMin(String raw, String ten, int min) {
        try {
            int v = Integer.parseInt(raw.trim());
            if (v < min) throw new IllegalArgumentException(ten + " phải >= " + min + ".");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ten + " phải là số nguyên hợp lệ.");
        }
    }

    private double soThucDuong(String raw, String ten) {
        try {
            double v = Double.parseDouble(raw.trim());
            if (v <= 0) throw new IllegalArgumentException(ten + " phải > 0.");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ten + " phải là số thực hợp lệ.");
        }
    }

    private double soThucMin(String raw, String ten, double min) {
        try {
            double v = Double.parseDouble(raw.trim());
            if (v < min) throw new IllegalArgumentException(ten + " phải >= " + min + ".");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ten + " phải là số thực hợp lệ.");
        }
    }
}