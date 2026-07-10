package exercicios;
import java.util.Scanner;
public class Ex05_senha {
    public static void main(String [] args){
    int senhaCorreta = 1234;
    int senhaDigitada;
    Scanner sc = new Scanner(System.in);

        System.out.println("Digite Sua senha");
        senhaDigitada = sc.nextInt();

        while (senhaDigitada != senhaCorreta){
            System.out.println("Voce digitou a senha errada, tente novamente ");
            senhaDigitada = sc.nextInt();
        }

            System.out.println("Parabens! Voce efetuou com sucesso o login");

            sc.close();
        }
        
}
