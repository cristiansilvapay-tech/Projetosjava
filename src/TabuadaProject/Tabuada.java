import java.util.Scanner;

class ValidarNum {

    public static int ValidarEntradaNum(String Num1) {

        try {
            String EntradaValidada = Num1;
            return Integer.parseInt(EntradaValidada);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inválido");
        }
    }

    public static int ReceberEntrada(Scanner scanner) {
        while (true) {
            String entrada = scanner.nextLine().trim();

            if (entrada.isEmpty()) {
                System.out.print("Digite um número válido (ex.: 1,2,3,4,5 e etc...): ");
                continue;
            }

            try {
                return ValidarEntradaNum(entrada);
            } catch (IllegalArgumentException e) {
                System.out.print("Digite um número válido (ex.: 1,2,3,4,5 e etc...): ");
            }
        }
    }
}

public class Tabuada {
        public static void main (String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Digite um número: ");
            int Num = ValidarNum.ReceberEntrada(scanner);

            for (int i=1;i<11;i++) {
                int resultado = Num*i;
                System.out.println( Num + " x " + i + " = " + resultado);
            }

        }
    }
