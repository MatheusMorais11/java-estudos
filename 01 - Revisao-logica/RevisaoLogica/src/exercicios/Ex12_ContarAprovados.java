package exercicios;
import java.util.Scanner;
public class Ex12_ContarAprovados {
    public static void main(String[] args){
        double[] notas = new double[5];
        Scanner sc = new Scanner(System.in);
        int aprovados = 0;

        for(int i = 0; i < notas.length; i++){

            System.out.println("Digite a nota " + (i + 1));
            notas[i] = sc.nextDouble();
            if(notas[i] >= 7){
                aprovados++;

            }
            
        }
        System.out.println("Quantidade de aprovados: " + aprovados);



        sc.close();
    123
    }

}
