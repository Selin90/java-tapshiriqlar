public class Tapsirig9 {
    public static void main (String[]args){
        String kod = "  abb-2024  ";

        System.out.println(kod.length());                    // ? — gözlənilən: 8: Əsl çıxış 12. Boşluqlar da nəzərə alınmalıdır
        System.out.println(kod.contains("ABB"));              // ? — gözlənilən: true: Əsl çıxış false. Dəyər yalnız kiçik hərflərlə yazılıb. ABB isə uppercase
        System.out.println(kod.trim() == "abb-2024");         // ? — gözlənilən: true Əsl çıxış falseş. == Stringdə məzmun yox, yaddaş ünvanını müqayisə edir
        System.out.println(kod.toUpperCase().contains("ABB")); // ? — gözlənilən: true
    }
}
