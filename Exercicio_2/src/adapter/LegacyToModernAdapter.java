package adapter;

import legacy.SistemaBancarioLegado;
import modern.ProcessadorTransacoes;
import modern.TransacaoResponse;
import java.util.HashMap;

public class LegacyToModernAdapter implements SistemaBancarioLegado {
    private final ProcessadorTransacoes moderno;
    private final String moedaDefault;

    public LegacyToModernAdapter(ProcessadorTransacoes moderno) {
        this(moderno, "BRL");
    }

    public LegacyToModernAdapter(ProcessadorTransacoes moderno, String moedaDefault) {
        this.moderno = java.util.Objects.requireNonNull(moderno);
        this.moedaDefault = moedaDefault == null ? "BRL" : moedaDefault;
    }

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        String cartao = String.valueOf(parametros.getOrDefault("cartao", ""));
        double valor = 0.0;
        Object v = parametros.get("valor");
        if (v instanceof Number) valor = ((Number) v).doubleValue();

        int moedaCod = 0;
        Object mc = parametros.get("moedaCod");
        if (mc instanceof Number) moedaCod = ((Number) mc).intValue();
        String moeda = CurrencyCodec.fromLegacy(moedaCod);
        if ("UNK".equals(moeda)) moeda = moedaDefault;

        TransacaoResponse modernResp = moderno.autorizar(cartao, valor, moeda);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("status", modernResp.isAprovado() ? "APROVADO" : "NEGADO");
        resp.put("codigoAut", modernResp.getCodigoAutorizacao());
        resp.put("mensagem", modernResp.getMensagem());
        resp.put("moedaCod", CurrencyCodec.toLegacy(modernResp.getMoeda()));
        resp.put("valor", modernResp.getValor());
        return resp;
    }
}
