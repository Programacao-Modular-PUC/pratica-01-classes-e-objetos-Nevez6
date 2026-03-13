import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Pessoa[] pessoas = new Pessoa[10];

        for (int i = 0; i < 10; i++) {

            System.out.println("digite o nome:");
            String nome = sc.nextLine();

            System.out.println("digite o sobrenome:");
            String sobrenome = sc.nextLine();

            if (i > 0) {
                if (nome.equals(pessoas[i - 1].getNome()) &&
                    sobrenome.equals(pessoas[i - 1].getSobrenome())) {
                    break;
                }
            }

            System.out.println("digite a data de nascimento (dd/mm/aaaa):");
            String data = sc.nextLine();

            String[] partes = data.split("/");

            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int ano = Integer.parseInt(partes[2]);

            Data dataNascimento = new Data(dia, mes, ano);

            System.out.println("digite a altura:");
            double altura = sc.nextDouble();

            System.out.println("digite o pesoo:");
            double peso = sc.nextDouble();
            sc.nextLine();

            pessoas[i] = new Pessoa(nome, sobrenome, dataNascimento, altura, peso);
        }

        System.out.println();

        for (int i = 0; i < pessoas.length; i++) {

            if (pessoas[i] == null) {
                break;
            }

            Pessoa p = pessoas[i];

            p.calculaIMC();

            System.out.println("Cadastro " + (i + 1) + ":");

            System.out.println("Nome completo: " + p.getNome() + " " + p.getSobrenome());

            System.out.println("Nome de referência: "
                    + p.getSobrenome() + ", " + p.getNome().toUpperCase());

            System.out.println("Idade: " + p.calculaIdade());

            System.out.println("Peso: " + p.getPeso());

            System.out.println("Altura: " + p.getAltura());

            System.out.println("IMC: " + p.getImc());

            System.out.println("Classificação: " + p.informaObesidade());

            System.out.println();
        }

        sc.close();
    }
}