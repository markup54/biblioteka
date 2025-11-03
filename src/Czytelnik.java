import java.util.ArrayList;

public class Czytelnik extends Osoba{
    private ArrayList<Ksiazka> wypozyczoneKsiazki;

    public Czytelnik(String imie, String nazwisko) {
        super(imie, nazwisko);
        wypozyczoneKsiazki = new ArrayList<>();
    }

    public void wypozyczKsiazke(Ksiazka ksiazka){
        if(ksiazka.isCzyWypozyczona() == false) {
            ksiazka.setCzyWypozyczona(true);
            wypozyczoneKsiazki.add(ksiazka);
        }
        System.out.println("książki nie można wypożyczyć");
    }

    @Override
    public String toString() {
        return "Czytelnik{" +
                "wypozyczoneKsiazki=" + wypozyczoneKsiazki +
                "} " + super.toString();
    }
}
