package modern;

public interface ProcessadorTransacoes {
    TransacaoResponse autorizar(String cartao, double valor, String moeda);
}
