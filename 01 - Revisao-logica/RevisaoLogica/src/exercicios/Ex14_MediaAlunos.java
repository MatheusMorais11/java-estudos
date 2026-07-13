package exercicios;
import java.util.Scanner;
public class Ex14_MediaAlunos {
    public static void main(String[] args){

        double[][] notas = new double[3][2];
        Scanner sc = new Scanner(System.in);

        for(int a = 0; a < notas.length; a++){

            System.out.println("Aluno " + (a+1));
           

            for(int n = 0; n < notas[0].length; n++ ){

                System.out.println("Digite a nota " + (n + 1));
                notas[a][n] = sc.nextDouble();
                

            }
        }
                for(int a = 0; a < notas.length; a++){
                    System.out.println("Aluno " + (a + 1));
                    double soma = 0;

                    for(int n = 0; n < notas[0].length; n++){

                        System.out.println("Nota " + (n + 1) + ": " + notas[a][n]);
                        soma += notas[a][n];
                       

              
                    }
                        double media = soma / notas[a].length;
                        System.out.println("Media:" + media);
                }
                
            

        }





    }


