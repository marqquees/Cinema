package GrandeEcra.Admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Recipe {
    /**
     * Para cada uma das três salas, apresentar o número de bilhetes vendidos e o valor total faturado.
     * Incluir salas sem vendas, com valores a zero.
     */
    public static void recipeByRoom() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scanner = new Scanner(file);
            int ticketSalaMar = 0, ticketSalaSol = 0, ticketSalaTerra = 0;
            float recipeSalaMar = 0, recipeSalaSol = 0, recipeSalaTerra = 0;

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String[] itemsLine = scanner.nextLine().split(";");

                if (itemsLine[6].equalsIgnoreCase("Mar")) {
                    ticketSalaMar++;
                    recipeSalaMar += Float.parseFloat(itemsLine[10]);
                } else if (itemsLine[6].equalsIgnoreCase("Sol")) {
                    ticketSalaSol++;
                    recipeSalaSol += Float.parseFloat(itemsLine[10]);
                } else {
                    ticketSalaTerra++;
                    recipeSalaTerra += Float.parseFloat(itemsLine[10]);
                }
            }

            System.out.println("\nRECEITA POR SALA");
            System.out.println("\nSALA MAR");
            System.out.println("Bilhetes: " + ticketSalaMar);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaMar);

            System.out.println("\nSALA SOL");
            System.out.println("Bilhetes: " + ticketSalaSol);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaSol);

            System.out.println("\nSALA TERRA");
            System.out.println("Bilhetes: " + ticketSalaTerra);
            System.out.printf("Receita: %.2f EUR%n", recipeSalaTerra);

        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
    }
}
