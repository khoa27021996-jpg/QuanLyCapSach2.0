import java.io.IOException;
import java.util.Scanner;

public class MainConsole {
    private final Management ql = new Management();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new MainConsole().run();
    }

    public void run() {
        while (true) {
            inMenu();
            int chon = nhapSoNguyen("Chon chuc nang: ");
            switch (chon) {
                case 1 -> xuLyNhapDS();
                case 2 -> ql.inDS();
                case 3 -> xuLyThem();
                case 4 -> xuLySua();
                case 5 -> xuLyXoa();
                case 6 -> xuLyGhiNhiPhan();
                case 7 -> xuLyDocNhiPhan();
                case 8 -> xuLyGhiVanBan();
                case 9 -> xuLyDocVanBan();
                case 10 -> xuLyTaiTuDong();
                case 0 -> {
                    System.out.println("Thoat chuong trinh.");
                    return;
                }
                default -> System.out.println("Lua chon khong hop le.");
            }
        }
    }

    private void inMenu() {
        System.out.println("\n================ QUAN LY CAP SACH ================");
        System.out.println("1. Nhap moi danh sach (nhapDS)");
        System.out.println("2. In danh sach (inDS)");
        System.out.println("3. Them 1 cap sach (themDS)");
        System.out.println("4. Sua cap sach theo chi so (suaDS)");
        System.out.println("5. Xoa cap sach theo chi so (xoaDS)");
        System.out.println("6. Ghi danh sach ra file nhi phan (ghiDS)");
        System.out.println("7. Doc danh sach tu file nhi phan (docDS)");
        System.out.println("8. Ghi danh sach ra file van ban (ghiDSVanBan)");
        System.out.println("9. Doc danh sach tu file van ban (docDSVanBan)");
        System.out.println("10. Tai danh sach tu dong theo duoi file (taiDS)");
        System.out.println("0. Thoat");
        System.out.println("==================================================");
    }

    private void xuLyNhapDS() {
        try {
            ql.nhapDS();
            System.out.println("Nhap danh sach thanh cong (" + ql.getDanhSach().size() + " phan tu).");
        } catch (NumberFormatException e) {
            System.out.println("Loi dinh dang so khi nhap: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu nhap: " + e.getMessage());
        }
    }

    private void xuLyThem() {
        try {
            CapSach item = nhapMotCapSachConsole();
            ql.themDS(item);
            System.out.println("Them thanh cong.");
        } catch (NumberFormatException e) {
            System.out.println("Loi dinh dang so: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Loi them doi tuong: " + e.getMessage());
        }
    }

    private void xuLySua() {
        if (ql.getDanhSach().isEmpty()) {
            System.out.println("Danh sach dang rong, khong the sua.");
            return;
        }
        ql.inDS();
        int index = nhapSoNguyen("Nhap chi so can sua: ");
        try {
            CapSach newItem = nhapMotCapSachConsole();
            ql.suaDS(index, newItem);
            System.out.println("Cap nhat thanh cong.");
        } catch (IndexOutOfBoundsException | IllegalArgumentException e) {
            System.out.println("Loi sua du lieu: " + e.getMessage());
        }
    }

    private void xuLyXoa() {
        if (ql.getDanhSach().isEmpty()) {
            System.out.println("Danh sach dang rong, khong the xoa.");
            return;
        }
        ql.inDS();
        int index = nhapSoNguyen("Nhap chi so can xoa: ");
        try {
            ql.xoaDS(index);
            System.out.println("Xoa thanh cong.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Loi xoa du lieu: " + e.getMessage());
        }
    }

    private void xuLyGhiNhiPhan() {
        String path = nhapChuoi("Nhap duong dan file nhi phan (vd: danhsach.dat): ");
        try {
            ql.ghiDS(path);
            System.out.println("Da ghi file nhi phan: " + path);
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    private void xuLyDocNhiPhan() {
        String path = nhapChuoi("Nhap duong dan file nhi phan (vd: danhsach.dat): ");
        try {
            ql.docDS(path);
            System.out.println("Da doc file nhi phan. So luong: " + ql.getDanhSach().size());
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Loi doc file nhi phan: " + e.getMessage());
        }
    }

    private void xuLyGhiVanBan() {
        String path = nhapChuoi("Nhap duong dan file van ban (vd: danhsach.txt): ");
        try {
            ql.ghiDSVanBan(path);
            System.out.println("Da ghi file van ban: " + path);
        } catch (IOException e) {
            System.out.println("Loi ghi file van ban: " + e.getMessage());
        }
    }

    private void xuLyDocVanBan() {
        String path = nhapChuoi("Nhap duong dan file van ban (vd: danhsach.txt): ");
        try {
            ql.docDSVanBan(path);
            System.out.println("Da doc file van ban. So luong: " + ql.getDanhSach().size());
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Loi doc file van ban: " + e.getMessage());
        }
    }

    private void xuLyTaiTuDong() {
        String path = nhapChuoi("Nhap duong dan file (.txt/.csv hoac file nhi phan): ");
        try {
            ql.taiDS(path);
            System.out.println("Tai du lieu thanh cong. So luong: " + ql.getDanhSach().size());
        } catch (IOException | ClassNotFoundException | IllegalArgumentException e) {
            System.out.println("Loi tai du lieu: " + e.getMessage());
        }
    }

    private CapSach nhapMotCapSachConsole() {
        System.out.println("Chon loai: 1. BaloDuLich | 2. CapDeoCheo");
        int loai = nhapSoNguyen("Loai: ");

        String mauSac = nhapChuoi("Mau sac: ");
        String chatLieu = nhapChuoi("Chat lieu: ");
        double dungTich = nhapSoThuc("Dung tich: ");
        int soNgan = nhapSoNguyen("So ngan: ");
        String thuongHieu = nhapChuoi("Thuong hieu: ");

        if (loai == 1) {
            String kieuQuai = nhapChuoi("Kieu quai: ");
            boolean coDaiNguc = nhapBoolean("Co dai nguc (true/false): ");
            int soKhoaKeo = nhapSoNguyen("So khoa keo: ");
            boolean coNganLaptop = nhapBoolean("Co ngan laptop (true/false): ");
            double maxLaptop = nhapSoThuc("Kich thuoc laptop toi da: ");
            return new BaloDuLich(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuQuai, coDaiNguc, soKhoaKeo, coNganLaptop, maxLaptop);
        } else if (loai == 2) {
            String kieuDay = nhapChuoi("Kieu day: ");
            int doDaiDay = nhapSoNguyen("Do dai day: ");
            String kieuNapCap = nhapChuoi("Kieu nap cap: ");
            boolean coDemVai = nhapBoolean("Co dem vai (true/false): ");
            String loaiKhoaNap = nhapChuoi("Loai khoa nap: ");
            boolean coNganChongTrom = nhapBoolean("Co ngan chong trom (true/false): ");
            return new CapDeoCheo(mauSac, chatLieu, dungTich, soNgan, thuongHieu,
                    kieuDay, doDaiDay, kieuNapCap, coDemVai, loaiKhoaNap, coNganChongTrom);
        } else {
            throw new IllegalArgumentException("Loai khong hop le (chi chon 1 hoac 2).");
        }
    }

    private int nhapSoNguyen(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le.");
            }
        }
    }

    private double nhapSoThuc(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so thuc hop le.");
            }
        }
    }

    private boolean nhapBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("true"))
                return true;
            if (s.equals("false"))
                return false;
            System.out.println("Vui long nhap true hoac false.");
        }
    }

    private String nhapChuoi(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}