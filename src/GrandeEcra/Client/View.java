package GrandeEcra.Client;

import GrandeEcra.GeneralLibrary;

public class View {
    /**
     * A função imprime integralmente o conteúdo do Cartaz.
     */
    public static void viewMoviePosters() {
        GeneralLibrary.printFile("ficheiros/txt/GrandeEcra_Cartaz.txt");
    }
}
