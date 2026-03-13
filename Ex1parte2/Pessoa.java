import java.util.Calendar;

public class Pessoa {

    private String nome;
    private String sobrenome;
    private Data dataNascimento;
    private double altura;
    private double peso;
    private double imc;

    public Pessoa(String nome, String sobrenome, Data dataNascimento, double altura, double peso) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public double getImc() {
        return imc;
    }

    public void calculaIMC() {
        imc = peso / (altura * altura);
    }

    public int calculaIdade() {

        Calendar hoje = Calendar.getInstance();

        int anoAtual = hoje.get(Calendar.YEAR);
        int mesAtual = hoje.get(Calendar.MONTH) + 1;
        int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);

        int idade = anoAtual - dataNascimento.getAno();

        if (mesAtual < dataNascimento.getMes() ||
            (mesAtual == dataNascimento.getMes() && diaAtual < dataNascimento.getDia())) {
            idade--;
        }

        return idade;
    }

    public String informaObesidade() {

        if (imc < 18.5) {
            return "Abaixo do peso";
        } 
        else if (imc < 25) {
            return "Peso normal";
        } 
        else if (imc < 30) {
            return "Sobrepeso";
        } 
        else if (imc < 35) {
            return "Obesidade Grau I";
        } 
        else if (imc < 40) {
            return "Obesidade Grau II";
        } 
        else {
            return "Obesidade Grau III";
        }
    }
}