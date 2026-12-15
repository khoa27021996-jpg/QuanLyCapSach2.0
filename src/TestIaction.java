import java.io.IOException;

public class TestIaction {
    public static void main(String[] args) {
        Object raw = null;
        String filePath = "D:\\ProjectJava\\QuanLyCapSach\\balo_test.dat";
        CapSach cap = new BaloDuLich("Den", "Poly", 3.5, 3, "Thuong hieu", "Quai", true, 3, true, 3);
        try {
            raw = cap.loadBinary(filePath);
        } catch (ClassNotFoundException e) {
            System.out.println("Ko tim thay lop: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Loi i/o: " + e.getMessage());
        }
        if (raw instanceof BaloDuLich balo) {
            System.out.println("Thuong hieu: " + balo.getThuongHieu());
        }
    }
}
