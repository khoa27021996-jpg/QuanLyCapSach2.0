import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CapSachDAO {

    public List<CapSach> layTatCa() throws SQLException {
        String sql = """
            SELECT id, loai, thuong_hieu, mau_sac, chat_lieu, dung_tich, so_ngan,
                   kieu_quai, co_dai_nguc, so_khoa_keo, co_ngan_laptop, kich_thuoc_laptop_toi_da,
                   kieu_day, do_dai_day, kieu_nap_cap, co_dem_vai, loai_khoa_nap, co_ngan_chong_trom
            FROM cap_sach
            ORDER BY id ASC
            """;

        List<CapSach> ds = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String loai = rs.getString("loai");
                String thuongHieu = rs.getString("thuong_hieu");
                String mauSac = rs.getString("mau_sac");
                String chatLieu = rs.getString("chat_lieu");
                double dungTich = rs.getDouble("dung_tich");
                int soNgan = rs.getInt("so_ngan");

                CapSach item = null;
                if ("BALO".equalsIgnoreCase(loai)) {
                    double maxLaptop = rs.getObject("kich_thuoc_laptop_toi_da") == null
                            ? 0.0
                            : rs.getDouble("kich_thuoc_laptop_toi_da");
                    item = new BaloDuLich(
                            mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                            rs.getString("kieu_quai"),
                            rs.getBoolean("co_dai_nguc"),
                            rs.getInt("so_khoa_keo"),
                            rs.getBoolean("co_ngan_laptop"),
                            maxLaptop
                    );
                } else if ("DEOCHEO".equalsIgnoreCase(loai)) {
                    int doDaiDay = rs.getObject("do_dai_day") == null
                            ? 1
                            : rs.getInt("do_dai_day");
                    item = new CapDeoCheo(
                            mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                            rs.getString("kieu_day"),
                            doDaiDay,
                            rs.getString("kieu_nap_cap"),
                            rs.getBoolean("co_dem_vai"),
                            rs.getString("loai_khoa_nap"),
                            rs.getBoolean("co_ngan_chong_trom")
                    );
                }

                if (item != null) {
                    item.setId(id);
                    ds.add(item);
                }
            }
        }
        return ds;
    }

    public int them(CapSach item) throws SQLException {
        String sql = """
            INSERT INTO cap_sach (
                loai, thuong_hieu, mau_sac, chat_lieu, dung_tich, so_ngan,
                kieu_quai, co_dai_nguc, so_khoa_keo, co_ngan_laptop, kich_thuoc_laptop_toi_da,
                kieu_day, do_dai_day, kieu_nap_cap, co_dem_vai, loai_khoa_nap, co_ngan_chong_trom
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ganThamSo(ps, item);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);
                    item.setId(newId);
                    return newId;
                }
            }
        }
        throw new SQLException("Không lấy được ID tự sinh sau khi thêm.");
    }

    public boolean sua(CapSach item) throws SQLException {
        if (item.getId() == null) {
            throw new SQLException("Bản ghi chưa có ID trong CSDL.");
        }

        String sql = """
            UPDATE cap_sach SET
                loai = ?, thuong_hieu = ?, mau_sac = ?, chat_lieu = ?, dung_tich = ?, so_ngan = ?,
                kieu_quai = ?, co_dai_nguc = ?, so_khoa_keo = ?, co_ngan_laptop = ?, kich_thuoc_laptop_toi_da = ?,
                kieu_day = ?, do_dai_day = ?, kieu_nap_cap = ?, co_dem_vai = ?, loai_khoa_nap = ?, co_ngan_chong_trom = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ganThamSo(ps, item);
            ps.setInt(18, item.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoaTheoId(int id) throws SQLException {
        String sql = "DELETE FROM cap_sach WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private void ganThamSo(PreparedStatement ps, CapSach item) throws SQLException {
        boolean isBalo = item instanceof BaloDuLich;
        ps.setString(1, isBalo ? "BALO" : "DEOCHEO");
        ps.setString(2, item.getThuongHieu());
        ps.setString(3, item.getMauSac());
        ps.setString(4, item.getChatLieu());
        ps.setDouble(5, item.kiemTraDungTich());
        ps.setInt(6, item.getSoNgan());

        if (item instanceof BaloDuLich b) {
            ps.setString(7, b.getKieuQuai());
            ps.setBoolean(8, b.isCoDaiNguc());
            ps.setInt(9, b.getSoKhoaKeo());
            ps.setBoolean(10, b.isCoNganLaptop());
            ps.setDouble(11, b.getKichThuocLaptopToiDa());

            ps.setNull(12, Types.VARCHAR);
            ps.setNull(13, Types.INTEGER);
            ps.setNull(14, Types.VARCHAR);
            ps.setNull(15, Types.TINYINT);
            ps.setNull(16, Types.VARCHAR);
            ps.setNull(17, Types.TINYINT);
        } else if (item instanceof CapDeoCheo c) {
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.TINYINT);
            ps.setNull(9, Types.INTEGER);
            ps.setNull(10, Types.TINYINT);
            ps.setNull(11, Types.DOUBLE);

            ps.setString(12, c.getKieuDay());
            ps.setInt(13, c.getDoDaiDay());
            ps.setString(14, c.getKieuNapCap());
            ps.setBoolean(15, c.isCoDemVai());
            ps.setString(16, c.getLoaiKhoaNap());
            ps.setBoolean(17, c.isCoNganChongTrom());
        } else {
            throw new SQLException("Loại CapSach không được hỗ trợ.");
        }
    }
}