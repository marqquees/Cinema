package GrandeEcra.Client;

import GrandeEcra.GeneralLibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Recommend {
    /**
     * Esta função solicita a idade do cliente, o género preferido, o tempo disponível em minutos e
     * o ano mínimo de lançamento pretendido.
     * Apresenta os três filmes elegíveis com maior pontuação, indicando título, género, duração, classificação e
     * pontos obtidos.
     * Em caso de empate, prioriza a classificação do filme e, persistindo o empate, o título por ordem alfabética.
     * Se existirem menos de três filmes elegíveis, apresentar apenas os existentes; se não existir nenhum,
     * informa ao cliente. A duração e o ano são critérios de pontuação, não de exclusão.
     */
    public static void recommendFilm() {
        try {
            File file = new File("ficheiros/csv/GrandeEcra_Filmes.csv");
            Scanner scanner = new Scanner(file);

            int quantityFilm = GeneralLibrary.quantityLine(file);
            String[] titles = new String[quantityFilm];
            String[] genders = new String[quantityFilm];
            int[] durations = new int[quantityFilm];
            float[] ratings = new float[quantityFilm];
            int[] scores = new int[quantityFilm];

            Scanner input = new Scanner(System.in);

            System.out.println("\nRECOMENDAR FILMES");
            System.out.print("\nIdade: ");
            int customerAge = input.nextInt();
            input.nextLine();

            System.out.print("Género: ");
            String preferredGender = input.nextLine();

            System.out.print("Tempo disponível (minutos): ");
            int timeAvailable = input.nextInt();

            System.out.print("Ano mínimo de lançamento: ");
            int minimumYear = input.nextInt();

            int countEligible = 0;
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                String[] items = scanner.nextLine().split(";");

                String title = items[1];
                String gender = items[2];
                int year = Integer.parseInt(items[4]);
                int duration = Integer.parseInt(items[5]);
                int minimumAge = Integer.parseInt(items[6]);
                float rating = Float.parseFloat(items[7]);
                int score = 0;

                // Regra de Exclusão.
                if (customerAge >= minimumAge) {
                    // Corresponde ao género preferido.
                    if (gender.equalsIgnoreCase(preferredGender)) score += 30;
                    // Duração inferior ou igual ao tempo disponível.
                    if (duration <= timeAvailable) score += 20;
                    // Ano igual ou superior ao ano mínimo pretendido.
                    if (year >= minimumYear) score += 10;
                    // Classificação igual ou superior a 8.
                    if (rating >= 8) score += 20;
                    // Classificação igual ou superior a 9.
                    if (rating >= 9) score += 10;

                    titles[countEligible] = title;
                    genders[countEligible] = gender;
                    durations[countEligible] = duration;
                    ratings[countEligible] = rating;
                    scores[countEligible] = score;

                    countEligible++;
                } else if (countEligible == 0) {
                    System.out.println("\nNão foi encontrado nenhum filme elegível para os critérios inseridos.");
                    return;
                }
            }

            // Ordenação.
            for (int i = 0; i < countEligible - 1; i++) {
                int maxIndex = i;
                for (int j = i + 1; j < countEligible; j++) {
                    // Maior pontuação.
                    if (scores[j] > scores[maxIndex]) maxIndex = j;
                        // Maior classificação.
                    else if (scores[j] == scores[maxIndex]) {
                        if (ratings[j] > ratings[maxIndex]) maxIndex = j;
                            // Ordem alfabética do título.
                        else if (ratings[j] == ratings[maxIndex])
                            if (titles[j].compareToIgnoreCase(titles[maxIndex]) < 0) maxIndex = j;
                    }
                }

                // Troca sincronizada de todos os atributos dos Filmes.
                if (maxIndex != i) {
                    // Trocar Pontos.
                    int tempScores = scores[i];
                    scores[i] = scores[maxIndex];
                    scores[maxIndex] = tempScores;

                    // Trocar Classificação.
                    float tempClass = ratings[i];
                    ratings[i] = ratings[maxIndex];
                    ratings[maxIndex] = tempClass;

                    // Trocar Título.
                    String tempTitle = titles[i];
                    titles[i] = titles[maxIndex];
                    titles[maxIndex] = tempTitle;

                    // Trocar Género.
                    String tempGender = genders[i];
                    genders[i] = genders[maxIndex];
                    genders[maxIndex] = tempGender;

                    // Trocar Duração.
                    int tempDuration = durations[i];
                    durations[i] = durations[maxIndex];
                    durations[maxIndex] = tempDuration;
                }
            }

            // Exibir o Top 3 (ou menos, se existirem menos elegíveis).
            int limit = Math.min(3, countEligible);
            for (int i = 0; i < limit; i++) {
                System.out.println("\nPosição " + (i + 1));
                System.out.println("Título: " + titles[i]);
                System.out.println("Género: " + genders[i]);
                System.out.println("Duração: " + durations[i] + " minutos");
                System.out.println("Classificação: " + ratings[i] + "/10");
                System.out.println("Pontuação: " + scores[i] + " pontos");
            }
        } catch (FileNotFoundException ex) {
            System.out.println("O respetivo ficheiro não foi encontrado.");
        } catch (InputMismatchException ex) {
            System.out.println("O tipo de dados é inválido neste contexto! Digite um valor numérico.");
        }
    }
}
