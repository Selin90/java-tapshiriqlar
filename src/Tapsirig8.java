public class Tapsirig8 {
    public static void main (String[]args){
        int yas = 25;
        double gelir = 1200.0;
        boolean tarix = true;

// Kredit şərti: yaş 21-65, gəlir 800-dən çox, tarix true olmalı

        boolean yasUygun  = yas >= 21 && yas <= 65;   // ① nəticə: false — düzdürmü? Cavab: Xeyr, true olmalıdır, çünki 25 21-dən çox, 65-dən azdır. Amma sətirdə 21 və 65 yaşlı müştərilər nəzərə alınmamışdı
        boolean gelirUygun = gelir > 800;              // ② nəticə: true  — düzdürmü? Cavab: Bəli
        boolean uygun      = yasUygun || gelirUygun || tarix; // ③ düzdürmü? Cavab: Xeyr, || əvəzinə && olmalıdır. Çünki və ya işlənməyib. Hər 3 şərt qarşılanmalıdır

        System.out.println("Yaş uyğun:   " + yasUygun);
        System.out.println("Gəlir uyğun: " + gelirUygun);
        System.out.println("Kredit:      " + uygun);
    }
}
