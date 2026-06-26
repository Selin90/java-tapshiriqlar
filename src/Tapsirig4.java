public class Tapsirig4 {
    public static void main(String[] args) {
        int a = 15, b = 40;

        System.out.print("Əvvəl: a=" + a + ", b=" + b);

        int temp = a;   // temp = 15
        a = b;          // a = 40. b-dakı dəyər keçdi a-ya
        b = temp;       // b = 15. temp-dəki dəyər keçdi b-yə

        System.out.print( " Sonra: a=" + a + ", b=" + b);
    }
}