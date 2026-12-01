package GrandeEcra.Admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Statistic {
    /**
     * Esta função calcula e imprime a partir do histórico de bilhetes, o número total de bilhetes vendidos,
     * a receita total e o valor médio por bilhete.
     * Se não existirem bilhetes, apresentar zero nos três indicadores.
     */
    public static void generalSaleStatistic() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Bilhetes.csv");
            Scanner scanner = new Scanner(file);
            float totalTicketRevenue = 0, averageTicketPrice;
            int totalTicketsSold = 0;

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String[] itemsLine = scanner.nextLine().split(";");

                totalTicketsSold++;
                totalTicketRevenue += Float.parseFloat(itemsLine[10]);
            }

            System.out.println("\nESTATÍSTICAS GERAIS DE VENDAS");
            System.out.println("\nTotal de Bilhetes Vendidos: " + totalTicketsSold);
            System.out.printf("Receita total: %.2f EUR%n", totalTicketRevenue);

            averageTicketPrice = totalTicketRevenue / totalTicketsSold;
            System.out.printf("Valor médio por Bilhete: %.2f EUR%n", averageTicketPrice);
        } catch (FileNotFoundException ex) {
            System.out.println("Ficheiro não encontrado.");
        }
    }
}
