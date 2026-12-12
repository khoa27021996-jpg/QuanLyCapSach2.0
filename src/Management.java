import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Management implements IManagement {
    private final List<CapSach> danhSach = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public List<CapSach> getDanhSach() {
        return danhSach;
    }

    @Override
    public void nhapDS() {
        danhSach.clear();
        System.out.print("Nhap so luong cap sach: ");
        int n = Integer.parseInt(scanner.nextLine().trim());
        if (n < 0) {
            throw new IllegalArgumentException("So luong khong duoc am.");
        }
        for (int i = 0; i < n; i++) {
            System.out.println("--- Nhap phan tu thu " + (i + 1) + " ---");
            CapSach item = nhapMotCapSach();
            danhSach.add(item);
        }
    }

    @Override
    public List<CapSach> taiDS(String filePath) throws IOException, ClassNotFoundException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Duong dan file khong duoc de trong.");
        }
        String lowerPath = filePath.trim().toLowerCase();
        if (lowerPath.endsWith(".txt") || lowerPath.endsWith(".csv")) {
            return docDSVanBan(filePath.trim());
        }
        return docDS(filePath.trim());
    }

    @Override
    public void inDS() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            CapSach item = danhSach.get(i);
            System.out.println("[" + i + "] " + item.getClass().getSimpleName()
                    + " | Thuong hieu: " + item.getThuongHieu()
                    + " | Mau: " + item.getMauSac()
                    + " | Chat lieu: " + item.getChatLieu()
                    + " | Dung tich: " + item.kiemTraDungTich() + "L"
                    + " | So ngan: " + item.getSoNgan());
        }
    }

    @Override
    public void themDS(CapSach item) {
        if (item == null) {
            throw new IllegalArgumentException("Doi tuong them vao khong duoc null.");
        }
        danhSach.add(item);
    }

    @Override
    public boolean xoaDS(int index) {
        if (index < 0 || index >= danhSach.size()) {
            throw new IndexOutOfBoundsException("Chi so xoa khong hop le: " + index);
        }
        danhSach.remove(index);
        return true;
    }

    @Override
    public boolean suaDS(int index, CapSach newItem) {
        if (index < 0 || index >= danhSach.size()) {
            throw new IndexOutOfBoundsException("Chi so sua khong hop le: " + index);
        }
        if (newItem == null) {
            throw new IllegalArgumentException("Doi tuong cap nhat khong duoc null.");
        }
        danhSach.set(index, newItem);
        return true;
    }

    @Override
    public void ghiDS(String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(filePath)))) {
            oos.writeObject(new ArrayList<>(danhSach));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<CapSach> docDS(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(filePath)))) {
            List<CapSach> loaded = (List<CapSach>) ois.readObject();
            danhSach.clear();
            danhSach.addAll(loaded);
            return danhSach;
        }
    }

    // Ghi va doc file van ban cho danh sach
    public void ghiDSVanBan(String filePath) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            for (CapSach item : danhSach) {
                if (item instanceof BaloDuLich b) {
                    pw.println(String.join(";",
                            "BALO",
                            b.getMauSac(), b.getChatLieu(),
                            String.valueOf(b.getDungTich()), String.valueOf(b.getSoNgan()),
                            b.getThuongHieu(), b.getKieuQuai(),
                            String.valueOf(b.isCoDaiNguc()), String.valueOf(b.getSoKhoaKeo()),
                            String.valueOf(b.isCoNganLaptop()), String.valueOf(b.getKichThuocLaptopToiDa())));
                } else if (item instanceof CapDeoCheo c) {
                    pw.println(String.join(";",
                            "CAP_CHEO",
                            c.getMauSac(), c.getChatLieu(),
                            String.valueOf(c.getDungTich()), String.valueOf(c.getSoNgan()),
                            c.getThuongHieu(), c.getKieuDay(), String.valueOf(c.getDoDaiDay()),
                            c.getKieuNapCap(), String.valueOf(c.isCoDemVai()),
                            c.getLoaiKhoaNap(), String.valueOf(c.isCoNganChongTrom())));
                }
            }
        }
    }

    public List<CapSach> docDSVanBan(String filePath) throws IOException {
        List<CapSach> loaded = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] parts = line.split(";");
                String loai = parts[0].trim();
                if ("BALO".equals(loai)) {
                    loaded.add(new BaloDuLich(
                            parts[1], parts[2],
                            Double.parseDouble(parts[3]), Integer.parseInt(parts[4]),
                            parts[5], parts[6], Boolean.parseBoolean(parts[7]),
                            Integer.parseInt(parts[8]), Boolean.parseBoolean(parts[9]),
                            Double.parseDouble(parts[10])));
                } else if ("CAP_CHEO".equals(loai)) {
                    loaded.add(new CapDeoCheo(
                            parts[1], parts[2],
                            Double.parseDouble(parts[3]), Integer.parseInt(parts[4]),
                            parts[5], parts[6], Integer.parseInt(parts[7]),
                            parts[8], Boolean.parseBoolean(parts[9]),
                            parts[10], Boolean.parseBoolean(parts[11])));
                } else {
                    throw new IllegalArgumentException("Loai khong hop le: " + loai);
                }
            }
        }
        danhSach.clear();
        danhSach.addAll(loaded);
        return danhSach;
    }

    private CapSach nhapMotCapSach() {
        System.out.print("Chon loai (1: BaloDuLich, 2: CapDeoCheo): ");
        int loai = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Mau sac: ");
        String mauSac = scanner.nextLine();
        System.out.print("Chat lieu: ");
        String chatLieu = scanner.nextLine();
        System.out.print("Dung tich: ");
        double dungTich = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("So ngan: ");
        int soNgan = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Thuong hieu: ");
        String thuongHieu = scanner.nextLine();

        if (loai == 1) {
            System.out.print("Kieu quai: ");
            String kieuQuai = scanner.nextLine();
            System.out.print("Co dai nguc (true/false): ");
            boolean coDaiNguc = Boolean.parseBoolean(scanner.nextLine().trim());
            System.out.print("So khoa keo: ");
            int soKhoaKeo = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Co ngan laptop (true/false): ");
            boolean coNganLaptop = Boolean.parseBoolean(scanner.nextLine().trim());
            System.out.print("Kich thuoc laptop toi da: ");
            double maxLaptop = Double.parseDouble(scanner.nextLine().trim());
            return new BaloDuLich(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuQuai, coDaiNguc, soKhoaKeo, coNganLaptop, maxLaptop);
        } else if (loai == 2) {
            System.out.print("Kieu day: ");
            String kieuDay = scanner.nextLine();
            System.out.print("Do dai day: ");
            int doDaiDay = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Kieu nap cap: ");
            String kieuNapCap = scanner.nextLine();
            System.out.print("Co dem vai (true/false): ");
            boolean coDemVai = Boolean.parseBoolean(scanner.nextLine().trim());
            System.out.print("Loai khoa nap: ");
            String loaiKhoaNap = scanner.nextLine();
            System.out.print("Co ngan chong trom (true/false): ");
            boolean coNganChongTrom = Boolean.parseBoolean(scanner.nextLine().trim());
            return new CapDeoCheo(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuDay, doDaiDay, kieuNapCap, coDemVai, loaiKhoaNap, coNganChongTrom);
        } else {
            throw new IllegalArgumentException("Loai khong hop le.");
        }
    }
}