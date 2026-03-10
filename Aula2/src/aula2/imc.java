import java.util.Scanner;

public static void main(String[] args) {

    Scanner input = new Scanner(System.in); //DECLARANDO TECLADO;

    System.out.println("Digite o seu nome: ");
    String nome = input.nextLine();

    System.out.println("Digite o seu sobrenome: ");
    String sobrenome = input.nextLine();

    System.out.println("Digite a idade: ");
    double idade = input.nextDouble();

    System.out.println("Digite a altura: ");
    double altura = input.nextDouble();

    System.out.println("Digite o peso: ");
    double peso = input.nextDouble();

    Pessoa pUser = new Pessoa(nome, sobrenome, idade, altura, peso, 0);

    pUser.CalcularIMC();

    System.out.println("IMC: " + pUser.getImc());
    System.out.printf("Seu STATUS: %s", pUser.informaObesidade());

}


public static class Pessoa {

    String nome, sobrenome;
    double altura, peso, imc = 0, idade;

    public Pessoa(String nome, String sobrenome, double idade, double altura, double peso, double imc) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        this.imc = imc;
    }


    public void CalcularIMC() {

        this.imc = this.peso / Math.pow(this.altura, 2);

    } //MÉTODO PARA CALCULAR IMC;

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

    public String getSobrenome() {
        return sobrenome;
    }

    public double getIdade() {
        return idade;
    }

    public double getImc() {
        return imc;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setIdade(double idade) {
        this.idade = idade;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}

