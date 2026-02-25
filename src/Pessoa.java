import java.time.LocalDate;

public class Pessoa {
    private String nome;
    private String endereco;
    private LocalDate dataNascimento;
    private String sexo;
    private double tarifa;

    public Pessoa(String nome, String endereco, LocalDate dataNascimento, String sexo, double tarifa) {
        this.nome = nome;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
        this.sexo = sexo;
        this.tarifa = tarifa;
    }

    public String getNome() { return nome; }
    public double getTarifa() { return tarifa; }
}