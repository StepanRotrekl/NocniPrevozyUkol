public class Kuryr extends Pracovnik implements Runnable {
    int odpocetPauzy;


    public Kuryr(String name, Sklad sklad) {
        super(name, sklad);
    }

    @Override
    public void run() {

        while (sklad.getOdeslaneDeliveries()<= sklad.expectedDeliveries) {
            if(sklad.getTrasy()>0 && sklad.getBaliky()>0 && sklad.getPripravKanistry()>0){
                sklad.removePripravKanistry();
                sklad.removeBaliky();
                sklad.removePripravKanistry();

            }
        }


    }
}