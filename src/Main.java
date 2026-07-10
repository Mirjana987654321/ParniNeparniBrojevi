public class Main {
    public static void main (String[] args){
        int sumaParni=0, sumaNeparni=0;
        for (int i=1; i<100;i++){
            if (i%2==0) {
               sumaParni=sumaParni +i;
            }
            else {sumaNeparni=sumaNeparni + i;
            }

        } System.out.printf("Suma parnih brojeva manjih od 100 je %d\n", sumaParni);

        System.out.printf("Suma nparnih brojeva manjih od 100 je %d", sumaNeparni);

    }
}
