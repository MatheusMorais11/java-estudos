package exercicios;
import java.util.Scanner;
public class Ex03_Calculadora {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double num1, num2, resultado = 0;
        int operacao;
        System.out.println("Digite o primeiro número: ");
        num1 = sc.nextDouble();
        System.out.println("Digite o segundo número: ");
        num2 = sc.nextDouble();
        System.out.println("Escolha numa operação: 1 - Soma, 2 - Subtração, 3 - Multiplicação, 4 - Divisão");
        operacao = sc.nextInt();

        switch (operacao){
            case 1:
                resultado = num1 + num2;
            break;
                
            case 2:
                resultado = num1 - num2;
            break;

            case 3:
                resultado = num1 * num2;
                break;

                case 4:
                    resultado = num1 / num2;
                break;

            default:
               System.out.println("Voce Nao digitou uma operação válida, fim do programa");
               return;

        
        }
            System.out.println("O resultado é " + resultado);

        sc.close();
    }

}
