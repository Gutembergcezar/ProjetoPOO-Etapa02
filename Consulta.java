public class Consulta implements Agendavel, Exportavel {
    private String cpfPaciente;
    private String nomeProfissional;
    private String data;
    private String horario;
    private String tipo;
    private String status;

    public Consulta(String cpfPaciente, String nomeProfissional, String data, String horario, String tipo) {
        this.cpfPaciente = cpfPaciente;
        this.nomeProfissional = nomeProfissional;
        this.data = data;
        this.horario = horario;
        this.tipo = tipo;
        this.status = "agendada";
    }

    public String getCpfPaciente() { return cpfPaciente; }
    public String getNomeProfissional() { return nomeProfissional; }
    public String getData() { return data; }
    public String getHorario() { return horario; }
    public String getTipo() { return tipo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override public void agendar() { this.status = "agendada"; }
    @Override public void cancelar() { this.status = "cancelada"; }
    @Override public void remarcar() { this.status = "remarcada"; }
    public void realizar() { this.status = "realizada"; }

    @Override
    public String exportarDados() {
        return "Consulta: Paciente " + cpfPaciente + " | Médico: " + nomeProfissional + " | Status: " + status;
    }

    public String exibirResumo() {
        return "Paciente(CPF): " + cpfPaciente + " | Prof: " + nomeProfissional + " | Data: " + data + " | Hora: " + horario + " | Status: " + status;
    }
}