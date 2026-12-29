import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CapSachDAO {

public List<MainFrame.CapSachRecord> layTatCaKemId() throws SQLException {
        String sql = """
            SELECT c.id, c.loai, c.thuong_hieu, c.mau_sac, c.chat_lieu, c.dung_tich, c.so_ngan,
                   b.kieu_quai, b.co_dai_nguc, b.so_khoa_keo, b.co_ngan_laptop, b.kich_thuoc_laptop_toi_da,
                   d.kieu_day, d.do_dai_day, d.kieu_nap_cap, d.co_dem_vai, d.loai_khoa_nap, d.co_ngan_chong_trom
            FROM cap_sach c
            LEFT JOIN balo_du_lich b ON c.id = b.cap_sach_id
            LEFT JOIN cap_deo_cheo d ON c.id = d.cap_sach_id
            ORDER BY c.id ASC
            """;

        List<MainFrame.CapSachRecord> ds = new ArrayList<>();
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
                if ("BALO".equals(loai)) {
                    item = new BaloDuLich(
                            mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                            rs.getString("kieu_quai"),
                            rs.getBoolean("co_dai_nguc"),
                            rs.getInt("so_khoa_keo"),
                            rs.getBoolean("co_ngan_laptop"),
                            rs.getDouble("kich_thuoc_laptop_toi_da")
                    );
                } else if ("DEOCHEO".equals(loai)) {
                    item = new CapDeoCheo(
                            mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                            rs.getString("kieu_day"),
                            rs.getInt("do_dai_day"),
                            rs.getString("kieu_nap_cap"),
                            rs.getBoolean("co_dem_vai"),
                            rs.getString("loai_khoa_nap"),
                            rs.getBoolean("co_ngan_chong_trom")
                    );
                }

                if (item != null) {
                    ds.add(new MainFrame.CapSachRecord(id, item));
                }
            }
        }
        return ds;
    }

    public void suaTheoId(int id, CapSach item) throws SQLException {
        String sqlUpdateCha = """
            UPDATE cap_sach
            SET loai = ?, thuong_hieu = ?, mau_sac = ?, chat_lieu = ?, dung_tich = ?, so_ngan = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                boolean isBalo = item instanceof BaloDuLich;
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdateCha)) {
                    ps.setString(1, isBalo ? "BALO" : "DEOCHEO");
                    ps.setString(2, item.getThuongHieu());
                    ps.setString(3, item.getMauSac());
                    ps.setString(4, item.getChatLieu());
                    ps.setDouble(5, item.kiemTraDungTich());
                    ps.setInt(6, item.getSoNgan());
                    ps.setInt(7, id);
                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Không tìm thấy bản ghi id = " + id);
                    }
                }

                if (item instanceof BaloDuLich b) {
                    try (PreparedStatement del = conn.prepareStatement(
                            "DELETE FROM cap_deo_cheo WHERE cap_sach_id = ?")) {
                        del.setInt(1, id);
                        del.executeUpdate();
                    }

                    String sqlBalo = """
                        INSERT INTO balo_du_lich(
                            cap_sach_id, kieu_quai, co_dai_nguc, so_khoa_keo, co_ngan_laptop, kich_thuoc_laptop_toi_da
                        ) VALUES (?, ?, ?, ?, ?, ?)
                        ON DUPLICATE KEY UPDATE
                            kieu_quai = VALUES(kieu_quai),
                            co_dai_nguc = VALUES(co_dai_nguc),
                            so_khoa_keo = VALUES(so_khoa_keo),
                            co_ngan_laptop = VALUES(co_ngan_laptop),
                            kich_thuoc_laptop_toi_da = VALUES(kich_thuoc_laptop_toi_da)
                        """;
                    try (PreparedStatement psB = conn.prepareStatement(sqlBalo)) {
                        psB.setInt(1, id);
                        psB.setString(2, b.getKieuQuai());
                        psB.setBoolean(3, b.isCoDaiNguc());
                        psB.setInt(4, b.getSoKhoaKeo());
                        psB.setBoolean(5, b.isCoNganLaptop());
                        psB.setDouble(6, b.getKichThuocLaptopToiDa());
                        psB.executeUpdate();
                    }
                } else if (item instanceof CapDeoCheo c) {
                    try (PreparedStatement del = conn.prepareStatement(
                            "DELETE FROM balo_du_lich WHERE cap_sach_id = ?")) {
                        del.setInt(1, id);
                        del.executeUpdate();
                    }

                    String sqlDeo = """
                        INSERT INTO cap_deo_cheo(
                            cap_sach_id, kieu_day, do_dai_day, kieu_nap_cap, co_dem_vai, loai_khoa_nap, co_ngan_chong_trom
                        ) VALUES (?, ?, ?, ?, ?, ?, ?)
                        ON DUPLICATE KEY UPDATE
                            kieu_day = VALUES(kieu_day),
                            do_dai_day = VALUES(do_dai_day),
                            kieu_nap_cap = VALUES(kieu_nap_cap),
                            co_dem_vai = VALUES(co_dem_vai),
                            loai_khoa_nap = VALUES(loai_khoa_nap),
                            co_ngan_chong_trom = VALUES(co_ngan_chong_trom)
                        """;
                    try (PreparedStatement psD = conn.prepareStatement(sqlDeo)) {
                        psD.setInt(1, id);
                        psD.setString(2, c.getKieuDay());
                        psD.setInt(3, c.getDoDaiDay());
                        psD.setString(4, c.getKieuNapCap());
                        psD.setBoolean(5, c.isCoDemVai());
                        psD.setString(6, c.getLoaiKhoaNap());
                        psD.setBoolean(7, c.isCoNganChongTrom());
                        psD.executeUpdate();
                    }
                } else {
                    throw new SQLException("Loại đối tượng CapSach không được hỗ trợ.");
                }

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public int them(CapSach item) throws SQLException {
        String sqlCha = """
            INSERT INTO cap_sach(loai, thuong_hieu, mau_sac, chat_lieu, dung_tich, so_ngan)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psCha = conn.prepareStatement(sqlCha, Statement.RETURN_GENERATED_KEYS)) {
                boolean isBalo = item instanceof BaloDuLich;
                psCha.setString(1, isBalo ? "BALO" : "DEOCHEO");//gan gia tri kieu chuoi vao cau lenh sql tai vi tri 1
                psCha.setString(2, item.getThuongHieu());
                psCha.setString(3, item.getMauSac());
                psCha.setString(4, item.getChatLieu());
                psCha.setDouble(5, item.kiemTraDungTich());
                psCha.setInt(6, item.getSoNgan());
                psCha.executeUpdate();

                int newId;
                try (ResultSet keys = psCha.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Không lấy được id vừa tạo.");
                    newId = keys.getInt(1);
                }

                if (item instanceof BaloDuLich b) {
                    String sqlBalo = """
                        INSERT INTO balo_du_lich(cap_sach_id, kieu_quai, co_dai_nguc, so_khoa_keo, co_ngan_laptop, kich_thuoc_laptop_toi_da)
                        VALUES (?, ?, ?, ?, ?, ?)
                        """;
                    try (PreparedStatement psB = conn.prepareStatement(sqlBalo)) {
                        psB.setInt(1, newId);
                        psB.setString(2, b.getKieuQuai());
                        psB.setBoolean(3, b.isCoDaiNguc());
                        psB.setInt(4, b.getSoKhoaKeo());
                        psB.setBoolean(5, b.isCoNganLaptop());
                        psB.setDouble(6, b.getKichThuocLaptopToiDa());
                        psB.executeUpdate();
                    }
                } else if (item instanceof CapDeoCheo c) {
                    String sqlDeo = """
                        INSERT INTO cap_deo_cheo(cap_sach_id, kieu_day, do_dai_day, kieu_nap_cap, co_dem_vai, loai_khoa_nap, co_ngan_chong_trom)
                        VALUES (?, ?, ?, ?, ?, ?, ?)
                        """;
                    try (PreparedStatement psD = conn.prepareStatement(sqlDeo)) {
                        psD.setInt(1, newId);
                        psD.setString(2, c.getKieuDay());
                        psD.setInt(3, c.getDoDaiDay());
                        psD.setString(4, c.getKieuNapCap());
                        psD.setBoolean(5, c.isCoDemVai());
                        psD.setString(6, c.getLoaiKhoaNap());
                        psD.setBoolean(7, c.isCoNganChongTrom());
                        psD.executeUpdate();
                    }
                }

                conn.commit();
                return newId;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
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
}