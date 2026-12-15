import java.io.Serializable;
public class CapDeoCheo extends CapSach {
    public String kieuDay;
    public int doDaiDay;
    public String kieuNapCap;
    public boolean coDemVai;
    public String loaiKhoaNap;
    public boolean coNganChongTrom;
    private boolean daGanDemVai;

    // Constructor
    public CapDeoCheo() {
        super();
        this.daGanDemVai = true;
    }

    public CapDeoCheo(String mauSac, String chatLieu, double dungTich, int soNgan, String thuongHieu, String kieuDay,
            int doDaiDay, String kieuNapCap, boolean coDemVai, String loaiKhoaNap, boolean coNganChongTrom) {
        super(mauSac, chatLieu, dungTich, soNgan, thuongHieu);
        this.kieuDay = kieuDay;
        this.doDaiDay = doDaiDay;
        this.kieuNapCap = kieuNapCap;
        this.coDemVai = coDemVai;
        this.loaiKhoaNap = loaiKhoaNap;
        this.coNganChongTrom = coNganChongTrom;
        this.daGanDemVai = coDemVai;
    }

    // Getter va Setter
    public String getKieuDay() {
        return kieuDay;
    }

    public void setKieuDay(String kieuDay) {
        if (kieuDay == null || kieuDay.trim().isEmpty()) {
            throw new IllegalArgumentException("Kieu day khong duoc de trong.");
        }
        this.kieuDay = kieuDay;
    }

    public int getDoDaiDay() {
        return doDaiDay;
    }

    public void setDoDaiDay(int doDaiDay) {
        if (doDaiDay <= 0) {
            throw new IllegalArgumentException("Do dai day phai lon hon 0.");
        }
        this.doDaiDay = doDaiDay;
    }

    public String getKieuNapCap() {
        return kieuNapCap;
    }

    public void setKieuNapCap(String kieuNapCap) {
        if (kieuNapCap == null || kieuNapCap.trim().isEmpty()) {
            throw new IllegalArgumentException("Kieu nap cap khong duoc de trong.");
        }
        this.kieuNapCap = kieuNapCap;
    }

    public boolean isCoDemVai() {
        return coDemVai;
    }

    public void setCoDemVai(boolean coDemVai) {
        this.coDemVai = coDemVai;
        if (!coDemVai) {
            this.daGanDemVai = false;
        }
    }

    public String getLoaiKhoaNap() {
        return loaiKhoaNap;
    }

    public void setLoaiKhoaNap(String loaiKhoaNap) {
        if (loaiKhoaNap == null || loaiKhoaNap.trim().isEmpty()) {
            throw new IllegalArgumentException("Loai khoa nap khong duoc de trong.");
        }
        this.loaiKhoaNap = loaiKhoaNap;
    }

    public boolean isCoNganChongTrom() {
        return coNganChongTrom;
    }

    public void setCoNganChongTrom(boolean coNganChongTrom) {
        this.coNganChongTrom = coNganChongTrom;
    }

    // Ghi de phuong thuc truu tuong
    @Override
    public double kiemTraDungTich() {
        return getDungTich();
    }

    // Phuong thuc nghiep vu
    public void dieuChinhDay(int kichThuoc) {
        if (kichThuoc <= 0) {
            throw new IllegalArgumentException("Do dai day moi phai lon hon 0.");
        }
        this.doDaiDay = kichThuoc;
        System.out.println("Da dieu chinh do dai day thanh: " + this.doDaiDay + "cm");
    }

    public void doiBenDeo() {
        System.out.println("Da doi ben deo cap.");
    }

    public void khoaNapCap() {
        System.out.println("Da khoa nap cap bang " + this.loaiKhoaNap + ".");
    }

    public void thaoDemVai() {
        if (!this.coDemVai) {
            throw new IllegalStateException("Cap deo cheo khong co dem vai.");
        }
        if (!this.daGanDemVai) {
            throw new IllegalStateException("Dem vai da duoc thao truoc do.");
        }
        this.daGanDemVai = false;
        System.out.println("Da thao dem vai.");
    }

    public void dieuChinhDoTreDay(int mucDo) {
        if (mucDo < 0) {
            throw new IllegalArgumentException("Muc do tre day khong duoc am.");
        }
        System.out.println("Da dieu chinh do tre day muc: " + mucDo);
    }

    @Override
    public String toTextLine() {
        return String.join(";",
                "CAP_CHEO",
                getMauSac(),
                getChatLieu(),
                String.valueOf(getDungTich()),
                String.valueOf(getSoNgan()),
                getThuongHieu(),
                getKieuDay(),
                String.valueOf(getDoDaiDay()),
                getKieuNapCap(),
                String.valueOf(isCoDemVai()),
                getLoaiKhoaNap(),
                String.valueOf(isCoNganChongTrom()));
    }
}
