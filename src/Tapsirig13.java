public class Tapsirig13 {
    public static void main (String []args){
        String metn = " Java proqramlaşdırma dili çox güclüdür! ";

        //Trim-dən əvvəl və sonra uzunluq — fərqi nədir?
        System.out.println("Trim-dən əvvəl: " + metn.length());
        System.out.println("Trimdən sonra: " + metn.trim().length());

        //"Java" sözü varmı? Böyük hərflə yazanda da varmı?
        System.out.println("Java sözü varmı?: " + metn.contains("Java"));
        System.out.println( "JAVA sözü varmı?: " + metn.contains("JAVA") );

        //"proqramlaşdırma" sözünü "programming" ilə əvəz edin
        System.out.println("Əvəzlənmiş: " + metn.replace("proqramlaşdırma", "programming") );

        // İlk 4 hərf (trim edilmiş mətndən)
        System.out.println("İlk 4 hərf: " + metn.trim().substring(0, 4));

        // "!" işarəsi varmı?
        System.out.println("! varmı?: " + metn.contains("!"));

        // Kiçik hərflə, trim edilmiş
        System.out.println("Kiçik+trim: " + metn.trim().toLowerCase());
    }
}
