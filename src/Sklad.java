public class Sklad {
    int trasy;
    int baliky;
    int pripravKanistry;
    int expectedDeliveries;
    int odeslaneDeliveries;
    boolean dokoncenoDelivery = false;
    int originalDeliveries = expectedDeliveries;


    public synchronized void addTrasa(){
        trasy++;
        notifyAll();
        System.out.println("Trasa přidána");
    }
    public synchronized void addBaliky(){
        baliky++;
        notifyAll();
        System.out.println("Balík přidána");
    }
    public synchronized void addPripravKanistry(){
        pripravKanistry++;
        notifyAll();
        System.out.println("Kanistr přidána");
    }

    public synchronized void removeTrasa(){
        trasy--;
        notifyAll();
    }
    public synchronized void removeBaliky(){
        baliky--;
        notifyAll();
    }
    public synchronized void removePripravKanistry(){
        pripravKanistry--;
        notifyAll();
    }
    public synchronized void addDeliveries(){
        if(odeslaneDeliveries == expectedDeliveries){}
        odeslaneDeliveries++;
        notifyAll();
    }
    public synchronized void removeDeliveries(){
        expectedDeliveries--;
        notifyAll();
    }




    public int getTrasy() {
        return trasy;
    }

    public void setTrasy(int trasy) {
        this.trasy = trasy;
    }

    public int getBaliky() {
        return baliky;
    }

    public void setBaliky(int baliky) {
        this.baliky = baliky;
    }

    public int getPripravKanistry() {
        return pripravKanistry;
    }

    public void setPripravKanistry(int pripravKanistry) {
        this.pripravKanistry = pripravKanistry;
    }

    public int getExpectedDeliveries() {
        return expectedDeliveries;
    }

    public void setExpectedDeliveries(int expectedDeliveries) {
        this.expectedDeliveries = expectedDeliveries;
    }

    public int getOdeslaneDeliveries() {
        return odeslaneDeliveries;
    }

    public void setOdeslaneDeliveries(int odeslaneDeliveries) {
        this.odeslaneDeliveries = odeslaneDeliveries;
    }

    public Sklad(int expectedDeliveries) {
        this.expectedDeliveries = expectedDeliveries;
    }
}
