public class Main {
    public static void main(String[] args) {

        Czytelnik czytelnikJaś = new Czytelnik("Jan","Jankowski");
        Autor autor = new Autor("Antoine","Saint Exupery");
        Ksiazka ksiazka = new Ksiazka("Mały Książe",autor);
        System.out.println(czytelnikJaś);
        System.out.println(ksiazka);
        czytelnikJaś.wypozyczKsiazke(ksiazka);
        System.out.println(czytelnikJaś);
    }
}