import java.util.ArrayList;
import java.util.List;

public class Contrato {
    private Pessoa titular;
    private List<Pessoa> dependentes = new ArrayList<>();
    private List<Fatura> faturas = new ArrayList<>();
    private List<Consulta> consultas = new ArrayList<>();
    private List<Exame> exames = new ArrayList<>();

    public Contrato(Pessoa titular) {
        this.titular = titular;
    }

    public void incluirDependente(Pessoa p) {
        this.dependentes.add(p);
    }

    public void registrarConsulta(Consulta c) {
        this.consultas.add(c);
    }

    public void registrarExame(Exame e) {
        this.exames.add(e);
    }

    public void gerarFatura() {
        System.out.println("Fatura gerada para o titular: " + titular.getNome());
    }

    public void reajustarTarifas() {
        System.out.println("Reajustando tarifas...");
    }
}