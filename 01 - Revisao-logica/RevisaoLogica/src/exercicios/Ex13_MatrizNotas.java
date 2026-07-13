package exercicios;
import java.util.Scanner;
public class Ex13_MatrizNotas {
    public static void main(String[] args){

        double[][] notas = new double[3][2];
        Scanner sc = new Scanner(System.in);

        for(int a = 0; a < notas.length; a++){

            System.out.println("Aluno " + (a + 1));

             for(int n = 0; n < notas[0].length; n++){

            System.out.println("Digite a nota " + (n + 1));
            notas[a][n] = sc.nextDouble();

            }

        }

        sc.close();
    }

}
