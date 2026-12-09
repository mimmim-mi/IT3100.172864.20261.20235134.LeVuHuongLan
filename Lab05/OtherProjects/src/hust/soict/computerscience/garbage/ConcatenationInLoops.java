package hust.soict.computerscience.garbage;

public class ConcatenationInLoops {
    public static void main(String[] args) {
        int n = 100000;
        long start, end;

        // Using String
        start = System.currentTimeMillis();

        String str = "";
        for (int i = 0; i < n; i++) {
            str += "a";
        }

        end = System.currentTimeMillis();
        System.out.println("String: " + (end - start) + " ms");

        // Using StringBuffer
        start = System.currentTimeMillis();

        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < n; i++) {
            buffer.append("a");
        }

        end = System.currentTimeMillis();
        System.out.println("StringBuffer: " + (end - start) + " ms");

        // Using StringBuilder
        start = System.currentTimeMillis();

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            builder.append("a");
        }

        end = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (end - start) + " ms");
    }
}
