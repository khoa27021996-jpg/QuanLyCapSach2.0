public class Main {
    public static void main(String[] args) {
        // 1. Su dung lop truu tuong va giao dien qua tinh da hinh
        IAction actionBalo = new BaloDuLich(
                "Den", "Polyester", 35.0, 4, "Biti's",
                "Dem vai", true, 6, true, 15.6
        );
        CapSach cap1 = (CapSach) actionBalo;

        try {
            actionBalo.mo();
            System.out.println("Dung tich balo: " + cap1.kiemTraDungTich() + "L");
            ((BaloDuLich) cap1).khoaDaiNguc();
            ((BaloDuLich) cap1).noiRong();
            System.out.println("Tuong thich laptop 15.0\": " + ((BaloDuLich) cap1).kiemTraTuongThichLaptop(15.0));
            actionBalo.veSinh();
            actionBalo.dong();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Loi khi thao tac balo: " + e.getMessage());
        }

        System.out.println("----------------------------------------");

        // 2. Kiem thu CapDeoCheo va bat ngoai le khi thao tac sai trang thai / tham so
        CapDeoCheo capCheo = new CapDeoCheo(
                "Nau", "Da PU", 12.0, 2, "Miti",
                "Day vai", 110, "Nap gap", true, "Khoa nam cham", true
        );

        try {
            capCheo.mo();
            capCheo.dieuChinhDay(120);
            capCheo.khoaNapCap();
            capCheo.thaoDemVai();
            // Co tinh goi thaoDemVai() lan 2 de kiem tra IllegalStateException
            capCheo.thaoDemVai();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Bat duoc ngoai le o CapDeoCheo: " + e.getMessage());
        }

        System.out.println("----------------------------------------");

        // 3. Kiem thu bat ngoai le du lieu dau vao khong hop le
        try {
            BaloDuLich baloLoi = new BaloDuLich(
                    "Xanh", "Vai du", -10.0, 2, "Delune",
                    "Quai thuong", false, 3, false, 0.0
            );
            System.out.println(baloLoi.getMauSac());
        } catch (IllegalArgumentException e) {
            System.out.println("Bat duoc ngoai le khoi tao: " + e.getMessage());
        }
    }
}