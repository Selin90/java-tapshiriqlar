public class Bonus {
    public static void main(String[] args) {

        // Sabitlər
        final int MIN_YAS = 18;
        final int MIN_PAROL_UZUNLUGU = 8;
        final double MIN_GELIR = 500.0;

        // İstifadəçi məlumatları
        String ad = "nigar";
        int yas = 25;
        double gelir = 1200.0;
        String parol = "Nigar@2024";
        String email = "nigar@bank.az";

        // Yoxlamalar
        boolean adUygun = ad.length() > 0;
        boolean yasUygun = yas >= MIN_YAS;
        boolean gelirUygun = gelir > MIN_GELIR;
        boolean parolUygun = parol.length() >= MIN_PAROL_UZUNLUGU;
        boolean emailUygun = email.contains("@");

        // Yekun qeydiyyat statusu
        boolean qeydiyyatUgurlu = adUygun && yasUygun && gelirUygun && parolUygun && emailUygun;

        // Çap
        String formatliAd = ad.substring(0, 1).toUpperCase() + ad.substring(1);
        System.out.println("Bank Qeydiyyat Sistemi");
        System.out.println("Ad:              " + formatliAd);
        System.out.println("Ad uyğundur:     " + adUygun);
        System.out.println("Yaş uyğundur:    " + yasUygun);
        System.out.println("Gəlir uyğundur:  " + gelirUygun);
        System.out.println("Parol uyğundur:  " + parolUygun);
        System.out.println("Email uyğundur:  " + emailUygun);
        System.out.println("=========================");
        System.out.println("Qeydiyyat uğurlu: " + qeydiyyatUgurlu);
    }
}