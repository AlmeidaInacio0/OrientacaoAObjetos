import java.time.LocalDate;

public class CarteiraEstudante {
    private String id;
    private LocalDate dataEmissao;
    private LocalDate dataVencimento;

    public CarteiraEstudante(String id, LocalDate dataEmissao, LocalDate dataVencimento) {
        this.id = id;
        this.dataEmissao = dataEmissao;
        this.dataVencimento = dataVencimento;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }
}
