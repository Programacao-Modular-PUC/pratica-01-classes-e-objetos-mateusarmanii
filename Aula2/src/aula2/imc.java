
import java.util.Scanner;
import java.util.Calendar;

public class imc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pessoa[] pessoas = new Pessoa[1];
        int totalCadastrados = 0;

        System.out.println("=== SISTEMA DE CADASTRO E IMC ===");

        for (int i = 0; i < 10; i++) {
            System.out.println("\n--- Realizando Cadastro " + (i + 1) + " ---");

            System.out.print("Digite o nome: ");
            String nome = input.nextLine();

            System.out.print("Digite o sobrenome: ");
            String sobrenome = input.nextLine();

            if (i > 0) {
                String nomeCompletoAtual = nome + sobrenome;
                String nomeCompletoAnterior = pessoas[i - 1].getNome() + pessoas[i - 1].getSobrenome();

                if (nomeCompletoAtual.equalsIgnoreCase(nomeCompletoAnterior)) {
                    System.out.println("Nome repetido detectado! Encerrando a fase de cadastros...");
                    break;
                }
            }

            System.out.print("Digite o dia de nascimento: ");
            int dia = input.nextInt();

            System.out.print("Digite o mês de nascimento: ");
            int mes = input.nextInt();

            System.out.print("Digite o ano de nascimento: ");
            int ano = input.nextInt();

            System.out.print("Digite a altura (ex: 1,75 ou 1.75 dependendo do seu sistema): ");
            double altura = input.nextDouble();

            System.out.print("Digite o peso (ex: 70,5 ou 70.5): ");
            double peso = input.nextDouble();

            input.nextLine(); //limpando buffer

            Data dataNasc = new Data(dia, mes, ano);
            pessoas[i] = new Pessoa(nome, sobrenome, dataNasc, altura, peso);

            pessoas[i].CalcularIMC();
            totalCadastrados++;
        }

        for (int i = 0; i < totalCadastrados; i++) {
            System.out.println("\nCadastro " + (i + 1) + ":");
            System.out.println("Nome completo: " + pessoas[i].getNome() + " " + pessoas[i].getSobrenome());

            System.out.println("Nome de referência: " + pessoas[i].getSobrenome() + ", " + pessoas[i].getNome().toUpperCase());

            System.out.println("Idade: " + pessoas[i].calculaIdade());
            System.out.println("Peso: " + pessoas[i].getPeso());
            System.out.println("Altura: " + pessoas[i].getAltura());
            System.out.printf("IMC: %.2f\n", pessoas[i].getImc());
            System.out.println("Classificação: " + pessoas[i].informaObesidade());
        }

        input.close();
    }

    public static class Data {

        private int dia, mes, ano;

        public Data(int dia, int mes, int ano) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }

        public int getDia() {
            return dia;
        }

        public void setDia(int dia) {
            this.dia = dia;
        }

        public int getMes() {
            return mes;
        }

        public void setMes(int mes) {
            this.mes = mes;
        }

        public int getAno() {
            return ano;
        }

        public void setAno(int ano) {
            this.ano = ano;
        }
    }

    public static class Pessoa {

        private String nome, sobrenome;
        private double altura, peso, imc;
        private Data dataNascimento;

        public Pessoa(String nome, String sobrenome, Data dataNascimento, double altura, double peso) {
            this.nome = nome;
            this.sobrenome = sobrenome;
            this.dataNascimento = dataNascimento;
            this.altura = altura;
            this.peso = peso;
            this.imc = 0;
        }

        public int calculaIdade() {
            Calendar hoje = Calendar.getInstance();
            int anoAtual = hoje.get(Calendar.YEAR);
            int mesAtual = hoje.get(Calendar.MONTH) + 1;
            int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);

            int idadeCalculada = anoAtual - this.dataNascimento.getAno();

            if (mesAtual < this.dataNascimento.getMes()
                    || (mesAtual == this.dataNascimento.getMes() && diaAtual < this.dataNascimento.getDia())) {
                idadeCalculada--;
            }

            return idadeCalculada;
        }

        public void CalcularIMC() {
            this.imc = this.peso / Math.pow(this.altura, 2);
        }

        public String informaObesidade() {
            if (imc < 18.5) {
                return "Abaixo do Peso";
            } else if (imc < 25) {
                return "Peso Normal";
            } else if (imc < 30) {
                return "Sobrepeso";
            } else {
                return "Obesidade";
            }
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getSobrenome() {
            return sobrenome;
        }

        public void setSobrenome(String sobrenome) {
            this.sobrenome = sobrenome;
        }

        public double getAltura() {
            return altura;
        }

        public void setAltura(double altura) {
            this.altura = altura;
        }

        public double getPeso() {
            return peso;
        }

        public void setPeso(double peso) {
            this.peso = peso;
        }

        public double getImc() {
            return imc;
        }

        public void setImc(double imc) {
            this.imc = imc;
        }

        public Data getDataNascimento() {
            return dataNascimento;
        }

        public void setDataNascimento(Data dataNascimento) {
            this.dataNascimento = dataNascimento;
        }
    }
}
