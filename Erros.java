class PacienteInativoException extends RuntimeException {
    public PacienteInativoException(String m) { super(m); }
    public PacienteInativoException(String m, Throwable c) { super(m, c); }
}
class PacienteNaoEncontradoException extends RuntimeException {
    public PacienteNaoEncontradoException(String m) { super(m); }
    public PacienteNaoEncontradoException(String m, Throwable c) { super(m, c); }
}
class ProfissionalNaoEncontradoException extends RuntimeException {
    public ProfissionalNaoEncontradoException(String m) { super(m); }
    public ProfissionalNaoEncontradoException(String m, Throwable c) { super(m, c); }
}
class HorarioIndisponivelException extends RuntimeException {
    public HorarioIndisponivelException(String m) { super(m); }
    public HorarioIndisponivelException(String m, Throwable c) { super(m, c); }
}
class ConsultaNaoEncontradaException extends RuntimeException {
    public ConsultaNaoEncontradaException(String m) { super(m); }
    public ConsultaNaoEncontradaException(String m, Throwable c) { super(m, c); }
}
class OperacaoInvalidaException extends RuntimeException {
    public OperacaoInvalidaException(String m) { super(m); }
    public OperacaoInvalidaException(String m, Throwable c) { super(m, c); }
}
class PagamentoInvalidoException extends RuntimeException {
    public PagamentoInvalidoException(String m) { super(m); }
    public PagamentoInvalidoException(String m, Throwable c) { super(m, c); }
}
class ConvenioNaoCobreException extends RuntimeException {
    public ConvenioNaoCobreException(String m) { super(m); }
    public ConvenioNaoCobreException(String m, Throwable c) { super(m, c); }
}