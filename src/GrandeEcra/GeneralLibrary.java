package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GeneralLibrary {

    /**
     * Esta função imprime os dados de um ficheiro.
     *
     * @param pathFile caminho dpo ficheiro.
     */
    public static void printFile(String pathFile) {
        try {
            File file = new File(pathFile);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
            scanner.close();
        } catch (FileNotFoundException ex) {
            System.out.print("O respetivo ficheiro não foi encontrado.");
        }
    }

    /**
     * Esta função calcula o número de linha de um ficheiro com cabeçalho,
     * desconsiderando o mesmo (cabeçalho).
     *
     * @param file caminho do ficheiro.
     * @return quantidade de linha.
     */
    public static int quantityLine(File file) {
        int counter = 0;
        try {
            Scanner scanner = new Scanner(file);

            scanner.nextLine();
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                counter++;
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
        return counter;
    }

    /**
     * Esta função imprime os dados do ficheiro de autoria (Copyright) do sistema.
     */
    public static void exit() {
        System.out.println();
        String pathFile = "ficheiros/txt/GrandeEcra_Copyright.txt";
        printFile(pathFile);
    }
}
