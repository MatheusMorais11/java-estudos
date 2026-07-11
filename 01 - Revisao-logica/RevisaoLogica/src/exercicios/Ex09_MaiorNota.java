package exercicios;
import java.util.Scanner;
public class Ex09_MaiorNota {
    public static void main(String [] args){
        double [] notas = new double[5];
        Scanner sc = new Scanner(System.in);
        double notaMaior = 0;

        for(int i = 0; i < notas.length; i++ ){
            System.out.println("Digite a nota " + (i + 1));
            notas[i] = sc.nextDouble();
            if( notas[i] > notaMaior){
                notaMaior = notas[i];

            }
            
            
        }
        System.out.println("Maior nota: " + notaMaior);
        sc.close();

    }
}
