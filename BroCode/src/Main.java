import figure.Circle;
import figure.Triangle;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

//        System.out.print("text");
//        Random ran= new Random();
//        int num;
//
//        num = ran.nextInt(1,50);
////        System.out.printf("NUMERO RANDOM: "+ num);
//        double a;
//        a = Math.sqrt(Math.pow(num, 10));
//        if(a>3){
//        System.out.printf("Numero mayor a 3: "+ a);
//        }else{ System.out.printf("no es mayor a 3: "+a);
//        }
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 9; j++) {
//            System.out.print(j + " ");
//            }
//            System.out.println();
//        }

//        matrizMethod();
//        arraysMethod();
        shapes();

    }

    static void shapes() {
        Circle cl = new Circle();
        Triangle tr = new Triangle();
        cl.display();
    }

    static void arraysMethod() {
        String[] fruts = {"apple","orange"};
        for (int i = 0; i < fruts.length ; i++) {
            System.out.print("Frut name: " + fruts[i]);
            System.out.println();
        }
        System.out.print("Otra forma con for each");
        for (String ftru : fruts){
            System.out.println("otra forma: "+ftru);
        }
    }

    static void matrizMethod(){
        Scanner sc = new Scanner(System.in);
        int rows;
        int col;
        char sym;

        System.out.print("Rows: ");
        rows = sc.nextInt();

        System.out.print("Col: ");
        col = sc.nextInt();

        System.out.print("Sym: ");
        sym = sc.next().charAt(0);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(sym);
            }
            System.out.println();
        }
    }
}