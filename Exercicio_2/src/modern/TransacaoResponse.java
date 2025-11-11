package modern;

public class TransacaoResponse {
    private final boolean aprovado;
    private final String codigoAutorizacao;
    private final String mensagem;
    private final String moeda;
    private final double valor;

    public TransacaoResponse(boolean aprovado, String codigoAutorizacao, String mensagem, String moeda, double valor) {
        this.aprovado = aprovado;
        this.codigoAutorizacao = codigoAutorizacao;
        this.mensagem = mensagem;
        this.moeda = moeda;
        this.valor = valor;
    }

    public boolean isAprovado() { return aprovado; }
    public String getCodigoAutorizacao() { return codigoAutorizacao; }
    public String getMensagem() { return mensagem; }
    public String getMoeda() { return moeda; }
    public double getValor() { return valor; }

    // sem @Override
    public String toString() {
        return "TransacaoResponse{aprovado=" + aprovado
                + ", codigoAutorizacao=\"" + (codigoAutorizacao == null ? "" : codigoAutorizacao) + "\""
                + ", mensagem=\"" + (mensagem == null ? "" : mensagem) + "\""
                + ", moeda=\"" + (moeda == null ? "" : moeda) + "\""
                + ", valor=" + valor
                + "}";
    }
}
