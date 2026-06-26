public class PacienteInativoException extends RuntimeException {
    public PacienteInativoException(String mensagem) {
        super(mensagem);
    }
    public PacienteInativoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}