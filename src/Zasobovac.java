
public class Zasobovac extends Thread {
    public enum Typ { NAVIGATOR, BALIC, PUMPAR }

    private final Typ typ;
    private final Sklad zakladna;
    private final int n;

    public Zasobovac(String jmeno, Typ typ, Sklad zakladna, int n) {
        super(jmeno);
        this.typ = typ;
        this.zakladna = zakladna;
        this.n = n;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < n; i++) {
                switch (typ) {
                    case NAVIGATOR:
                        Thread.sleep(500);
                        zakladna.addTrasa();
                        Logger.log("Navigátor připravil trasu");
                        break;
                    case BALIC:
                        Thread.sleep(800);
                        zakladna.addBaliky();
                        Logger.log("Balič přidal balík");
                        break;
                    case PUMPAR:
                        Thread.sleep(1000);
                        zakladna.addPripravKanistry();
                        Logger.log("Pumpař naplnil kanystr");
                        break;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Logger.log(getName() + " byl přerušen");
        }
    }
}