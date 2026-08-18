import java.io.IOException;
import java.time.LocalDate;

public class OrientaçãoAObjetos {

    public static void main(String[] args)throws Exception {
        AlunoEAD ead = new AlunoEAD("João", 22, LocalDate.now(), "XYZ1");
        AlunoPresencial presencial = new AlunoPresencial("Marcelo", 34, LocalDate.now(), 0, "XYZ2");

        aplicarAvaliacaoOnline(ead);
        aplicarAvaliacaoPresencial(presencial);
    }

    private static void aplicarAvaliacaoOnline(AlunoEAD a) {
        a.fazerAvaliacao();
    }
    private static void aplicarAvaliacaoPresencial(AlunoPresencial b) {
        b.fazerAvaliacao();
    }
}
