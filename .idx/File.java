import java.io.FileWriter;

public class File {
    public static void main(String[] args) {
        FileWriter fileWriter = new FileWriter("test.txt");
        fileWriter.write("this is a text file");
    }
    
}
