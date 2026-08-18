import java.time.LocalDate;
import java.util.Scanner;

public abstract class Aluno {

    private final String nome;
    private int idade;
    private LocalDate dataNascimento;
    private CarteiraEstudante carteiraEstudante;



    public Aluno(String nome, int idade, LocalDate dataNascimento, String idCarteiraEstudante) {
        this.nome = nome;
        this.idade = idade;
        this.dataNascimento = dataNascimento;
        carteiraEstudante = new CarteiraEstudante(idCarteiraEstudante, LocalDate.now(), LocalDate.now());
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public CarteiraEstudante getCarteiraEstudante() {
        return carteiraEstudante;
    }

    public abstract void fazerAvaliacao();
}
