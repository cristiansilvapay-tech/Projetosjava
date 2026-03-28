import java.util.Scanner;

class ValidarEntrada {

    public static String cleanEntrada(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace(",", ".");
    }

    // Tenta converter primeiro para int, depois para double
    public static Number converterNumero(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Valor inválido.");
        }

        String valorNormalizado = cleanEntrada(valor.trim());

        try {
            // Primeiro tenta converter para inteiro
            return Integer.parseInt(valorNormalizado);
        } catch (NumberFormatException e1) {
            try {
                // Se falhar, tenta converter para double
                return Double.parseDouble(valorNormalizado);
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Valor inválido.");
            }
        }
    }

    public static Number lerNumero(Scanner scanner) {
        while (true) {
            System.out.print("Digite um número: ");
            String entrada = scanner.nextLine().trim();

            try {
                return converterNumero(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println("Digite um número válido (ex: 1, 2 ou 3,5)");
            }
        }
    }

}
public class Calculadora {

    private static String formatarNumero(double valor) {
        if (valor == (int) valor) {
            return String.valueOf((int) valor);
        } else {
            return String.format("%.2f", valor);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("""
            ╔══════════════════════════╗
            ║     CALCULADORA JAVA     ║
            ╚══════════════════════════╝
            """);

        Number num1 = ValidarEntrada.lerNumero(scanner);
        Number num2 = ValidarEntrada.lerNumero(scanner);

        double n1 = num1.doubleValue();
        double n2 = num2.doubleValue();

        System.out.println("""
            Números salvos e aceitos!
            Escolha um operador:
             1 - Subtração (-)
             2 - Adição (+)
             3 - Multiplicação (x)
             4 - Divisão (/)
            """);

        System.out.print("Escolha o número do operador desejado: ");

        int operador;

        while (true) {
            try {
                operador = Integer.parseInt(scanner.nextLine());
                break; // sai do loop se der certo
            } catch (NumberFormatException e) {
                System.out.println("""
            Escolha um operador:
             1 - Subtração (-)
             2 - Adição (+)
             3 - Multiplicação (x)
             4 - Divisão (/)
            """);
                System.out.print("Valor invalido! Digite uma das opções acima: ");
            }
        }

        double resultado;

        switch (operador) {
            case 1:
                resultado = n1 - n2;
                System.out.println("RESULTADO: "
                        + formatarNumero(n1) + " - "
                        + formatarNumero(n2) + " = "
                        + formatarNumero(resultado));
                break;

            case 2:
                resultado = n1 * n2;
                System.out.println("RESULTADO: "
                        + formatarNumero(n1) + " x "
                        + formatarNumero(n2) + " = "
                        + formatarNumero(resultado));
                break;

            case 3:
                resultado = n1 * n2;
                System.out.println("RESULTADO: "
                        + formatarNumero(n1) + " x "
                        + formatarNumero(n2) + " = "
                        + formatarNumero(resultado));
                break;

            case 4:
                if (n2 == 0||n1 == 0) {
                    System.out.println("Não é possível dividir por zero.");
                } else {
                    resultado = n1 / n2;
                    System.out.println("RESULTADO: "
                            + formatarNumero(n1) + " x "
                            + formatarNumero(n2) + " = "
                            + formatarNumero(resultado));
                }
                break;

            default:
                System.out.println("Seleção inválida!");
        }

        scanner.close();
    }

}
