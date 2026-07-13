package exercicios;
import java.util.Scanner;
public class Ex16_cinemaMatriz {
    public static void main(String[] args){

        boolean[][] cadeiras = new boolean[4][5];
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < cadeiras.length; i++){

          

            for(int n = 0; n < cadeiras[0].length; n++){

             System.out.println("Fileira " + (i + 1) + ", Cadeira " + (n + 1 ) + " esta ocupada? true/false");
                cadeiras[i][n] = sc.nextBoolean();
                

            }
        }

            for(int i = 0; i < cadeiras.length; i++){

                System.out.println("Fileira " + (i + 1));

                for(int n = 0; n < cadeiras[0].length; n++){   

                    System.out.println(cadeiras[i][n]);
                }
            }
        



            sc.close();





    }
}
