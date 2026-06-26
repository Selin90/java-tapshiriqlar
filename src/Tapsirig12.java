public class Tapsirig12 {
    public static void main (String []args){
        String tamAd = "nigar əliyeva";

        // Boşluğun indeksi
        int bosluqIndeksi = tamAd.indexOf(" ");

        // Ad və soyad
        String ad = tamAd.substring(0, bosluqIndeksi);
        String soyad = tamAd.substring(bosluqIndeksi + 1);

        // Formatlanmış tam ad
        String formatliAd = ad.substring(0, 1).toUpperCase() + ad.substring(1) + " " +
                soyad.substring(0, 1).toUpperCase() + soyad.substring(1);
                System.out.println("Tam ad (formatlanmış): " + formatliAd);

                // Yalnız ad
                System.out.println("Yalnız ad: " + ad.substring(0, 1).toUpperCase() + ad.substring(1));

                // Yalnız soyad
                System.out.println("Yalnız soyad: " + soyad.substring(0, 1).toUpperCase() + soyad.substring(1));

                // Baş hərflər
                String basHerfler = ad.substring(0, 1).toUpperCase() + "." +
                        soyad.substring(0, 1).toUpperCase() + ".";
                System.out.println("Baş hərflər: " + basHerfler);

                // Böyük hərflə
                System.out.println("Böyük hərflə: " + tamAd.toUpperCase());
            }
        }