package java26320; 

// ... existing code ...

public class J26320 {
    // 只对main方法忽略S106警告
    @SuppressWarnings("squid:S106")
    public static void main(String[] args) {
        System.out.println("hello,world!");
        int a = 10;
        int b = 20;
        int c = a + b;
        System.out.println(c);
        int d=30;
        int e=20;
        System.out.println(d/e);
        float fTemp = 3.1415926f;
        int iTemp = (int) fTemp;
        System.out.println(iTemp);
    }
}

