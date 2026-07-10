package exercicios;

import java.util.Scanner;

public class Ex02_MediaAluno {
    public static void main(String[] args) {
    String nome;
    double nota1, nota2, media;
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite o nome do aluno: ");
    nome = sc.nextLine();
    System.out.println("Digite a primeira nota: ");
    nota1 = sc.nextDouble();
    System.out.println("Digite a segunda nota: ");
    nota2 = sc.nextDouble();

    media = (nota1 + nota2) / 2;

    System.out.println(" Aluno: " + nome);
    System.out.println("Média: " + media);

    if (media >= 7) {
  
        System.out.println("Aprovado");
    } 
        else if (media >= 5 && media < 7) {
            System.out.println("Recuperação");
             } else{
                 System.out.println("Reprovado");
        }
        sc.close();
    }
    }

