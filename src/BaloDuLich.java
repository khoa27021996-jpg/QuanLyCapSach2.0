import java.io.Serializable;
public class BaloDuLich extends CapSach {
    private String kieuQuai;
    private boolean coDaiNguc;
    private int soKhoaKeo;
    private boolean coNganLaptop;
    private double kichThuocLaptopToiDa;

    private boolean daiNgucDaKhoa;

    public BaloDuLich() {
        super();
        this.daiNgucDaKhoa = false;
    }

    public BaloDuLich(String mauSac, String chatLieu, double dungTich, int soNgan, String thuongHieu,
            String kieuQuai, boolean coDaiNguc, int soKhoaKeo,
            boolean coNganLaptop, double kichThuocLaptopToiDa) {
        super(mauSac, chatLieu, dungTich, soNgan, thuongHieu);
        setKieuQuai(kieuQuai);
        setCoDaiNguc(coDaiNguc);
        setSoKhoaKeo(soKhoaKeo);
        setCoNganLaptop(coNganLaptop);
        setKichThuocLaptopToiDa(kichThuocLaptopToiDa);
        this.daiNgucDaKhoa = false;
    }

    // Getter va Setter
    public String getKieuQuai() {
        return kieuQuai;
    }

    public void setKieuQuai(String kieuQuai) {
        if (kieuQuai == null || kieuQuai.trim().isEmpty()) {
            throw new IllegalArgumentException("Kieu quai khong duoc de trong.");
        }
        this.kieuQuai = kieuQuai;
    }

    public boolean isCoDaiNguc() {
        return coDaiNguc;
    }

    public void setCoDaiNguc(boolean coDaiNguc) {
        this.coDaiNguc = coDaiNguc;
    }

    public int getSoKhoaKeo() {
        return soKhoaKeo;
    }

    public void setSoKhoaKeo(int soKhoaKeo) {
        if (soKhoaKeo < 0) {
            throw new IllegalArgumentException("So khoa keo khong duoc am.");
        }
        this.soKhoaKeo = soKhoaKeo;
    }

    public boolean isCoNganLaptop() {
        return coNganLaptop;
    }

    public void setCoNganLaptop(boolean coNganLaptop) {
        this.coNganLaptop = coNganLaptop;
    }

    public double getKichThuocLaptopToiDa() {
        return kichThuocLaptopToiDa;
    }

    public void setKichThuocLaptopToiDa(double kichThuocLaptopToiDa) {
        if (kichThuocLaptopToiDa < 0) {
            throw new IllegalArgumentException("Kich thuoc laptop toi da khong duoc am.");
        }
        this.kichThuocLaptopToiDa = kichThuocLaptopToiDa;
    }

    // Ghi de phuong thuc truu tuong
    @Override
    public double kiemTraDungTich() {
        return getDungTich();
    }

    // Phuong thuc nghiep vu rieng
    public void dieuChinhQuai(int kichThuoc) {
        if (kichThuoc < 0) {
            throw new IllegalArgumentException("Kich thuoc dieu chinh quai khong duoc am.");
        }
        System.out.println("Da dieu chinh quai balo muc: " + kichThuoc);
    }

    public void noiRong() {
        setDungTich(getDungTich() + 5.0);
        System.out.println("Da noi rong balo. Dung tich moi: " + getDungTich() + "L");
    }

    public void khoaDaiNguc() {
        if (!this.coDaiNguc) {
            throw new IllegalStateException("Balo khong co dai nguc de khoa.");
        }
        this.daiNgucDaKhoa = true;
        System.out.println("Da khoa dai nguc.");
    }

    public boolean kiemTraTuongThichLaptop(double kichThuoc) {
        if (kichThuoc <= 0) {
            throw new IllegalArgumentException("Kich thuoc laptop phai lon hon 0.");
        }
        if (!this.coNganLaptop) {
            throw new IllegalStateException("Balo khong co ngan laptop.");
        }
        return kichThuoc <= this.kichThuocLaptopToiDa;
    }

    @Override
    public String toTextLine() {
        return String.join(";",
                "BALO",
                getMauSac(),
                getChatLieu(),
                String.valueOf(getDungTich()),
                String.valueOf(getSoNgan()),
                getThuongHieu(),
                getKieuQuai(),
                String.valueOf(isCoDaiNguc()),
                String.valueOf(getSoKhoaKeo()),
                String.valueOf(isCoNganLaptop()),
                String.valueOf(getKichThuocLaptopToiDa()));
    }
}