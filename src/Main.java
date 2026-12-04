import java.util.Scanner;
void main() {
    Scanner sc = new Scanner(System.in);

    int pocetPrevozu=0;
    boolean ok = true;
    Sklad sklad = new Sklad();


    while (ok) {
        System.out.println("Jaký je počet převozů");
        pocetPrevozu = sc.nextInt();
        if(pocetPrevozu>=1 &&pocetPrevozu<=30) {
            ok = false;
        }
        else{
            System.out.println("Zadanej počet nespadá do intervalu [1-30]");
        }
    }



    ArrayList<Thread> delnici = new ArrayList();
    delnici.add(new Thread(new Kuryr("Pepa", sklad)));

    for(Thread t:delnici){
        t.start();
    }

    for (Thread t : delnici) {
        try {
            t.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }









}
