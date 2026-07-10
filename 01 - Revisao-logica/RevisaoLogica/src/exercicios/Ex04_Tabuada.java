package exercicios;
import java.util.Scanner;
public class Ex04_Tabuada {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int x, resultado;

        System.out.println("Digite um Numero para saber sua tabuada ");
        x = sc.nextInt();
        System.out.println("Tabuada do " + x);

        for(int i = 1; i <= 10; i++){
            resultado = x * i;
            System.out.println(x +  " x " + i + " = " + resultado);

        }

        sc.close();








    }














}
