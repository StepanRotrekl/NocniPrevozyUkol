public abstract class Pracovnik {
    private String name;
    int pocetCyklu;
    Sklad sklad;



    public Pracovnik(String name, Sklad sklad, int pocetCyklu) {
        this.name = name;
        this.sklad = sklad;
        this.pocetCyklu = pocetCyklu;
    }
}

