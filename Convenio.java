import java.util.ArrayList;
import java.util.List;

public class Convenio {
    private String nome;
    private double percentualCobertura;
    private List<String> especialidadesCobertas;

    public Convenio(String nome, double percentualCobertura) {
        this.nome = nome;
        this.percentualCobertura = percentualCobertura;
        this.especialidadesCobertas = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public double getPercentualCobertura() { return percentualCobertura; }
    
    public void adicionarEspecialidade(String esp) {
        this.especialidadesCobertas.add(esp.toLowerCase().trim());
    }

    public boolean cobreEspecialidade(String esp) {
        return especialidadesCobertas.contains(esp.toLowerCase().trim());
    }
}