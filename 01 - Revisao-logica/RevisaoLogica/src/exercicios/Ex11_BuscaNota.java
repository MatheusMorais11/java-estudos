package exercicios;
import java.util.Scanner;
public class Ex11_BuscaNota {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);    
        double[] notas = new double [5];
        double notaDigitada;
        boolean encontrou = false;

        for(int i = 0; i < notas.length; i++){

            System.out.println("Digite a nota " + (i + 1));
            notas[i] = sc.nextDouble();

        }

            System.out.println("Digite a nota que deseja procurar: ");
            notaDigitada = sc.nextDouble();
            encontrou = false;
            for(int i = 0; i < notas.length; i++){

                if(notaDigitada == notas[i]){

                    encontrou = true;
                    break;
                }

            }
            if(encontrou){
            System.out.println("A nota foi encontrada ");
        
              }else{

                System.out.println("A nota nao foi encontrada ");
              }

            sc.close();



    }
}
