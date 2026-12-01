package GrandeEcra.Admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Administrator {
    /**
     * Esta função verifica se o utilizador tem a permissão para acessar o menu de Administrador.
     *
     * @return true se os dados inseridos estiverem corretos e false se não estiverem.
     */
    public static boolean isAdministrator() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_AdminLogin.csv");
            Scanner scanner = new Scanner(file);
            Scanner input = new Scanner(System.in);
            String userName, password;

            System.out.println("\nADMINISTRADOR");
            System.out.print("\nNome do Usuário: ");
            userName = input.nextLine();

            System.out.print("Senha: ");
            password = input.nextLine();

            while (scanner.hasNextLine()) {
                String[] itensLine = scanner.nextLine().split(";");
                if (userName.equals(itensLine[0]) && password.equals(itensLine[1]))
                    return true;
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Ficheiro não encontrado.");
        }
        return false;
    }
}
