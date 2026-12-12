import java.io.IOException;
import java.util.List;

public interface IManagement {
    void nhapDS();
    void inDS();
    void themDS(CapSach item);
    boolean xoaDS(int index);
    boolean suaDS(int index, CapSach newItem);
    void ghiDS(String filePath) throws IOException;
    List<CapSach> docDS(String filePath) throws IOException, ClassNotFoundException;
    List<CapSach> taiDS(String filePath) throws IOException, ClassNotFoundException;
}
