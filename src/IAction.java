import java.io.IOException;
import java.io.Serializable;

public interface IAction {
    public void mo();
    public void dong();
    public void veSinh();
// Ghi va doc file (ho tro ca nhi phan va van ban)
    void saveBinary(String filePath) throws IOException;
    Object loadBinary(String filePath) throws IOException, ClassNotFoundException;

    void saveText(String filePath) throws IOException;
    String loadText(String filePath) throws IOException;
}
