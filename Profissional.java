import java.util.ArrayList;
import java.util.List;

public abstract class Profissional extends Pessoa {
    private String especialidade;
    private String registroProfissional;
    private double valorConsulta;
    
    private List<HorarioDisponivel> horariosDisponiveis;

    public Profissional(String nome, String cpf, String especialidade, String registroProfissional, double valorConsulta) {
        super(nome, cpf, null, null);
        this.especialidade = especialidade;
        this.registroProfissional = registroProfissional;
        this.valorConsulta = valorConsulta;
        this.horariosDisponiveis = new ArrayList<>();
    }

    public String getEspecialidade() { return especialidade; }
    public String getRegistroProfissional() { return registroProfissional; }
    public double getValorConsulta() { return valorConsulta; }

    protected void registrarLogEspecialidade(String mensagem) {
        System.out.println("[LOG CLÍNICO - " + getNome() + "]: " + mensagem);
    }

    public abstract void registrarEspecifico(Atendimento atendimento);
}