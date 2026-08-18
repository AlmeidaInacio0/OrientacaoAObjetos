import java.time.LocalDate;

public class AlunoEAD extends Aluno{

    private String login;
    private String senha;

    public AlunoEAD(String nome, int idade, LocalDate dataNascimento, String carteiraEstudante) {
        super(nome, idade, dataNascimento,  carteiraEstudante);
    }

    public void fazerLoginSistemaEAD(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }


    @Override
    public void fazerAvaliacao() {
        System.out.println("Fazendo a avaliação online");
    }
}
