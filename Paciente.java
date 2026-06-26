public class Paciente extends Pessoa {
    private int idade;
   
    private Convenio convenio;
    private boolean ativo;

    public Paciente() {
        super();
        this.ativo = true;
    }

    public Paciente(String nome, String cpf, int idade, String telefone, Convenio convenio) {
        super(nome, cpf, telefone, null);
        setIdade(idade);
        this.convenio = convenio;
        this.ativo = true;
    }

    public int getIdade() { return idade; }
    public void setIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa.");
        }
        this.idade = idade;
    }

    public Convenio getConvenio() { return convenio; }
    public void setConvenio(Convenio convenio) { this.convenio = convenio; }
    public boolean isAtivo() { return ativo; }
    public void desativar() { this.ativo = false; }

    @Override
    public void exibirResumo() {
        String status = ativo ? "Sim" : "Não";
        System.out.println("Nome: " + getNome() + " | CPF: " + getCpf() + " | Convênio: " + (convenio != null ? convenio.getNome() : "Particular") + " | Ativo: " + status);
    }
}