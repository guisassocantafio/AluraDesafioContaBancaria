import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        String nome, tipoConta;
        double saldo, deposito, saque, tipoContaInt;
        int operacao;

        //Inicializar dados do cliente

        System.out.println("Seja bem vindo ao Banco Java");
        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.print("""
                Digite seu tipo de conta: 
                1 - Corrente
                2 - Poupanca
                Informe: """);
        tipoContaInt = sc.nextInt();

        while (tipoContaInt >= 3){
            System.out.println("Digite 1 para Corrente ou 2 para Poupanca");
            tipoContaInt = sc.nextInt();
        }

        if (tipoContaInt == 1) {
            tipoConta = "Corrente";
        } else {
            tipoConta = "Poupanca";
        }
        System.out.print("Digite o saldo do conta: R$");
        saldo = sc.nextDouble();

        System.out.println("*****************************");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo: " + df.format(saldo));
        System.out.println("*****************************");

        //Menu de opcoes
        operacao = 0;

        while (operacao != 4) {
            System.out.print("""
                Operações
                
                1- Consultar saldos
                2- Receber valor
                3- Transferir valor
                4- Sair
                
                Digite a opcao desejada: """);
            operacao = sc.nextInt();

            if (operacao == 1) {
                System.out.println("*****************************");
                System.out.println("Saldo atual: R$" + df.format(saldo));
            } else if (operacao == 2) {
                System.out.println("*****************************");
                System.out.print("Receber valor | Digite o valor a ser recebido: R$");
                deposito = sc.nextDouble();
                while (deposito < 0) {
                    System.out.println("*****************************");
                    System.out.print("Digite um valor maior que R$0,00: ");
                    deposito = sc.nextDouble();
                }
                saldo += deposito;
                System.out.println("Saldo atual: R$" + df.format(saldo));
            } else if (operacao == 3) {
                System.out.println("*****************************");
                System.out.print("Transferir valor | Digite o valor a ser transferido: R$");
                saque = sc.nextDouble();
                while (saque < 0 && saque > saldo) {
                    System.out.println("*****************************");
                    System.out.print("Digite um valor maior que R$0,00 e menor que R$" + df.format(saldo) + ": ");
                    saque = sc.nextDouble();
                }
                saldo -= saque;
                System.out.println("Saldo atual: R$" + df.format(saldo));
            } else if (operacao == 4) {
                System.out.println("*****************************");
                System.out.println("Obrigado por usar o sistema");
                System.exit(0);
            } else {
                System.out.println("*****************************");
                System.out.println("Digite um valor valido: R$");
                operacao = sc.nextInt();
            }
        }

    }
}

