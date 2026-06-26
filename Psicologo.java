public class Psicologo extends Profissional {
    private String abordagem;

    public Psicologo(String nome, String cpf, String registro, double valor, String abordagem) {
        super(nome, cpf, "psicologia", registro, valor);
        this.abordagem = abordagem;
    }

    @Override
    public void registrarEspecifico(Atendimento atendimento) {
        registrarLogEspecialidade("Registrando abordagem terapêutica: " + abordagem);
        atendimento.adicionarObservacao("Abordagem utilizada: " + abordagem);
    }

    @Override
    public void exibirResumo() {
        System.out.println("Nome: " + getNome() + " | Psicólogo (" + abordagem + ")");
    }
}