import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class MainFrame extends JFrame {
    private final Management ql = new Management();

    // Bảng hiển thị dữ liệu
    private DefaultTableModel tableModel;
    private JTable table;

    // Form nhập thuộc tính chung
    private JComboBox<String> cbLoai;
    private JTextField txtMauSac, txtChatLieu, txtDungTich, txtSoNgan, txtThuongHieu;

    // Panel chứa thuộc tính riêng (đổi theo loại)
    private CardLayout cardLayout;
    private JPanel pnlThuocTinhRieng;

    // Thuộc tính riêng BaloDuLich
    private JTextField txtKieuQuai, txtSoKhoaKeo, txtMaxLaptop;
    private JCheckBox chkDaiNguc, chkNganLaptop;

    // Thuộc tính riêng CapDeoCheo
    private JTextField txtKieuDay, txtDoDaiDay, txtKieuNapCap, txtLoaiKhoaNap;
    private JCheckBox chkDemVai, chkChongTrom;

    public MainFrame() {
        setTitle("Quản Lý Cặp Sách - Giao Diện Swing");
        setSize(1050, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        initMenuBar();
        initFormPanel();
        initTablePanel();
        initButtonPanel();

        // Cập nhật panel thuộc tính riêng theo lựa chọn ban đầu
        chuyenPanelLoai();
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("Tệp");

        JMenuItem miOpen = new JMenuItem("Mở tệp (.dat / .txt / .csv)...");
        JMenuItem miSaveBin = new JMenuItem("Lưu nhị phân (.dat)...");
        JMenuItem miSaveTxt = new JMenuItem("Lưu văn bản (.txt)...");
        JMenuItem miExit = new JMenuItem("Thoát");

        miOpen.addActionListener(e -> xuLyMoFile());
        miSaveBin.addActionListener(e -> xuLyLuuFile(true));
        miSaveTxt.addActionListener(e -> xuLyLuuFile(false));
        miExit.addActionListener(e -> System.exit(0));

        menuFile.add(miOpen);
        menuFile.add(miSaveBin);
        menuFile.add(miSaveTxt);
        menuFile.addSeparator();
        menuFile.add(miExit);

        menuBar.add(menuFile);
        setJMenuBar(menuBar);
    }

    private void initFormPanel() {
        JPanel pnlTop = new JPanel(new BorderLayout(10, 5));
        pnlTop.setBorder(BorderFactory.createTitledBorder("Thông tin Cặp Sách"));

        // Phần thuộc tính chung (bên trái)
        JPanel pnlChung = new JPanel(new GridLayout(6, 2, 6, 6));
        cbLoai = new JComboBox<>(new String[]{"BaloDuLich", "CapDeoCheo"});
        txtThuongHieu = new JTextField();
        txtMauSac = new JTextField();
        txtChatLieu = new JTextField();
        txtDungTich = new JTextField();
        txtSoNgan = new JTextField();

        pnlChung.add(new JLabel("Loại:"));
        pnlChung.add(cbLoai);
        pnlChung.add(new JLabel("Thương hiệu:"));
        pnlChung.add(txtThuongHieu);
        pnlChung.add(new JLabel("Màu sắc:"));
        pnlChung.add(txtMauSac);
        pnlChung.add(new JLabel("Chất liệu:"));
        pnlChung.add(txtChatLieu);
        pnlChung.add(new JLabel("Dung tích (> 0):"));
        pnlChung.add(txtDungTich);
        pnlChung.add(new JLabel("Số ngăn (>= 1):"));
        pnlChung.add(txtSoNgan);

        // Phần thuộc tính riêng (bên phải) dùng CardLayout
        cardLayout = new CardLayout();
        pnlThuocTinhRieng = new JPanel(cardLayout);

        // Card 1: BaloDuLich
        JPanel pnlBalo = new JPanel(new GridLayout(5, 2, 6, 6));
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
        pnlBalo.add(new JLabel("Laptop tối đa:"));
        pnlBalo.add(txtMaxLaptop);

        // Card 2: CapDeoCheo
        JPanel pnlDeoCheo = new JPanel(new GridLayout(6, 2, 6, 6));
        txtKieuDay = new JTextField();
        txtDoDaiDay = new JTextField();
        txtKieuNapCap = new JTextField();
        chkDemVai = new JCheckBox("Có đệm vai");
        txtLoaiKhoaNap = new JTextField();
        chkChongTrom = new JCheckBox("Có ngăn chống trộm");

        pnlDeoCheo.add(new JLabel("Kiểu dây:"));
        pnlDeoCheo.add(txtKieuDay);
        pnlDeoCheo.add(new JLabel("Độ dài dây (> 0):"));
        pnlDeoCheo.add(txtDoDaiDay);
        pnlDeoCheo.add(new JLabel("Kiểu nắp cặp:"));
        pnlDeoCheo.add(txtKieuNapCap);
        pnlDeoCheo.add(new JLabel("Đệm vai:"));
        pnlDeoCheo.add(chkDemVai);
        pnlDeoCheo.add(new JLabel("Loại khóa nắp:"));
        pnlDeoCheo.add(txtLoaiKhoaNap);
        pnlDeoCheo.add(new JLabel("Chống trộm:"));
        pnlDeoCheo.add(chkChongTrom);

        pnlThuocTinhRieng.add(pnlBalo, "BaloDuLich");
        pnlThuocTinhRieng.add(pnlDeoCheo, "CapDeoCheo");

        cbLoai.addActionListener(e -> chuyenPanelLoai());

        pnlTop.add(pnlChung, BorderLayout.CENTER);
        pnlTop.add(pnlThuocTinhRieng, BorderLayout.EAST);
        pnlThuocTinhRieng.setPreferredSize(new Dimension(420, 180));

        add(pnlTop, BorderLayout.NORTH);
    }

    private void initTablePanel() {
        String[] columns = {
            "STT", "Loại", "Thương hiệu", "Màu sắc", "Chất liệu", "Dung tích", "Số ngăn", "Thuộc tính riêng"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa trực tiếp trên ô bảng
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(7).setPreferredWidth(360);

        // Khi click vào 1 dòng trên bảng -> đổ dữ liệu lên form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0 && row < ql.getDanhSach().size()) {
                    doDuLieuLenForm(ql.getDanhSach().get(row));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách Cặp Sách"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initButtonPanel() {
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới form");
        JButton btnLuuDat = new JButton("Lưu .dat");
        JButton btnLuuTxt = new JButton("Lưu .txt");
        JButton btnMoFile = new JButton("Mở tệp");

        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnLamMoi.addActionListener(e -> xoaTrangForm());
        btnLuuDat.addActionListener(e -> xuLyLuuFile(true));
        btnLuuTxt.addActionListener(e -> xuLyLuuFile(false));
        btnMoFile.addActionListener(e -> xuLyMoFile());

        pnlButtons.add(btnThem);
        pnlButtons.add(btnSua);
        pnlButtons.add(btnXoa);
        pnlButtons.add(btnLamMoi);
        pnlButtons.add(btnLuuDat);
        pnlButtons.add(btnLuuTxt);
        pnlButtons.add(btnMoFile);

        add(pnlButtons, BorderLayout.SOUTH);
    }

    private void chuyenPanelLoai() {
        String loai = (String) cbLoai.getSelectedItem();
        cardLayout.show(pnlThuocTinhRieng, loai);
    }

    private CapSach layDoiTuongTuForm() {
        String thuongHieu = kiemTraChuoi(txtThuongHieu.getText(), "Thương hiệu");
        String mauSac = kiemTraChuoi(txtMauSac.getText(), "Màu sắc");
        String chatLieu = kiemTraChuoi(txtChatLieu.getText(), "Chất liệu");
        double dungTich = kiemTraSoThucDuong(txtDungTich.getText(), "Dung tích");
        int soNgan = kiemTraSoNguyenMin(txtSoNgan.getText(), "Số ngăn", 1);

        String loai = (String) cbLoai.getSelectedItem();
        if ("BaloDuLich".equals(loai)) {
            String kieuQuai = kiemTraChuoi(txtKieuQuai.getText(), "Kiểu quai");
            boolean coDaiNguc = chkDaiNguc.isSelected();
            int soKhoaKeo = kiemTraSoNguyenMin(txtSoKhoaKeo.getText(), "Số khóa kéo", 0);
            boolean coNganLaptop = chkNganLaptop.isSelected();
            double maxLaptop = coNganLaptop
                    ? kiemTraSoThucDuong(txtMaxLaptop.getText(), "Kích thước laptop tối đa")
                    : kiemTraSoThucMin(txtMaxLaptop.getText(), "Kích thước laptop tối đa", 0);

            return new BaloDuLich(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuQuai, coDaiNguc, soKhoaKeo, coNganLaptop, maxLaptop);
        } else {
            String kieuDay = kiemTraChuoi(txtKieuDay.getText(), "Kiểu dây");
            int doDaiDay = kiemTraSoNguyenMin(txtDoDaiDay.getText(), "Độ dài dây", 1);
            String kieuNapCap = kiemTraChuoi(txtKieuNapCap.getText(), "Kiểu nắp cặp");
            boolean coDemVai = chkDemVai.isSelected();
            String loaiKhoaNap = kiemTraChuoi(txtLoaiKhoaNap.getText(), "Loại khóa nắp");
            boolean coChongTrom = chkChongTrom.isSelected();

            return new CapDeoCheo(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuDay, doDaiDay, kieuNapCap, coDemVai, loaiKhoaNap, coChongTrom);
        }
    }

    private void xuLyThem() {
        try {
            CapSach item = layDoiTuongTuForm();
            ql.themDS(item);
            capNhatBang();
            xoaTrangForm();
            JOptionPane.showMessageDialog(this, "Thêm thành công!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xuLySua() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để sửa.");
            return;
        }
        try {
            CapSach item = layDoiTuongTuForm();
            ql.suaDS(row, item);
            capNhatBang();
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
        } catch (IllegalArgumentException | IndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi cập nhật", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xuLyXoa() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để xóa.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa dòng " + row + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            ql.xoaDS(row);
            capNhatBang();
            xoaTrangForm();
        }
    }

    private void xuLyLuuFile(boolean nhiPhan) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();
            String ext = nhiPhan ? ".dat" : ".txt";
            if (!path.toLowerCase().endsWith(ext)) {
                path += ext;
            }
            try {
                if (nhiPhan) {
                    ql.ghiDS(path);
                } else {
                    ql.ghiDSVanBan(path);
                }
                JOptionPane.showMessageDialog(this, "Đã lưu tệp:\n" + path);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi ghi tệp: " + ex.getMessage(),
                        "Lỗi I/O", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void xuLyMoFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            try {
                ql.taiDS(path);
                capNhatBang();
                JOptionPane.showMessageDialog(this, "Tải thành công " + ql.getDanhSach().size() + " phần tử.");
            } catch (IOException | ClassNotFoundException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi mở tệp: " + ex.getMessage(),
                        "Lỗi đọc tệp", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void capNhatBang() {
        tableModel.setRowCount(0);
        List<CapSach> ds = ql.getDanhSach();
        for (int i = 0; i < ds.size(); i++) {
            CapSach item = ds.get(i);
            String rieng = "";
            if (item instanceof BaloDuLich b) {
                rieng = "Quai: " + b.getKieuQuai()
                        + ", Đai ngực: " + b.isCoDaiNguc()
                        + ", Khóa: " + b.getSoKhoaKeo()
                        + ", Laptop: " + b.isCoNganLaptop()
                        + " (" + b.getKichThuocLaptopToiDa() + ")";
            } else if (item instanceof CapDeoCheo c) {
                rieng = "Dây: " + c.getKieuDay()
                        + " (" + c.getDoDaiDay() + ")"
                        + ", Nắp: " + c.getKieuNapCap()
                        + ", Đệm vai: " + c.isCoDemVai()
                        + ", Khóa: " + c.getLoaiKhoaNap()
                        + ", Chống trộm: " + c.isCoNganChongTrom();
            }

            tableModel.addRow(new Object[]{
                i,
                item.getClass().getSimpleName(),
                item.getThuongHieu(),
                item.getMauSac(),
                item.getChatLieu(),
                item.kiemTraDungTich(),
                item.getSoNgan(),
                rieng
            });
        }
    }

    private void doDuLieuLenForm(CapSach item) {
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
    }

    private void xoaTrangForm() {
        txtThuongHieu.setText("");
        txtMauSac.setText("");
        txtChatLieu.setText("");
        txtDungTich.setText("");
        txtSoNgan.setText("");
        txtKieuQuai.setText("");
        chkDaiNguc.setSelected(false);
        txtSoKhoaKeo.setText("");
        chkNganLaptop.setSelected(false);
        txtMaxLaptop.setText("");
        txtKieuDay.setText("");
        txtDoDaiDay.setText("");
        txtKieuNapCap.setText("");
        chkDemVai.setSelected(false);
        txtLoaiKhoaNap.setText("");
        chkChongTrom.setSelected(false);
        table.clearSelection();
    }

    // Các hàm kiểm tra dữ liệu đầu vào
    private String kiemTraChuoi(String raw, String tenTruong) {
        String s = raw == null ? "" : raw.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException(tenTruong + " không được để trống.");
        }
        return s;
    }

    private int kiemTraSoNguyenMin(String raw, String tenTruong, int min) {
        try {
            int val = Integer.parseInt(raw.trim());
            if (val < min) {
                throw new IllegalArgumentException(tenTruong + " phải >= " + min + ".");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(tenTruong + " phải là số nguyên hợp lệ.");
        }
    }

    private double kiemTraSoThucDuong(String raw, String tenTruong) {
        try {
            double val = Double.parseDouble(raw.trim());
            if (val <= 0) {
                throw new IllegalArgumentException(tenTruong + " phải > 0.");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(tenTruong + " phải là số thực hợp lệ.");
        }
    }

    private double kiemTraSoThucMin(String raw, String tenTruong, double min) {
        try {
            double val = Double.parseDouble(raw.trim());
            if (val < min) {
                throw new IllegalArgumentException(tenTruong + " phải >= " + min + ".");
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(tenTruong + " phải là số thực hợp lệ.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}

