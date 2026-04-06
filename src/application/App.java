package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Account;
import model.exception.OperacaoException;

public class App {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o numero da conta: ");
        int numeroConta = scan.nextInt();
        scan.nextLine();
        System.out.print("Digite o nome do titular: ");
        String nome = scan.nextLine();
        System.out.print("Digite o saldo inicial: ");
        double depositoInicial = scan.nextDouble();
        scan.nextLine();
        System.out.print("Digite o limite de saque: ");
        double limiteSaque = scan.nextDouble();
        scan.nextLine();

        Account conta = new Account(numeroConta, nome, limiteSaque);

        conta.depositar(depositoInicial);
        
        System.out.println();
        System.out.println("CONTA CRIADA COM SUCESSO!");
        System.out.println(conta.toString());

        System.out.print("Digite o valor do saque: ");
        double saque = scan.nextDouble();
        scan.nextLine();

        try {
            conta.sacar(saque);
            System.out.println("DADOS ATUALIZADOS");
            System.out.println("Novo saldo: " + String.format("%.2f", conta.getSaldo()));
        } catch (OperacaoException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        }

        scan.close();
    }
}
