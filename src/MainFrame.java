import javax.swing.*;
import javax.swing.border.EmptyBorder;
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

    // Bảng màu giao diện
    private static final Color BG_MAIN = new Color(244, 246, 250);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BORDER_COLOR = new Color(208, 215, 222);
    private static final Color BTN_ADD = new Color(22, 163, 74);
    private static final Color BTN_EDIT = new Color(37, 99, 235);
    private static final Color BTN_DELETE = new Color(220, 38, 38);
    private static final Color BTN_NEUTRAL = new Color(71, 85, 105);
    private static final Color BTN_FILE = new Color(15, 118, 110);

    public MainFrame() {
        setTitle("Quản Lý Cặp Sách");
        setSize(1120, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(BG_MAIN);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(root);

        initFormPanel();   // Gồm form nhập + nút Thêm/Sửa/Xóa/Làm mới form ở đáy panel
        initCenterPanel(); // Gồm JTable + nút Lưu/Mở tệp ở đáy bảng

        chuyenPanelLoai();
    }

    private void initFormPanel() {
        JPanel pnlTop = new JPanel(new BorderLayout(12, 6));
        pnlTop.setBackground(BG_CARD);
        pnlTop.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createTitledBorder("Thông tin Cặp Sách")));

        // Phần thuộc tính chung (bên trái)
        JPanel pnlChung = new JPanel(new GridLayout(6, 2, 8, 8));
        pnlChung.setBackground(BG_CARD);
        pnlChung.setBorder(new EmptyBorder(6, 8, 6, 8));

        cbLoai = new JComboBox<>(new String[]{"BaloDuLich", "CapDeoCheo"});
        cbLoai.setBackground(Color.WHITE);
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
        pnlThuocTinhRieng.setBackground(BG_CARD);
        pnlThuocTinhRieng.setBorder(new EmptyBorder(6, 8, 6, 8));

        // Card 1: BaloDuLich
        JPanel pnlBalo = new JPanel(new GridLayout(5, 2, 8, 8));
        pnlBalo.setBackground(BG_CARD);
        txtKieuQuai = new JTextField();
        chkDaiNguc = new JCheckBox("Có đai ngực");
        chkDaiNguc.setBackground(BG_CARD);
        txtSoKhoaKeo = new JTextField();
        chkNganLaptop = new JCheckBox("Có ngăn laptop");
        chkNganLaptop.setBackground(BG_CARD);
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
        JPanel pnlDeoCheo = new JPanel(new GridLayout(6, 2, 8, 8));
        pnlDeoCheo.setBackground(BG_CARD);
        txtKieuDay = new JTextField();
        txtDoDaiDay = new JTextField();
        txtKieuNapCap = new JTextField();
        chkDemVai = new JCheckBox("Có đệm vai");
        chkDemVai.setBackground(BG_CARD);
        txtLoaiKhoaNap = new JTextField();
        chkChongTrom = new JCheckBox("Có ngăn chống trộm");
        chkChongTrom.setBackground(BG_CARD);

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

        // Thanh nút CRUD nằm dưới cùng panel Thông tin Cặp Sách
        JPanel pnlCrudBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        pnlCrudBar.setBackground(new Color(238, 242, 247));
        pnlCrudBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        JButton btnThem = taoNutMau("Thêm", BTN_ADD);
        JButton btnSua = taoNutMau("Sửa", BTN_EDIT);
        JButton btnXoa = taoNutMau("Xóa", BTN_DELETE);
        JButton btnLamMoi = taoNutMau("Làm mới form", BTN_NEUTRAL);

        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnLamMoi.addActionListener(e -> xoaTrangForm());

        pnlCrudBar.add(btnThem);
        pnlCrudBar.add(btnSua);
        pnlCrudBar.add(btnXoa);
        pnlCrudBar.add(btnLamMoi);

        pnlTop.add(pnlChung, BorderLayout.CENTER);
        pnlTop.add(pnlThuocTinhRieng, BorderLayout.EAST);
        pnlThuocTinhRieng.setPreferredSize(new Dimension(440, 195));
        pnlTop.add(pnlCrudBar, BorderLayout.SOUTH);

        add(pnlTop, BorderLayout.NORTH);
    }

    private void initCenterPanel() {
        JPanel pnlCenter = new JPanel(new BorderLayout(0, 8));
        pnlCenter.setBackground(BG_CARD);
        pnlCenter.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createTitledBorder("Danh sách Cặp Sách")));

        // Bảng hiển thị
        String[] columns = {
                "STT", "Loại", "Thương hiệu", "Màu sắc", "Chất liệu", "Dung tích", "Số ngăn",
                "Kiểu quai", "Đai ngực", "Số khóa kéo", "Ngăn laptop", "Laptop tối đa",
                "Kiểu dây", "Độ dài dây (cm)", "Kiểu nắp cặp", "Đệm vai", "Loại khóa nắp", "Chống trộm"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setBackground(new Color(226, 232, 240));
        table.getTableHeader().setReorderingAllowed(false);

        int[] widths = {50, 95, 110, 85, 110, 75, 65, 110, 80, 90, 90, 95, 100, 110, 115, 75, 100, 90};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        javax.swing.table.DefaultTableCellRenderer cellRenderer = new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                String text = value == null ? "" : value.toString();

                boolean isCenter = (column == 0 || column == 5 || column == 6
                        || column == 8 || column == 9 || column == 10 || column == 11
                        || column == 13 || column == 15 || column == 17);
                setHorizontalAlignment(isCenter ? SwingConstants.CENTER : SwingConstants.LEFT);

                if (!isSelected) {
                    if ("—".equals(text)) {
                        c.setBackground(new Color(248, 250, 252));
                        c.setForeground(new Color(148, 163, 184));
                    } else {
                        String loai = String.valueOf(tbl.getValueAt(row, 1));
                        if ("BaloDuLich".equals(loai)) {
                            c.setBackground(new Color(239, 246, 255));
                        } else if ("CapDeoCheo".equals(loai)) {
                            c.setBackground(new Color(254, 252, 232));
                        } else {
                            c.setBackground(Color.WHITE);
                        }
                        c.setForeground(new Color(30, 41, 59));
                    }
                }
                return c;
            }
        };
        for (int i = 0; i < columns.length; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0 && row < ql.getDanhSach().size()) {
                    doDuLieuLenForm(ql.getDanhSach().get(row));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Thanh nút Lưu / Mở tệp nằm dưới cùng bảng danh sách
        JPanel pnlFileBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        pnlFileBar.setBackground(new Color(238, 242, 247));
        pnlFileBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        JButton btnLuuDat = taoNutMau("Lưu file(.dat)", BTN_FILE);
        JButton btnLuuTxt = taoNutMau("Lưu file(.txt)", BTN_FILE);
        JButton btnMoFile = taoNutMau("Mở tệp", BTN_NEUTRAL);

        btnLuuDat.addActionListener(e -> xuLyLuuFile(true));
        btnLuuTxt.addActionListener(e -> xuLyLuuFile(false));
        btnMoFile.addActionListener(e -> xuLyMoFile());

        pnlFileBar.add(btnLuuDat);
        pnlFileBar.add(btnLuuTxt);
        pnlFileBar.add(btnMoFile);

        pnlCenter.add(scrollPane, BorderLayout.CENTER);
        pnlCenter.add(pnlFileBar, BorderLayout.SOUTH);

        add(pnlCenter, BorderLayout.CENTER);
    }

    private JButton taoNutMau(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 32));
        return btn;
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
            JOptionPane.showMessageDialog(this, "Thêm thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xuLySua() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để sửa.","Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            CapSach item = layDoiTuongTuForm();
            ql.suaDS(row, item);
            capNhatBang();
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException | IndexOutOfBoundsException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi cập nhật", JOptionPane.ERROR_MESSAGE);
        }
    }

    // private void xuLyXoa() {
    //     int row = table.getSelectedRow();
    //     if (row < 0) {
    //         JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để xóa.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    //         return;
    //     }
    //     int confirm = JOptionPane.showConfirmDialog(this,
    //             "Bạn có chắc muốn xóa dòng " + (row + 1) + "?", "Xác nhận xóa",
    //             JOptionPane.YES_NO_OPTION);
    //     if (confirm == JOptionPane.YES_OPTION) {
    //         ql.xoaDS(row);
    //         capNhatBang();
    //         xoaTrangForm();
    //     }
    // }

    private void xuLyXoa() {
    int row = table.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn 1 dòng trên bảng để xóa.",
                "Thông báo", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Object[] options = {"Xóa", "Hủy"};
    int confirm = JOptionPane.showOptionDialog(
            this,
            "Bạn có chắc muốn xóa dòng " + (row + 1) + "?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[1] // Mặc định chọn "Hủy" để tránh bấm nhầm
    );

    if (confirm == 0) { // 0 tương ứng với "Xóa"
        ql.xoaDS(row);
        capNhatBang();
        xoaTrangForm();
        JOptionPane.showMessageDialog(this, "Đã xóa dòng " + (row + 1) + ".",
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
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
                JOptionPane.showMessageDialog(this, "Đã lưu tệp:\n" + path, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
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
                JOptionPane.showMessageDialog(this, "Tải thành công " + ql.getDanhSach().size() + " phần tử.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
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
            if (item instanceof BaloDuLich b) {
                tableModel.addRow(new Object[]{
                    i + 1,
                    "BaloDuLich",
                    b.getThuongHieu(),
                    b.getMauSac(),
                    b.getChatLieu(),
                    b.kiemTraDungTich(),
                    b.getSoNgan(),
                    b.getKieuQuai(),
                    b.isCoDaiNguc() ? "Có" : "Không",
                    b.getSoKhoaKeo(),
                    b.isCoNganLaptop() ? "Có" : "Không",
                    b.isCoNganLaptop() ? b.getKichThuocLaptopToiDa() + "\"" : "—",
                    "—", "—", "—", "—", "—", "—"
                });
            } else if (item instanceof CapDeoCheo c) {
                tableModel.addRow(new Object[]{
                    i + 1,
                    "CapDeoCheo",
                    c.getThuongHieu(),
                    c.getMauSac(),
                    c.getChatLieu(),
                    c.kiemTraDungTich(),
                    c.getSoNgan(),
                    "—", "—", "—", "—", "—",
                    c.getKieuDay(),
                    c.getDoDaiDay(),
                    c.getKieuNapCap(),
                    c.isCoDemVai() ? "Có" : "Không",
                    c.getLoaiKhoaNap(),
                    c.isCoNganChongTrom() ? "Có" : "Không"
                });
            }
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