import java.util.ArrayList;

public class Biblioteka {
    private ArrayList<Ksiazka> wszyskieKsiazki = new ArrayList<>();
    private ArrayList<Czytelnik> wszyscyCzytelnicy = new ArrayList<>();
    public void dodajKsiazkeDoBiblioteki(Ksiazka ksiazka){
        wszyskieKsiazki.add(ksiazka);
    }
    public void zapiszCzytelnikaDoBiblioteki(Czytelnik czytelnik){
        wszyscyCzytelnicy.add(czytelnik);
    }

    public void wypozyczKsiazke(Czytelnik czytelnik, Ksiazka ksiazka){
        czytelnik.wypozyczKsiazke(ksiazka);
    }
}
