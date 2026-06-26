public class PagamentoConvenio extends Pagamento {
    // ASSOCIAÇÃO: O pagamento precisa conhecer as regras do convênio
    private Convenio convenio;

    public PagamentoConvenio(double valorOriginal, Convenio convenio) {
        super(valorOriginal);
        if (convenio == null) {
            throw new IllegalArgumentException("Convênio não pode ser nulo para esta forma de pagamento.");
        }
        this.convenio = convenio;
    }

    @Override
    public double calcularValorFinal() {
        
        double valorDesconto = getValorOriginal() * convenio.getPercentualCobertura();
        return getValorOriginal() - valorDesconto;
    }

    @Override
    public String exportarDados() {
        return "Pagamento via Convênio (" + convenio.getNome() + ") | Valor Final: " + calcularValorFinal();
    }
}