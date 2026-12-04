public class Sklad {
    int trasy;
    int baliky;
    int pripravKanistry;
    int expectedDeliveries;
    int odeslaneDeliveries;


    public void addTrasa(){
        trasy++;
    }
    public void addBaliky(){
        baliky++;
    }
    public void addPripravKanistry(){
        pripravKanistry++;
    }

    public void removeTrasa(){
        trasy--;
    }
    public void removeBaliky(){
        baliky--;
    }
    public void removePripravKanistry(){
        pripravKanistry--;
    }
    public void addDeliveries(){
        odeslaneDeliveries++;
    }
    public void removeDeliveries(){
        expectedDeliveries--;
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
}
