public class Tapsirig10 {
    public static void main (String []args){
        int    meblеg = 5000;
        int    faiz   = 15;
        double faizMeblegi = (double)meblеg * faiz / 100.0;

        System.out.println("Faiz məbləği: " + faizMeblegi);
    }
}
//Bu dəyərlərlə (double) və 100.0 yazmasam da 750.0 nəticəsini aldım, amma məbləğ fərqli olsaydı (məs.656), onda fərq aydın görünərdi.
// (double) cast və ya 100.0 kimi yazılmasa, int * int / int = int olur, kəsr hissə itirilir.