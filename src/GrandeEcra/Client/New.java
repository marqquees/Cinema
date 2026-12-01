package GrandeEcra.Client;

import java.util.Scanner;

public class New {
    /**
     * A função simular o registo de um novo cliente. Solicita o nome, contacto telefónico e o endereço eletrónico.
     * Apresentar a mensagem “Cliente inserido com sucesso” e os dados introduzidos.
     */
    public static void newCustomer() {
        Scanner input = new Scanner(System.in);
        String name, phone, e_mail;

        System.out.println("\nNOVO CLIENTE");
        System.out.print("\nNome: ");
        name = input.nextLine();

        System.out.print("Contacto telefónico: ");
        phone = input.nextLine();

        System.out.print("E-mail: ");
        e_mail = input.nextLine();

        System.out.println("\n" + name + " | " + phone + " | " + e_mail);
        System.out.println("Cliente inserido com sucesso!");
    }
}
