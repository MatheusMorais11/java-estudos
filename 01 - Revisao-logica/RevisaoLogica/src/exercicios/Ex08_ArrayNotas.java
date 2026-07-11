package exercicios;
import java.util.Scanner;
public class Ex08_ArrayNotas {
    public static void main(String [] args){
        double[] notas = new double[5];
       
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite 5 notas");
        
            for(int i = 0; i  < notas.length; i++ ){
                System.out.println("Digite a nota " + (i + 1));
                notas[i] = sc.nextDouble();
               
                
            }

            for(int i = 0; i < notas.length; i++){

                System.out.println(notas[i]);

            }

            


    }
}
