public class Proceso implements Runnable{
    int num;

    @Override
    public void run(){
        for (int i = 0; i < num; i++) {
            System.out.println(i);
        }
        System.out.println("");
    }

    public void ValorDeLaCondicion(int num){
        this.num = num;
    }
}
