public class PagamentoCartao extends Pagamento {
    private int parcelas;

    public PagamentoCartao(double valorOriginal, int parcelas) {
        super(valorOriginal);
        
    if (parcelas < 1 || parcelas > 6) {
        throw new PagamentoInvalidoException("O parcelamento deve ser entre 1 e 6 vezes.");
}
        this.parcelas = parcelas;
    }

    
    @Override
    public double calcularValorFinal() {
        double valor = getValorOriginal();
        
        if (parcelas > 3) {
            int parcelasExtras = parcelas - 3;
            double taxaAcrescimo = 0.025 * parcelasExtras; 
            valor = valor + (valor * taxaAcrescimo);
        }
        
        return valor;
    }

    @Override
    public String exportarDados() {
        return "Pagamento em Cartão (" + parcelas + "x) | Valor Final: " + calcularValorFinal();
    }
}