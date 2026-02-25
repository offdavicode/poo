import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Pessoa titular = new Pessoa("Davi Wesley", "Rua Contorno Norte, 123", LocalDate.of(2023, 11, 27), "M", 250.0);
        ProfissionalDeSaude medico = new ProfissionalDeSaude();

        Contrato meuContrato = new Contrato(titular);

        Consulta c1 = new Consulta(titular, medico);
        meuContrato.registrarConsulta(c1);

        meuContrato.gerarFatura();

        System.out.println("Sistema de Plano de Saúde iniciado com sucesso!");
    }
}