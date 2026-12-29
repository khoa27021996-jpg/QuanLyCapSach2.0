import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableColumn;

import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private static final int COL_STT = 0;
    private static final int COL_ID = 1;
    private static final int COL_EDIT = 8;
    private static final int COL_DELETE = 9;

    private final CapSachDAO dao = new CapSachDAO();
    private final List<CapSach> danhSach = new ArrayList<>();

    private DefaultTableModel tableModel;
    private JTable table;
    private JButton btnThem;
    private JLabel lblSubTitle;

    private static final Color BG_MAIN = new Color(244, 246, 250);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BORDER_COLOR = new Color(208, 215, 222);
    private static final Color TEXT_PRIMARY = new Color(15, 23, 42);
    private static final Color TEXT_SECONDARY = new Color(100, 116, 139);
    private static final Color BTN_ADD = new Color(22, 163, 74);
    private static final Color COLOR_EDIT = new Color(37, 99, 235);
    private static final Color COLOR_DELETE = new Color(220, 38, 38);

    public MainFrame() {
        setTitle("Quản Lý Cặp Sách - CSDL");
        setSize(1080, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(BG_MAIN);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(root);

        root.add(taoHeader(), BorderLayout.NORTH);
        root.add(taoPanelBang(), BorderLayout.CENTER);

        btnThem.addActionListener(e -> onThem());
        taiDuLieuTuCsdl();
    }

    private JPanel taoHeader() {
        JPanel pnlHeader = new JPanel(new BorderLayout(12, 0));
        pnlHeader.setBackground(BG_CARD);
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(10, 14, 10, 14)));

        JPanel pnlTitle = new JPanel();
        pnlTitle.setLayout(new BoxLayout(pnlTitle, BoxLayout.Y_AXIS));
        pnlTitle.setOpaque(false);

        JLabel lblTitle = new JLabel("Quản lý Cặp Sách");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(TEXT_PRIMARY);

        lblSubTitle = new JLabel("Đang tải dữ liệu từ MySQL...");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubTitle.setForeground(TEXT_SECONDARY);

        pnlTitle.add(lblTitle);
        pnlTitle.add(Box.createVerticalStrut(2));
        pnlTitle.add(lblSubTitle);

        btnThem = new JButton("+ Thêm");
        btnThem.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnThem.setBackground(BTN_ADD);
        btnThem.setForeground(Color.WHITE);
        btnThem.setFocusPainted(false);
        btnThem.setOpaque(true);
        btnThem.setBorderPainted(false);
        btnThem.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnThem.setPreferredSize(new Dimension(115, 36));

        JPanel pnlRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        pnlRight.setOpaque(false);
        pnlRight.add(btnThem);

        pnlHeader.add(pnlTitle, BorderLayout.WEST);
        pnlHeader.add(pnlRight, BorderLayout.EAST);
        return pnlHeader;
    }

    private JPanel taoPanelBang() {
        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.setBackground(BG_CARD);
        pnlCenter.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createTitledBorder("Danh sách Cặp Sách")));

        String[] columns = {
                "STT", "ID", "Loại", "Thương hiệu", "Màu sắc", "Chất liệu", "Dung tích", "Số ngăn",
                "Sửa", "Xóa"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == COL_EDIT || column == COL_DELETE;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(40);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(true);
        table.setGridColor(new Color(226, 232, 240));
        table.getTableHeader().setReorderingAllowed(false);

        int[] widths = { 60, 65, 120, 140, 110, 130, 100, 90, 70, 70 };
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(COL_STT).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(COL_ID).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(7).setCellRenderer(centerRenderer);

        table.getColumnModel().getColumn(COL_EDIT).setCellRenderer(new ActionIconRenderer("✎", COLOR_EDIT));
        table.getColumnModel().getColumn(COL_EDIT).setCellEditor(new ActionIconEditor("✎", COLOR_EDIT, true));

        table.getColumnModel().getColumn(COL_DELETE).setCellRenderer(new ActionIconRenderer("🗑", COLOR_DELETE));
        table.getColumnModel().getColumn(COL_DELETE).setCellEditor(new ActionIconEditor("🗑", COLOR_DELETE, false));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        pnlCenter.add(scrollPane, BorderLayout.CENTER);
        TableColumn colId = table.getColumnModel().getColumn(COL_ID);
        colId.setMinWidth(0);
        colId.setMaxWidth(0);
        colId.setPreferredWidth(0);
        return pnlCenter;
    }

    private void taiDuLieuTuCsdl() {
        SwingWorker<List<CapSach>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<CapSach> doInBackground() throws Exception {
                return dao.layTatCa();
            }

            @Override
            protected void done() {
                try {
                    danhSach.clear();
                    danhSach.addAll(get());
                    doDuLieuLenBang();
                } catch (Exception ex) {
                    lblSubTitle.setText("Lỗi kết nối CSDL MySQL");
                    Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                    cause.printStackTrace();
                    String detail = cause.getMessage() != null ? cause.getMessage() : cause.toString();
                    JOptionPane.showMessageDialog(
                            MainFrame.this,
                            "Không thể tải dữ liệu từ MySQL:\n" + detail,
                            "Lỗi kết nối CSDL",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void doDuLieuLenBang() {
        if (table.isEditing()) {
            table.getCellEditor().stopCellEditing();
        }
        tableModel.setRowCount(0);

        for (int i = 0; i < danhSach.size(); i++) {
            CapSach item = danhSach.get(i);
            String loaiHienThi = (item instanceof BaloDuLich) ? "BaloDuLich" : "CapDeoCheo";
            tableModel.addRow(new Object[] {
                    i + 1,
                    item.getId(),
                    loaiHienThi,
                    item.getThuongHieu(),
                    item.getMauSac(),
                    item.getChatLieu(),
                    item.kiemTraDungTich(),
                    item.getSoNgan(),
                    "✎",
                    "🗑"
            });
        }
        lblSubTitle.setText("Tổng cộng " + danhSach.size() + " bản ghi • MySQL");
    }

    private void onThem() {
        CapSachFormDialog dialog = new CapSachFormDialog(this, null);
        dialog.setVisible(true);

        CapSach moi = dialog.getKetQua();
        if (moi == null)
            return;

        try {
            moi.setId(null);
            dao.them(moi);
            danhSach.add(moi);
            doDuLieuLenBang();
            JOptionPane.showMessageDialog(this, "Thêm cặp sách thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Thêm cặp sách thất bại\n" + ex.getMessage(),
                    "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSuaRow(int row) {
        CapSach cu = danhSach.get(row);
        CapSachFormDialog dialog = new CapSachFormDialog(this, cu);
        dialog.setVisible(true);

        CapSach daSua = dialog.getKetQua();
        if (daSua == null)
            return;

        try {
            daSua.setId(cu.getId());
            if (dao.sua(daSua)) {
                danhSach.set(row, daSua);
                doDuLieuLenBang();
                JOptionPane.showMessageDialog(this, "Sửa cặp sách thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật CSDL:\n" + ex.getMessage(),
                    "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onXoaRow(int row) {
        CapSach item = danhSach.get(row);
        Integer id = item.getId();
        if (id == null)
            return;

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xóa cặp sách ?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION)
            return;

        try {
            if (dao.xoaTheoId(id)) {
                danhSach.remove(row);
                doDuLieuLenBang();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi xóa CSDL:\n" + ex.getMessage(),
                    "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static class ActionIconRenderer extends DefaultTableCellRenderer {
        private final String iconText;
        private final Color color;

        ActionIconRenderer(String iconText, Color color) {
            this.iconText = iconText;
            this.color = color;
            setHorizontalAlignment(SwingConstants.CENTER);
            setFont(getFont().deriveFont(Font.PLAIN, 16f));
        }

        @Override
        public Component getTableCellRendererComponent(JTable tbl, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(tbl, iconText, isSelected, hasFocus, row, column);
            setForeground(color);
            setBackground(isSelected ? new Color(239, 246, 255) : Color.WHITE);
            return this;
        }
    }

    private class ActionIconEditor extends AbstractCellEditor implements TableCellEditor {
        private final JButton button;
        private int currentRow = -1;
        private final boolean isEdit;

        ActionIconEditor(String iconText, Color color, boolean isEdit) {
            this.isEdit = isEdit;
            this.button = new JButton(iconText);
            this.button.setForeground(color);
            this.button.setBackground(Color.WHITE);
            this.button.setBorderPainted(false);
            this.button.setFocusPainted(false);
            this.button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            this.button.setFont(this.button.getFont().deriveFont(Font.PLAIN, 16f));

            this.button.addActionListener(e -> {
                int row = currentRow;
                fireEditingStopped();
                if (row >= 0 && row < danhSach.size()) {
                    if (isEdit) {
                        onSuaRow(row);
                    } else {
                        onXoaRow(row);
                    }
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable tbl, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return button.getText();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}