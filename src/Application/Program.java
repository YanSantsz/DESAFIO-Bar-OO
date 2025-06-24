package Application;

import Entities.Bill;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Sexo (M/F): ");
        Bill.sexo = Character.toUpperCase(sc.nextLine().charAt(0));

        while (Bill.sexo != 'F' && Bill.sexo != 'M') {
            System.out.print("Entrada inválida. Digite apenas M ou F: ");
            Bill.sexo = Character.toUpperCase(sc.nextLine().charAt(0));
        }
        System.out.print("Quantidade de cerveja: ");
        Bill.beerQty = sc.nextInt();

        System.out.print("Quantidade de refrigerantes: ");
        Bill.softDrinkQty = sc.nextInt();

        System.out.print("Quantidade de espetinhos: ");
        Bill.barbecueQty = sc.nextInt();

        System.out.println();

        System.out.println("RELATÓRIO:");
        System.out.printf("Consumo: R$ %.2f%n", Bill.feeding());
        if (Bill.cover() == 0.0) {
            System.out.println("Couvert: Isento de Couvert");
        } else {
            System.out.printf("Couvert: R$ %.2f%n", Bill.cover());
        }
        System.out.printf("Ingresso: R$ %.2f%n", Bill.ticket());
        System.out.println();
        System.out.printf("Valor a pagar: R$ %.2f%n", Bill.total());


        sc.close();
    }
}
