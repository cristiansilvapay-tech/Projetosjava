import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.Period;
import java.util.Scanner;


class DadosNascimento {
    private LocalDate dataNascimento;
    private int idade;

    public DadosNascimento(LocalDate dataNascimento, int idade) {
        this.dataNascimento = dataNascimento;
        this.idade = idade;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public int getIdade() {
        return idade;
    }
}

class ValidadorDataNascimento {

    public static DadosNascimento validarDataNascimento(Scanner scanner) {

        String entrada;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {

            System.out.println("""
            ╔══════════════════════════╗
            ║     Seção de Cadastro    ║
            ╚══════════════════════════╝""");
            System.out.print("Data de Nascimento: ");

            entrada = scanner.nextLine().trim();

            if (!entrada.matches("\\d{8}")) {
                System.out.println("Formato inválido!\nDigite exatamente 8 correspondente a sua data da nascimento.");
                continue;
            }

            try {

                String dataFormatada = new String(
                        entrada.substring(0, 2) + "/" +
                                entrada.substring(2, 4) + "/" +
                                entrada.substring(4, 8)
                );

                LocalDate dataNascimento = LocalDate.parse(dataFormatada, formatter);
                LocalDate hoje = LocalDate.now();

                if (dataNascimento.isAfter(hoje)) {
                    System.out.println("Data não pode ser no futuro!");
                    continue;
                }

                int idade = Period.between(dataNascimento, hoje).getYears();

                if (idade <= 0 || idade > 120) {
                    System.out.println("Idade inválida!");
                    continue;
                }

                return new DadosNascimento(dataNascimento, idade);

            } catch (DateTimeParseException e) {
                System.out.println("Data inválida!");
            }
        }
    }
}



class  Validador {


    public static String validarNome(Scanner scanner) {

        String nome;

        while (true) {

            System.out.println("""
            ╔══════════════════════════╗
            ║     Seção de Cadastro    ║
            ╚══════════════════════════╝""");
            System.out.print("Nome: ");
            nome = scanner.nextLine().trim();

            if (nome.matches("^[a-zA-ZÀ-ú]+(?:\\s+[a-zA-ZÀ-ú]+)+$")) {
                return nome;
            }
            else {
                System.out.println("Nome invalido!");
            }

        }

    }
    public static String validarEmail(Scanner scanner) {

        String Email;

        while (true) {

            System.out.println("""
            ╔══════════════════════════╗
            ║     Seção de Cadastro    ║
            ╚══════════════════════════╝""");
            System.out.print("Email: ");
            Email = scanner.nextLine().trim();

            if (Email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                return Email;
            }
            else {
                System.out.println("E-mail invalido!");
            }

        }

    }

}


public class Validar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        String nomeUsuario = Validador.validarNome(sc);
        String email = Validador.validarEmail(sc);
        DadosNascimento dados = ValidadorDataNascimento.validarDataNascimento(sc);
        String maioridade;
        if (dados.getIdade()>18) {
            maioridade = "Maior de idade";
        }
        else {
           maioridade = "Menor de idade";
        }

        System.out.println("""
            ╔══════════════════════════╗
            ║    Cadastro Realizado    ║
            ╚══════════════════════════╝""");
        System.out.println("Nome: " + nomeUsuario );
        System.out.println("E-mail: " + email);
        System.out.println("Data de Nascimento: " + dados.getDataNascimento());
        System.out.println("Idade: " + dados.getIdade());
        System.out.println(maioridade);




    }


}