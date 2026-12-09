package hust.soict.computerscience.garbage;

import java.io.FileInputStream;
import java.io.IOException;

public class NoGarbage {
    public static void main(String[] args) throws IOException {
        String filename = "sample.txt";

        FileInputStream input = new FileInputStream(filename);

        long start = System.currentTimeMillis();

        StringBuffer output = new StringBuffer();
        int c;

        while ((c = input.read()) != -1) {
            output.append((char) c);
        }

        input.close();

        long end = System.currentTimeMillis();

        System.out.println("Length: " + output.length());
        System.out.println("Time: " + (end - start) + " ms");
    }
}
