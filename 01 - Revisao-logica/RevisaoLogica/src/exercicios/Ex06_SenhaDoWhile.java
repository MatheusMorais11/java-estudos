package exercicios;
import java.util.Scanner;
public class Ex06_SenhaDoWhile {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int senhaCorreta = 1234;
        int senhaDigitada;

         
        

        do {
          System.out.println("Digite sua senha para efetuar o login ");
            senhaDigitada = sc.nextInt();
           

        } while(senhaCorreta != senhaDigitada);
        System.out.println("Voce Efetuou o login com sucesso!!");
        sc.close();
    }

}
