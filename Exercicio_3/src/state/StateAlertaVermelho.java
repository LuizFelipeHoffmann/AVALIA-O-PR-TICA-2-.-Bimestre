package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateAlertaVermelho extends BaseState {
    @Override public ReactorStateType type() { return ReactorStateType.ALERTA_VERMELHO; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (ctx.isManutencaoAtiva() && target != ReactorStateType.MANUTENCAO) {
            return make(ReactorStateType.MANUTENCAO).requestTransition(target, ctx);
        }
        switch (target) {
            case ALERTA_VERMELHO: return same();
            case ALERTA_AMARELO:
                require(ctx.sensors().temperaturaC < 380.0 && !ctx.sensors().falhaResfriamento,
                        "Para voltar a AMARELO: temp < 380C e sem falha de resfriamento");
                return make(ReactorStateType.ALERTA_AMARELO);
            case EMERGENCIA:
                require(ctx.sensors().falhaResfriamento, "EMERGENCIA apenas com falha de resfriamento");
                return make(ReactorStateType.EMERGENCIA);
            case MANUTENCAO: return make(ReactorStateType.MANUTENCAO);
            default: throw new IllegalStateException("Transicao invalida a partir de VERMELHO");
        }
    }
}
