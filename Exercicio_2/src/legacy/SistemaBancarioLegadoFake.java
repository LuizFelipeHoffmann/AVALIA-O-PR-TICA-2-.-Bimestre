package legacy;

import java.util.HashMap;
import java.util.Random;

public class SistemaBancarioLegadoFake implements SistemaBancarioLegado {
    private final Random rnd = new Random();

    @Override
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> p) {
        HashMap<String, Object> resp = new HashMap<>();
        boolean ok = p.containsKey("cartao") && p.containsKey("valor") && p.containsKey("moedaCod") && p.containsKey("canal");
        resp.put("status", ok ? "APROVADO" : "NEGADO");
        resp.put("codigoAut", ok ? "AUTH" + (100000 + rnd.nextInt(900000)) : null);
        resp.put("mensagem", ok ? "Transacao ok" : "Parametros invalidos");
        resp.put("moedaCod", p.getOrDefault("moedaCod", 0));
        resp.put("valor", p.getOrDefault("valor", 0.0));
        return resp;
    }
}
