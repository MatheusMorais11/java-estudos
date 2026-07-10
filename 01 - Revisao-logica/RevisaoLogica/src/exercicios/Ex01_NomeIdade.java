package exercicios;
import java.util.Scanner;

public class Ex01_NomeIdade {
    
    public static void main(String[] args) {
        String nome;
        int idade;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.println("Digite sua idade:");
        idade = sc.nextInt();
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos"  );

        
    


    sc.close();
    }
}
