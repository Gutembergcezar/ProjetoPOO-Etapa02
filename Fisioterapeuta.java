public class Fisioterapeuta extends Profissional {
    private int totalSessoesPrevistas;

    public Fisioterapeuta(String nome, String cpf, String registro, double valor, int sessoes) {
        super(nome, cpf, "fisioterapia", registro, valor);
        this.totalSessoesPrevistas = sessoes;
    }

    @Override
    public void registrarEspecifico(Atendimento atendimento) {
        registrarLogEspecialidade("Registrando acompanhamento de sessões.");
        atendimento.adicionarObservacao("Sessão registrada. Total previsto: " + this.totalSessoesPrevistas);
    }

    @Override
    public void exibirResumo() {
        System.out.println("--- Resumo do Fisioterapeuta ---");
        System.out.println("Nome: " + getNome() + " | Registro: " + getRegistroProfissional());
    }
}