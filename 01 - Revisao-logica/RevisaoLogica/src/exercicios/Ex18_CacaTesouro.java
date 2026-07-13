package exercicios;

import java.util.Scanner;

public class Ex18_CacaTesouro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] mapa = new char[4][4];
        boolean encontrou = false;

        for (int i = 0; i < mapa.length; i++) {

            for (int n = 0; n < mapa[0].length; n++) {

                System.out.println("Linha " + (i + 1) + " Coluna " + (n + 1));
                System.out.println("Digite T para tesouro ou X para vazio: ");
                mapa[i][n] = sc.next().charAt(0);

            }

        }

        for (int i = 0; i < mapa.length; i++) {

            for (int n = 0; n < mapa[0].length; n++) {

                if (mapa[i][n] == 'T') {

                    System.out.println("Tesouro encontrado");
                    System.out.println("Linha: " + (i + 1));
                    System.out.println("Coluna: " + (n + 1));
                    encontrou = true;
                }

            }
        }
        if(!encontrou){
            System.out.println("Nenhum tesouro encontrado.");
        }
        sc.close();

    }
}
