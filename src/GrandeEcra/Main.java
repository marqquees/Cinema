package GrandeEcra;

import GrandeEcra.Admin.MenuAdmin;
import GrandeEcra.Client.MenuClient;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MainMenu();
    }

    public static void MainMenu() {
        Scanner input = new Scanner(System.in);
        int option;

        try {
            do {
                System.out.println("\nGRANDE ECRÃ");
                System.out.println("\nGrandes histórias merecem um grande ecrã.");
                System.out.println("\n1. ADMINISTRADOR");
                System.out.println("2. CLIENTE");
                System.out.println("0. SAIR");

                System.out.print("\nDigite uma opção: ");
                option = input.nextInt();

                switch (option) {
                    case 1:
                        MenuAdmin.menuAdmin();
                        break;
                    case 2:
                        MenuClient.menuCustomer();
                        break;
                    case 0:
                        GeneralLibrary.exit();
                        System.exit(0);
                    default:
                        System.out.println("\nOpção inválida! Tente novamente.");
                        break;
                }
            } while (option != 1 && option != 2);

        } catch (InputMismatchException ex) {
            System.out.println("\nO tipo de dados inserido é inválido! Digite um número inteiro.");
        }
    }
}