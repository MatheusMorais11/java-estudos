package exercicios;

public class Ex21_MensagemPersonalizada {
    public static void main(String[] args){

        mensagem("Matheus");
        mensagem("João");
        mensagem("Maria");


    }
    public static void mensagem(String nome){

        System.out.println("Ola " + nome);
    }
}
