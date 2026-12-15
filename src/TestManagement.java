import java.io.IOException;
import java.util.List;

public class TestManagement {
    public static void main(String[] args) {
        String path = "management.dat";
        CapSach cap = new BaloDuLich("Den", "Poly", 3.5, 3, "Thuong hieu", "Quai", true, 3, true, 3);
        Management ql = new Management();

        ql.themDS(cap);
        List<CapSach> ds = ql.getDanhSach();
        System.out.println(ds);
        ql.inDS();
        try {
            ql.ghiDS(path);
            System.out.println("Ghi file thanh cong: " + path);
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

}
