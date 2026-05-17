public class Proceso1 extends Thread{
    int num;

    @Override
    public void run(){
        for (int i = 0; i < num; i++) {
            System.out.println(i + this.getName());
        }
        System.out.println("");
    }

    public void ValorDeLaCondicion(int num){
        this.num = num;
    }
}
