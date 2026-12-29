import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;

public abstract class CapSach implements IAction, Serializable{
    private static final long serialVersionUID = 1L;
    private Integer id;
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    private String mauSac;
    private String chatLieu;
    private double dungTich;
    private int soNgan;
    private String thuongHieu;
    

    private boolean dangMo;
    protected void setDangMo(boolean dangMo) {
        this.dangMo = dangMo;
    }

    

    public CapSach() {
        this.dangMo = false;
    }

    public CapSach(String mauSac, String chatLieu, double dungTich, int soNgan, String thuongHieu) {
        setMauSac(mauSac);
        setChatLieu(chatLieu);
        setDungTich(dungTich);
        setSoNgan(soNgan);
        setThuongHieu(thuongHieu);
        this.dangMo = false;
    }

    // Getter va Setter co kiem tra ngoai le
    public String getMauSac() {
        return mauSac;
    }

    public void setMauSac(String mauSac) {
        if (mauSac == null || mauSac.trim().isEmpty()) {
            throw new IllegalArgumentException("Mau sac khong duoc de trong.");
        }
        this.mauSac = mauSac;
    }

    public String getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(String chatLieu) {
        if (chatLieu == null || chatLieu.trim().isEmpty()) {
            throw new IllegalArgumentException("Chat lieu khong duoc de trong.");
        }
        this.chatLieu = chatLieu;
    }

    public double getDungTich() {
        return dungTich;
    }

    public void setDungTich(double dungTich) {
        if (dungTich <= 0) {
            throw new IllegalArgumentException("Dung tich phai lon hon 0.");
        }
        this.dungTich = dungTich;
    }

    public int getSoNgan() {
        return soNgan;
    }

    public void setSoNgan(int soNgan) {
        if (soNgan <= 0) {
            throw new IllegalArgumentException("So ngan phai lon hon 0.");
        }
        this.soNgan = soNgan;
    }

    public String getThuongHieu() {
        return thuongHieu;
    }

    public void setThuongHieu(String thuongHieu) {
        if (thuongHieu == null || thuongHieu.trim().isEmpty()) {
            throw new IllegalArgumentException("Thuong hieu khong duoc de trong.");
        }
        this.thuongHieu = thuongHieu;
    }

    // Cai dat phuong thuc tu IAction
    @Override
    public void mo() {
        if (this.dangMo) {
            throw new IllegalStateException("Cap sach dang o trang thai mo.");
        }
        this.dangMo = true;
        System.out.println("Da mo cap sach.");
    }

    @Override
    public void dong() {
        if (!this.dangMo) {
            throw new IllegalStateException("Cap sach dang o trang thai dong.");
        }
        this.dangMo = false;
        System.out.println("Da dong cap sach.");
    }

    @Override
    public void veSinh() {
        System.out.println("Dang ve sinh cap sach chat lieu " + this.chatLieu + ".");
    }

    // Phuong thuc truu tuong de cac lop con hien thuc
    public abstract double kiemTraDungTich();

    public abstract String toTextLine();

    private void kiemTraDuongDan(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Duong dan file khong duoc de trong.");
        }
    }

    @Override
    public void saveBinary(String filePath) throws IOException {
        kiemTraDuongDan(filePath);
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(filePath.trim())))) {
            oos.writeObject(this);
        }
    }

    @Override
    public Object loadBinary(String filePath) throws IOException, ClassNotFoundException {
        kiemTraDuongDan(filePath);
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(filePath.trim())))) {
            return ois.readObject();
        }
    }

    @Override
    public void saveText(String filePath) throws IOException {
        kiemTraDuongDan(filePath);
        try (PrintWriter pw = new PrintWriter(
                new BufferedWriter(new FileWriter(filePath.trim())))) {
            pw.println(toTextLine());
        }
    }

    @Override
    public String loadText(String filePath) throws IOException {
        kiemTraDuongDan(filePath);
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath.trim()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (sb.length() > 0) {
                    sb.append(System.lineSeparator());
                }
                sb.append(line);
            }
        }
        return sb.toString();
    }
}