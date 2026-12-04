public abstract class Pracovnik {
    private String name;

    Sklad sklad;



    public Pracovnik(String name, Sklad sklad) {
        this.name = name;
        this.sklad = sklad;
    }

    protected Pracovnik() {
    }
}

