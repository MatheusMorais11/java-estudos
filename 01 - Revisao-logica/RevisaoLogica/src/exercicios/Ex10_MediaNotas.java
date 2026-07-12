package exercicios;
import java.util.Scanner;
public class Ex10_MediaNotas {
    public static void main(String [] args){
        double[] notas = new double[5];
        Scanner sc = new Scanner(System.in);
        double soma = 0;
        double media = 0;
        

        for(int i = 0; i < notas.length; i++){

            System.out.println("Digite a nota " + (i +1));
            notas[i] = sc.nextDouble();
            soma += notas[i];
           
        }
        System.out.println("\nNotas digitadas:");

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
            media = soma / notas.length;
            System.out.println("Média: " + media);


            
           



        sc.close();
    }
}
