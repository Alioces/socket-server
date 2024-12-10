import java.io.File;
import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        File file = new File("static/index.html");
        System.out.println(file.isFile());
        System.out.println();
    }
}
