//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Proceso1 hilo1 = new Proceso1();
//        Proceso1 hilo3 = new Proceso1();
//        Thread hilo2 = new Thread(new Proceso2());
//        Thread proceso1 = new Thread(new Proceso());
//        Thread proceso2 = new Thread(new Proceso());
//        hilo1.start();
//        hilo2.start();
//        proceso1.start();
//        proceso2.start();
//        hilo1.ValorDeLaCondicion(10);
//        hilo3.ValorDeLaCondicion(5);
//        hilo1.start();
//        hilo3.start();
//        Contador contador = new Contador();
//        Thread hilo_contador1 = new Thread(() ->{
//            for (int i = 0; i < 100; i++) {
//                contador.sumar();
//            }
//        });
//
//        Thread hilo_contador2 = new Thread(() ->{
//            for (int i = 0; i < 100; i++) {
//                contador.sumar();
//            }
//        });
//
//        hilo_contador1.start();
//        hilo_contador2.start();
//
//        try {
//            hilo_contador1.join();
//            hilo_contador2.join();
//        }catch (InterruptedException e){
//            throw new RuntimeException(e);
//        }
//
//        System.out.println("El contador vale: "+ contador.getContador());

        Runnable runnable = () ->{
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();

        Thread.ofVirtual().start(runnable);
    }
}