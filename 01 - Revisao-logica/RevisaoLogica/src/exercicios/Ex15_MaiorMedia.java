package exercicios;
import java.util.Scanner;
public class Ex15_MaiorMedia {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        double notas[][] = new double[3][2];
        double maiorMedia = 0;
        int alunoMaiorMedia = 0;

        for(int i = 0; i < notas.length; i++){

            System.out.println("Aluno " + (i + 1));

            for(int n = 0; n < notas[0].length; n++ ){

                System.out.println("Digite a nota " + (n + 1));
                notas[i][n] = sc.nextDouble();
                

            }
        }
            for(int i = 0; i < notas.length; i++){

                System.out.println("Aluno: " + (i + 1));
                double soma = 0;

                for(int n = 0; n < notas[0].length; n++){
                    System.out.println("Nota " + (n + 1) + ": " +  notas[i][n]);
                    soma  += notas[i][n];

                }

                double media = soma / notas[i].length;
                System.out.println("Media: " + media);
                
                if(media > maiorMedia){

                maiorMedia = media;
                alunoMaiorMedia = i + 1;

                }
                
            }

        
            System.out.println("A maior media encontrada foi: " + maiorMedia + " Do aluno: " + alunoMaiorMedia);





            sc.close();
    }
    
}
