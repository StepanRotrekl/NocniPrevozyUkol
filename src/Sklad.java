public class Sklad {
    int trasy;
    int baliky;
    int pripravKanistry;


    public void addTrasa(){
        trasy++;
    }
    public void addBaliky(){
        baliky++;
    }
    public void addPripravKanistry(){
        pripravKanistry++;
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
}
