package adapter;

import legacy.SistemaBancarioLegado;
import modern.ProcessadorTransacoes;
import modern.TransacaoResponse;
import java.util.HashMap;

public class ModernToLegacyAdapter implements ProcessadorTransacoes {
    private final SistemaBancarioLegado legado;
    private final String canalDefault;
    private final String terminalIdDefault;

    public ModernToLegacyAdapter(SistemaBancarioLegado legado, String canalDefault, String terminalIdDefault) {
        this.legado = java.util.Objects.requireNonNull(legado);
        this.canalDefault = (canalDefault == null || canalDefault.isEmpty()) ? "ECOM" : canalDefault;
        this.terminalIdDefault = (terminalIdDefault == null || terminalIdDefault.isEmpty()) ? "T0001" : terminalIdDefault;
    }

    public TransacaoResponse autorizar(String cartao, double valor, String moeda) {
        if (cartao == null || cartao.trim().isEmpty()) {
            return new TransacaoResponse(false, "", "Cartao invalido", moeda, valor);
        }
        if (valor <= 0) {
            return new TransacaoResponse(false, "", "Valor invalido", moeda, valor);
        }
        HashMap<String, Object> params = LegacyConverters.toLegacyParams(cartao, valor, moeda, canalDefault, terminalIdDefault);
        HashMap<String, Object> legacyResp = legado.processarTransacao(params);
        return LegacyConverters.toModernResponse(legacyResp);
    }
}
