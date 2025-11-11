package adapter;

import modern.TransacaoResponse;
import java.util.HashMap;
import java.util.Map;

public final class LegacyConverters {
    private LegacyConverters() {}

    public static HashMap<String, Object> toLegacyParams(String cartao, double valor, String moeda,
                                                         String canal, String terminalId) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("cartao", cartao);
        map.put("valor", valor);
        map.put("moedaCod", CurrencyCodec.toLegacy(moeda));
        map.put("canal", canal);
        map.put("terminalId", terminalId);
        map.put("nsu", System.currentTimeMillis());
        map.put("timestamp", System.currentTimeMillis());
        return map;
    }

    public static TransacaoResponse toModernResponse(Map<String, Object> legacyResp) {
        boolean aprovado = "APROVADO".equalsIgnoreCase(String.valueOf(legacyResp.get("status")));
        String codigoAut = legacyResp.get("codigoAut") == null ? "" : String.valueOf(legacyResp.get("codigoAut"));
        String mensagem = legacyResp.get("mensagem") == null ? "" : String.valueOf(legacyResp.get("mensagem"));
        int moedaCod = 0;
        Object mc = legacyResp.get("moedaCod");
        if (mc instanceof Number) moedaCod = ((Number) mc).intValue();
        String moeda = CurrencyCodec.fromLegacy(moedaCod);

        double valor = 0.0;
        Object v = legacyResp.get("valor");
        if (v instanceof Number) valor = ((Number) v).doubleValue();

        return new TransacaoResponse(aprovado, codigoAut, mensagem, moeda, valor);
    }
}
