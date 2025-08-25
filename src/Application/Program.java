package Application;

import Entities.Bill;
import org.jetbrains.annotations.NotNull;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT);
        Bill bill = new Bill(5, 7, 3);

        menu(bill);
    }

    static void menu(@NotNull Bill bill) {

        try (Scanner in = new Scanner(System.in)) {
        
            do {
                System.out.print("Digite (M/F) para seu sexo: ");
                bill.setSexo(Character.toUpperCase(in.nextLine().charAt(0)));

            } while (bill.getSexo() != 'F' && bill.getSexo() != 'M');


            System.out.print("Quantidade de cerveja: ");
            bill.setBeerQty(in.nextInt());

            System.out.print("Quantidade de refrigerantes: ");
            bill.setSoftDrinkQty(in.nextInt());

            System.out.print("Quantidade de espetinhos: ");
            bill.setBarbecueQty(in.nextInt());

            in.nextLine(); //clear buffer scanner
        } catch (InputMismatchException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println();

        System.out.println("RELATÓRIO:");
        System.out.printf("Consumo: R$ %.2f%n", bill.feeding());

        String result = bill.cover() == 0.0 ?
                "Couvert: Isento de Couvert" :
                String.format("Couvert: %.2f", bill.cover());

        System.out.println(result);

        System.out.printf("Ingresso: R$ %.2f%n%n", bill.ticket());
        System.out.printf("Valor a pagar: R$ %.2f%n", bill.total());
    }
}
