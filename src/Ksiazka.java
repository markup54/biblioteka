public class Ksiazka {
    private int idKsiazki;
    private static int licznikKsiazek;
    private String tytul;
    private Autor autor;
    private boolean czyWypozyczona;

    public Ksiazka(String tytul, Autor autor) {
        licznikKsiazek++;
        this.idKsiazki = licznikKsiazek;
        this.tytul = tytul;
        this.autor = autor;
        czyWypozyczona = false;
    }

    @Override
    public String toString() {
        return "Ksiazka{" +
                "idKsiazki=" + idKsiazki +
                ", tytul='" + tytul + '\'' +
                ", autor=" + autor +
                ", czyWypozyczona=" + czyWypozyczona +
                '}';
    }

    public int getIdKsiazki() {
        return idKsiazki;
    }

    public void setIdKsiazki(int idKsiazki) {
        this.idKsiazki = idKsiazki;
    }

    public static int getLicznikKsiazek() {
        return licznikKsiazek;
    }

    public static void setLicznikKsiazek(int licznikKsiazek) {
        Ksiazka.licznikKsiazek = licznikKsiazek;
    }

    public String getTytul() {
        return tytul;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public boolean isCzyWypozyczona() {
        return czyWypozyczona;
    }

    public void setCzyWypozyczona(boolean czyWypozyczona) {
        this.czyWypozyczona = czyWypozyczona;
    }
}
