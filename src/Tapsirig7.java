public class Tapsirig7 {
    public static void main (String [] args){
        //"Temperatur 36-dan çox, 37.5-dən azdır"
        double temp = 36.8;
        boolean normalTemperatur = temp >36 && temp <37.5;
        System.out.println("Normal temperatur: " + normalTemperatur);

        //"Sürət 0-dan çox, 120-dən az VƏ YA yanacaq 0-dan çoxdur"
        int suret = 95, yanacaq = 0;
        boolean gedeBiler = (suret > 0 && suret < 120) || yanacaq >0;
        System.out.println("Gedə bilər: " + gedeBiler);

        //"Hesab aktiv deyil VƏ ya balans mənfidir"
        boolean aktiv = false;
        double balans = -50.0;
        boolean problemliHesab = !aktiv || balans <0;
        System.out.println("Problemli hesab: " + problemliHesab);

        //"Ad boş deyil (uzunluğu 0-dan çoxdur) VƏ yaş 18-dən böyükdür"
        String ad = "Anar";
        int yas = 22;
        boolean icazeVar = ad.length() > 0 && yas >18;
        System.out.println("İcazə var: " + icazeVar);
    }
}
