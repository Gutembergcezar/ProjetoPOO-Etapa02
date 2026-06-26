import java.util.ArrayList;
import java.util.List;

public class Prontuario {
    private List<String> observacoes;
    private String diagnostico;

    
    Prontuario() {
        this.observacoes = new ArrayList<>();
        this.diagnostico = "";
    }

    void registrarObservacao(String obs) { this.observacoes.add(obs); }
    void setDiagnostico(String diag) { this.diagnostico = diag; }
    
    public List<String> getObservacoes() { return observacoes; }
    public String getDiagnostico() { return diagnostico; }
}