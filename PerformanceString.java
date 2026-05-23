package Ex2;

public class PerformanceString {
    public static void main(String[] args) {
        long startTime;
        long endTime;

        String str = "Hello";
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 50000; i++) {
            str+= "World";
        }

        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " +(endTime-startTime)+ " ms");

        StringBuilder sb = new StringBuilder("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 50000; i++) {
            sb.append("World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " +(endTime - startTime)+ " ms");

        StringBuffer sbf = new StringBuffer("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 50000; i++) {
            sbf.append("World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện StringBuffer: " +(endTime - startTime)+ " ms");
    }
}
