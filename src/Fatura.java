import java.time.LocalDate;

public class Fatura {
    private LocalDate dataVencimento;
    private double percentualMulta;
    private double jurosPorDia;

    public Fatura(LocalDate dataVencimento, double percentualMulta, double jurosPorDia) {
        this.dataVencimento = dataVencimento;
        this.percentualMulta = percentualMulta;
        this.jurosPorDia = jurosPorDia;
    }
}