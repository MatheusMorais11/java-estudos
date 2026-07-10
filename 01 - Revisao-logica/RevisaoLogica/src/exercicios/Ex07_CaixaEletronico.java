package exercicios;
import java.util.Scanner;
public class Ex07_CaixaEletronico {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int menu;
        double saldo = 1000.00;
        double deposito = 0;
        double sacar = 0;

        do{
    System.out.println("==== CAIXA ELETRÔNICO ====");
    System.out.println(" 1 - Consultar Saldo");
    System.out.println(" 2 - Depositar");
    System.out.println(" 3 - Sacar");
    System.out.println(" 4 - Sair");
    System.out.print("Escolha Uma opção: ");

        menu = sc.nextInt();
       
        switch (menu){

            case 1:
                System.out.println("Seu saldo é de $" + saldo);
                break;
            
            case 2:
                System.out.println(" Quanto voce deseja depositar?");
                deposito = sc.nextDouble();
                if (deposito > 0){
                saldo = saldo + deposito;
                System.out.println("Deposito realizado com Sucesso!!");
                }else {
                    System.out.println("Valor Invalido");
                }
            break;

            case 3:
                System.out.println("Quanto voce deseja sacar? ");
                sacar = sc.nextDouble();
                if (sacar <=0){
                    System.out.println("Valor inválido");

                }else if( sacar <= saldo){
                    saldo = saldo - sacar;
                System.out.println("Voce efetuou o saque de " + sacar);    

                }else{
                    System.out.println("Voce nao tem saldo suficiente");
            
                }
                 break;

                 case 4:
                    System.out.println("Obrigado por utilizar nosso sistema");
                    break;
                
                default:
                    System.out.println("Voce nao digitou uma opção valida");
                
        }

        }while(menu != 4);
        

        sc.close();
    }
}
