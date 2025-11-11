package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateAlertaAmarelo extends BaseState {
    @Override public ReactorStateType type() { return ReactorStateType.ALERTA_AMARELO; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (ctx.isManutencaoAtiva() && target != ReactorStateType.MANUTENCAO) {
            return make(ReactorStateType.MANUTENCAO).requestTransition(target, ctx);
        }
        switch (target) {
            case ALERTA_AMARELO: return same();
            case OPERACAO_NORMAL:
                require(ctx.sensors().temperaturaC <= 300.0, "Para voltar a NORMAL, temp <= 300C");
                return make(ReactorStateType.OPERACAO_NORMAL);
            case ALERTA_VERMELHO:
                require(ctx.acima400PorMaisDe30s(), "Para VERMELHO: temp > 400C por 30s");
                return make(ReactorStateType.ALERTA_VERMELHO);
            case MANUTENCAO: return make(ReactorStateType.MANUTENCAO);
            default: throw new IllegalStateException("Transicao invalida a partir de AMARELO");
        }
    }
}
