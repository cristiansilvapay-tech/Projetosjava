package AprovaçãoAlunos.Project;

import java.util.Scanner;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


class ValidatorNota {

    public static String normalizarNumero(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace(",",".");
    }
    public static double ConverterParaDouble(String valor) {
        try {
            String valorNormalizado = normalizarNumero(valor);
            return Double.parseDouble(valorNormalizado);
        }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inválido para número decimal.");
        }
    }
    public static double lerDouble(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.println("Digite um número válido (ex.: 7,5 ou 7.5): ");
                continue;
            }

            try {
                return ConverterParaDouble(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println("Digite um número válido (ex.: 7,5 ou 7.5): ");
            }
        }
    }
}
class NomeValidator {

    private static final Set<String> PALAVROES = new HashSet<>(
            Arrays.asList("cu", "buceta", "merda", "porra")
    );

    public static String lerNomeValido(Scanner scanner) {

        String nome;

        while (true) {

            System.out.println("Olá Usuário! Bem vindo ao sistema Calculadora de notas escolares!");
            System.out.print("Para começar, por gentileza, nos informe o seu Nome: ");
            nome = scanner.nextLine().trim();

            try {
                validarNome(nome);
                return formatarNome(nome);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
    class ValidadorNota {

        public static String normalizarNumero(String valor) {
            if (valor == null) {
                return "";
            }
            return valor.replace(",",".");
        }
        public static double ConverterParaDouble(String valor) {
            try {
                String valorNormalizado = normalizarNumero(valor);
                return Double.parseDouble(valorNormalizado);
            }
            catch (NumberFormatException e) {
                throw new IllegalArgumentException("Valor inválido para número decimal.");
            }
        }
        public static double lerDouble(Scanner scanner) {
            while (true) {
                String entrada = scanner.nextLine().trim();

                if (entrada.isEmpty()) {
                    System.out.println("Digite um número válido (ex.: 7,5 ou 7.5): ");
                    continue;
                }

                try {
                    return ConverterParaDouble(entrada);
                } catch (IllegalArgumentException e) {
                    System.out.println("Digite um número válido (ex.: 7,5 ou 7.5): ");
                }
            }
        }
    }
    class CalculadoraNota {

        private double a1;
        private double a2;
        private double a3;
        private double notaFinal;

        public CalculadoraNota(double ava1nota1, double ava1nota2, double a2, double a3) {
            this.a1 = (ava1nota1 + ava1nota2) / 2.0;
            this.a2 = a2;
            this.a3 = a3;
        }

        public void calcularNotaFinal() {

            double notaProva = Math.max(a2, a3);

            // Regra oficial do enunciado
            if (a1 > 0 && notaProva >= 5) {
                notaFinal = (a1 * 0.4) + (notaProva * 0.6);
            } else {
                notaFinal = ((a1 * 0.4) + (notaProva * 0.6)) / 2.0;
            }
        }

        public double getNotaFinal() {
            return Math.round(notaFinal * 100.0) / 100.0; // 2 casas decimais
        }

        public String getResultado() {
            return notaFinal >= 6.0 ? "APROVADO" : "REPROVADO";
        }

        public double getA1() {
            return Math.round(a1 * 100.0) / 100.0;
        }
    }
    private static void validarNome(String nome) {

        if (nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode estar vazio.");
        }

        // Permite primeiro nome ou primeiro + segundo
        if (!nome.matches("\\p{L}+(\\s\\p{L}+)?")) {
            throw new IllegalArgumentException(
                    "Digite apenas primeiro nome ou primeiro e segundo nome, somente com letras.");
        }

        String[] partes = nome.split("\\s+");

        for (String parte : partes) {
            if (parte.length() < 2) {
                throw new IllegalArgumentException("Cada nome deve ter pelo menos 2 letras.");
            }
        }

        // Remove acento para verificar palavrão
        String nomeNormalizado = Normalizer
                .normalize(nome, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase();

        for (String palavrao : PALAVROES) {
            if (nomeNormalizado.contains(palavrao)) {
                throw new IllegalArgumentException("Nome inválido. Insira um nome verdadeiro.");
            }
        }
    }

    // Formata: Primeira letra maiúscula
    private static String formatarNome(String nome) {
        String[] partes = nome.toLowerCase().split("\\s+");
        StringBuilder nomeFormatado = new StringBuilder();

        for (String parte : partes) {
            nomeFormatado.append(
                    parte.substring(0, 1).toUpperCase()
                            + parte.substring(1)
            ).append(" ");
        }

        return nomeFormatado.toString().trim();
    }
}
class ProvaSubstituta {

    public static boolean Validarprova (Scanner scanner) {

        while (true) {
            System.out.print("Você fez a prova substituta? (S/N): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("S")) {
                return true;
            }
            else if (input.equalsIgnoreCase("N")) {
                return false;
            }
            else {
                System.out.println("Valor inválido, informe somente S ou N.");
            }

        }


    }

}
class CalculadoraNota {

    private double a1;
    private double a2;
    private double a3;
    private double notaFinal;

    public CalculadoraNota(double ava1nota1, double ava1nota2, double a2, double a3) {
        this.a1 = (ava1nota1 + ava1nota2) / 2.0;
        this.a2 = a2;
        this.a3 = a3;
    }

    public void calcularNotaFinal() {

        double notaProva = Math.max(a2, a3);

        if (a1 > 0 && notaProva >= 5) {
            notaFinal = (a1 * 0.4) + (notaProva * 0.6);
        } else {
            notaFinal = ((a1 * 0.4) + (notaProva * 0.6)) / 2.0;
        }
    }

    public double getNotaFinal() {
        return Math.round(notaFinal * 100.0) / 100.0;
    }

    public String getResultado() {
        return notaFinal >= 6.0 ? "APROVADO" : "REPROVADO";
    }

    public double getA1() {
        return Math.round(a1 * 100.0) / 100.0;
    }
}
public class aprovacaoAlunos {

    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nome = NomeValidator.lerNomeValido(scanner);

        System.out.println("Ebaaaa! Seu nome foi aceito usuário " + nome + ", Agora podemos continuar!");
        System.out.println("Para darmos continuidade informe suas notas do trimestre nos campos abaixo.");
        System.out.print("Nota AVA1 - Avaliação 1: ");
        double ava1nota1 = ValidatorNota.lerDouble(scanner);

        System.out.print("Nota AVA1 - Avaliação 2: ");
        double ava1nota2 = ValidatorNota.lerDouble(scanner);

        System.out.print("Nota AVA2 (Prova Regular): ");
        double a2 = ValidatorNota.lerDouble(scanner);

        boolean ProvaSub = ProvaSubstituta.Validarprova(scanner);

        double a3;
        if (ProvaSub == true) {
            System.out.print("Nota AVA3 (Substitutiva): ");
            a3 = ValidatorNota.lerDouble(scanner);
        }
        else {
            a3 = 0;
        }

        CalculadoraNota calculadora = new CalculadoraNota(ava1nota1, ava1nota2, a2, a3);

        calculadora.calcularNotaFinal();

        System.out.println("\nMédia A1: " + calculadora.getA1());
        System.out.println("Nota Final Ponderada: " + calculadora.getNotaFinal());
        System.out.println("Resultado: " + calculadora.getResultado());

        if (calculadora.getResultado().equals("APROVADO")) {
            System.out.println("Parabéns pela sua aprovação " + nome + "!!" );
        }
        else {
            System.out.println("Nós lamentamos a sua reprovação" + nome + "...");
        }
        scanner.close();
    }

}
