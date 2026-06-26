public class Tapsirig11 {
    public static void main (String []args){
        String parol = "Abb@2024";

        //Uzunluğu 8-dən çoxdur?
        boolean uzunUygun = parol.length() >8;
        System.out.println("Uzunluq uyğundurmu?: " + uzunUygun);

        //"@" simvolu var mı?
        boolean xarakterVar = parol.contains("@");
        System.out.println("@ simvolu varmı?: " + xarakterVar);

        //Böyük hərfə çevirdikdə "ABB" ilə başlayırmı?
        boolean abbIleBaslayir = parol.toUpperCase().startsWith("ABB");
        System.out.println("Böyük hərfə çevirdikdə \"ABB\" ilə başlayırmı?: " + abbIleBaslayir);

        //Rəqəm var mı — "2024" hissəsi mövcuddur?
        boolean reqemVar = parol.contains("2024");
        System.out.println("Rəqəm var mı?: " + reqemVar);

        //Parol güclüdür mi? (yuxarıdakı 4 şərt hamısı true)
        boolean gucluParol = uzunUygun && xarakterVar  && abbIleBaslayir && reqemVar ;
        System.out.println("Parol güclüdürmü?: " + gucluParol);

    }
}

//Uzunluğu 8-dən çox olmadığına görə false