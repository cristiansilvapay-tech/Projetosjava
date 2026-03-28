import java.text.Normalizer;
import java.util.*;
import java.util.regex.Pattern;

public class Forca {

    // Desenhos do boneco para cada número de erros (0..6)
    private static final String[] FORCA_STATES = {
            "+---+\n|   |\n    |\n    |\n    |\n    |\n========",
            "+---+\n|   |\nO   |\n    |\n    |\n    |\n========",
            "+---+\n|   |\nO   |\n|   |\n    |\n    |\n========",
            "+---+\n|   |\nO   |\n/|   |\n    |\n    |\n========",
            "+---+\n|   |\nO   |\n/|\\  |\n    |\n    |\n========",
            "+---+\n|   |\nO   |\n/|\\  |\n/    |\n    |\n========",
            "+---+\n|   |\nO   |\n/|\\  |\n/ \\  |\n    |\n========"
    };

    // Palavras com acentos possíveis
    private static final List<String> PALAVRAS = Arrays.asList(
            "computação", "programação", "algoritmo", "java", "variável", "função",
            "estrutura", "hospital", "faturamento", "autorização", "paciente",
            "interface", "exceção", "orientação", "objeto", "coleção",
            "internet", "rede", "banco", "dados", "memória", "processador",
            "tabela", "consulta", "rotina", "sistema", "controle", "financeiro"
    );

    private static final int MAX_ERROS = FORCA_STATES.length - 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();

        System.out.println("=== Jogo da Forca (Java) ===");
        System.out.println("Dica: você pode digitar uma letra OU chutar a palavra inteira.");
        System.out.println("Boa sorte!\n");

        boolean jogarNovamente;
        do {
            String palavraOriginal = PALAVRAS.get(rng.nextInt(PALAVRAS.size()));
            jogarUmaPartida(sc, palavraOriginal);

            System.out.print("\nDeseja jogar novamente? (s/n): ");
            jogarNovamente = lerSimNao(sc);
            System.out.println();
        } while (jogarNovamente);

        System.out.println("Obrigado por jogar! Até a próxima.");
        sc.close();
    }

    private static void jogarUmaPartida(Scanner sc, String palavraOriginal) {
        String palavraNormalizada = normalizar(palavraOriginal);
        Set<Character> letrasTentadas = new LinkedHashSet<Character>();
        int erros = 0;

        while (erros < MAX_ERROS) {
            System.out.println(FORCA_STATES[erros]);
            String exibicao = gerarMascara(palavraOriginal, palavraNormalizada, letrasTentadas);
            System.out.println("Palavra: " + exibicao);
            System.out.println("Erros: " + erros + "/" + MAX_ERROS);
            System.out.println("Letras tentadas: " + letrasTentadas);

            if (!exibicao.contains("_")) {
                System.out.println("\nParabéns! Você venceu! A palavra era: " + palavraOriginal);
                return;
            }

            System.out.print("\nDigite uma letra ou chute a palavra: ");
            String entrada = sc.nextLine().trim().toLowerCase();

            if (entrada.isEmpty()) continue;

            if (entrada.length() > 1) {
                if (normalizar(entrada).equals(palavraNormalizada)) {
                    System.out.println("\nChute certeiro! A palavra era: " + palavraOriginal);
                    return;
                } else {
                    System.out.println("Chute errado!");
                    erros++;
                }
            } else {
                char letra = normalizar(entrada).charAt(0);

                if (letrasTentadas.contains(letra)) {
                    System.out.println("Você já tentou essa letra!");
                    continue;
                }

                letrasTentadas.add(letra);

                if (palavraNormalizada.indexOf(letra) >= 0) {
                    System.out.println("Boa! A letra '" + entrada + "' existe na palavra.");
                } else {
                    System.out.println("A letra '" + entrada + "' não existe.");
                    erros++;
                }
            }
        }

        System.out.println(FORCA_STATES[MAX_ERROS]);
        System.out.println("\nGame Over! Você foi enforcado.");
        System.out.println("A palavra era: " + palavraOriginal);
    }

    private static String gerarMascara(String original, String normalizada, Set<Character> tentadas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < original.length(); i++) {
            char cNormal = normalizada.charAt(i);
            if (tentadas.contains(cNormal) || !Character.isLetter(cNormal)) {
                sb.append(original.charAt(i));
            } else {
                sb.append("_");
            }
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private static String normalizar(String str) {
        if (str == null) return "";
        String nfdNormalizedString = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(nfdNormalizedString).replaceAll("").toLowerCase();
    }

    private static boolean lerSimNao(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("s")) return true;
            if (s.equals("n")) return false;
            System.out.print("Por favor, digite 's' para sim ou 'n' para não: ");
        }
    }
}