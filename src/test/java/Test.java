import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class Test {
    public static void main(String[] args) throws Exception {
        InputStream inputStream = new FileInputStream("D:\\work\\javatest\\test.txt");
        OutputStream outputStream = new FileOutputStream("D:\\work\\javatest\\copy2.txt");
//        int temp = 0;
//        while ((temp = inputStream.read()) != -1){
//            outputStream.write(temp);
//        }
        byte[] bytes = {97,98,99,100,101,102};
        outputStream.write(bytes,2,3);
        outputStream.close();
    }
}