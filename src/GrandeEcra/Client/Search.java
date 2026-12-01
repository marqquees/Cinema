package GrandeEcra.Client;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {
    /**
     * Esta função solicita um género cinematográfico e lista os filmes correspondentes, apresentando o título,
     * o realizador, o ano, a duração, a idade mínima e a classificação.
     * A pesquisa ignora a diferença entre maiúscula e minúscula.
     * Se não for encontrado o filme, informar ao utilizador.
     */
    public static void searchMovie() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Filmes.csv");
            Scanner scanner = new Scanner(file);
            Scanner input = new Scanner(System.in);
            String nameMovie;
            boolean filmFound = false;

            System.out.println("\nCONSULTAR CARTAZ CINEMATOGRÁFICO");
            System.out.print("\nNome do filme: ");
            nameMovie = input.nextLine();

            while (scanner.hasNextLine()) {
                String[] itensLine = scanner.nextLine().split(";");
                if (nameMovie.equalsIgnoreCase(itensLine[1])) {
                    System.out.println("\nTítulo: " + itensLine[1]);
                    System.out.println("Realizador: " + itensLine[3]);
                    System.out.println("Ano: " + itensLine[4]);
                    System.out.println("Duração: " + itensLine[5] + " minutos");
                    System.out.println("Idade mínima: " + itensLine[6] + " anos");
                    System.out.println("Classificação: " + itensLine[7]);

                    filmFound = true;
                    break;
                }
            }
            if (!filmFound)
                System.out.println("O filme " + nameMovie + " não foi encontrado.");
        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        }
    }
}
