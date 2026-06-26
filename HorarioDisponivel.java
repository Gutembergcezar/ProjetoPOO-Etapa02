public class HorarioDisponivel {
    private String diaSemana;
    private String turno;

    public HorarioDisponivel(String diaSemana, String turno) {
        this.diaSemana = diaSemana.toLowerCase().trim();
        this.turno = turno.toLowerCase().trim();
    }

    public String getDiaSemana() { return diaSemana; }
    public String getTurno() { return turno; }
}