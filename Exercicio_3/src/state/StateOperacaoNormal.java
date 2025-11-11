package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateOperacaoNormal extends BaseState {
    @Override public ReactorStateType type() { return ReactorStateType.OPERACAO_NORMAL; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (ctx.isManutencaoAtiva() && target != ReactorStateType.MANUTENCAO) {
            return make(ReactorStateType.MANUTENCAO).requestTransition(target, ctx);
        }
        switch (target) {
            case OPERACAO_NORMAL: return same();
            case ALERTA_AMARELO:
                require(ctx.sensors().temperaturaC > 300.0, "Precisa temperatura > 300C");
                return make(ReactorStateType.ALERTA_AMARELO);
            case MANUTENCAO: return make(ReactorStateType.MANUTENCAO);
            default: throw new IllegalStateException("Transicao invalida a partir de OPERACAO_NORMAL");
        }
    }
}
