import java.time.LocalDate;
import java.util.Scanner;

public class AlunoPresencial extends Aluno{

    private int numeroDeFaltas;

    public AlunoPresencial(String nome, int idade, LocalDate dataNascimento,  int numeroDeFaltas, String carteiraEstudante) {
        super(nome, idade, dataNascimento, carteiraEstudante);
        this.numeroDeFaltas = numeroDeFaltas;
    }

    //Justificar falta

    public void justificarFaltas(){
        if (numeroDeFaltas > 0){
            System.out.println("Você deseja perdoar a justificativa do aluno?\n Digite 1 somente para sim. Do contrario, digite qualquer outra tecla. \n");
            Scanner sc = new Scanner(System.in);

            int opcao = sc.nextInt();
            if (opcao == 1){
                numeroDeFaltas--;
                sc.close();
            }else {
                System.out.println("O aluno não tem falta");
            }
        }
    }

    public int getNumeroDeFaltas() {
        return numeroDeFaltas;
    }

    public void fazerAvaliacao() {
        System.out.println("Fazendo a avaliação presencial");
    }
}
