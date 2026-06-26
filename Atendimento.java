public class Atendimento implements Exportavel {
    private int indiceConsulta;
 
    private Prontuario prontuario;

    public Atendimento(int indiceConsulta) {
        this.indiceConsulta = indiceConsulta;
        this.prontuario = new Prontuario();
    }

    public int getIndiceConsulta() { return indiceConsulta; }
    public Prontuario getProntuario() { return prontuario; }

    public void adicionarObservacao(String obs) { this.prontuario.registrarObservacao(obs); }
    public void definirDiagnostico(String diag) { this.prontuario.setDiagnostico(diag); }

    @Override
    public String exportarDados() {
        return "Atendimento da Consulta #" + indiceConsulta + " | Diagnóstico: " + prontuario.getDiagnostico();
    }
}