package GrandeEcra.Admin;

import GrandeEcra.GeneralLibrary;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Consult {
    /**
     * Apresentar um submenu com os nove ficheiros do projeto e permite selecionar cada um deles.
     * Imprime o conteúdo integral do ficheiro escolhido, incluindo o cabeçalho quando existir.
     * O ficheiro de autenticação é exclusivamente de consulta ADMIN.
     */
    public static void consultFile() {
        try {
            Scanner input = new Scanner(System.in);

            System.out.println("\nCONSULTAR FICHEIROS");
            System.out.println("\n1. GrandeEcra_AdminLogin.csv");
            System.out.println("2. GrandeEcra_Bilhetes.csv");
            System.out.println("3. GrandeEcra_Filmes.csv");
            System.out.println("4. GrandeEcra_Quiz.csv");
            System.out.println("5. Sala_Mar.csv");
            System.out.println("6. Sala_Sol.csv");
            System.out.println("7. Sala_Terra.csv");
            System.out.println("8. GrandeEcra_Cartaz.txt");
            System.out.println("9. GrandeEcra_Copyright.txt");

            System.out.print("\nOpção: ");
            int option = input.nextInt();
            System.out.println();

            switch (option) {
                case 1:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_AdminLogin.csv");
                    break;
                case 2:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Bilhetes.csv");
                    break;
                case 3:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Filmes.csv");
                    break;
                case 4:
                    GeneralLibrary.printFile("ficheiros/csv/GrandeEcra_Quiz.csv");
                    break;
                case 5:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Mar.csv");
                    break;
                case 6:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Sol.csv");
                    break;
                case 7:
                    GeneralLibrary.printFile("ficheiros/csv/Sala_Terra.csv");
                    break;
                case 8:
                    GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Cartaz.txt");
                    break;
                case 9:
                    GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Copyright.txt");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }
}
