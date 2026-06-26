public class ProfissionalNaoEncontradoException extends RuntimeException {
    public ProfissionalNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
    public ProfissionalNaoEncontradoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}