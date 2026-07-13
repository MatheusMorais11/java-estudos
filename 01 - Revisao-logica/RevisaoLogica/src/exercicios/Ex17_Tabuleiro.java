package exercicios;

import java.util.Scanner;

public class Ex17_Tabuleiro {
    public static void main(String[] args) {

        char[][] tabuleiro = new char[3][3];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < tabuleiro.length; i++) {

            for (int n = 0; n < tabuleiro[0].length; n++) {

                System.out.println("estamos na posiçao " + (i) + "," + (n) + " Digite X ou O para inserir");
                tabuleiro[i][n] = sc.next().charAt(0);

            }

        }
        for (int i = 0; i < tabuleiro.length; i++) {

            for (int n = 0; n < tabuleiro[0].length; n++) {

                System.out.print(tabuleiro[i][n] + " ");

            }
            System.out.println();
        }

    }
}
