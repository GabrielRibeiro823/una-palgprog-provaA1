package SimuladoA1;

import java.util.Scanner;

public class Prova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] notas = {200, 100, 50, 20, 10, 5, 2, 1};


        System.out.println("Informe seu nome: ");
        String nome = sc.next();
        System.out.print("Valor da Compra: ");
        double compra = sc.nextDouble();
        System.out.print("Valor Pago pelo cliente: ");
        double valorPago = sc.nextDouble();

        int valorTotal = (int) (valorPago - compra);
        double trocoOriginal = valorTotal;

        System.out.println("Nome do cliente - " + nome + " | valor total da compra - " + compra + " | valor pago - " + valorPago);

        if (valorPago >= compra) {
            for (int i = 0; i < notas.length; i++) {
                int quantidade = (valorTotal / notas[i]);
                valorTotal = valorTotal % notas[i];
                if (quantidade > 0) {
                    System.out.println(quantidade + "x R$" + notas[i]);
                }
            }
            System.out.println("Seu troco: " + trocoOriginal);
        } else {
            System.out.println("Valor insuficiente para realizar suas compras!");
        }
        sc.close();
    }
}
