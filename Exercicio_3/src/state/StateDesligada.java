package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateDesligada extends BaseState {
    @Override public ReactorStateType type() { return ReactorStateType.DESLIGADA; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (ctx.isManutencaoAtiva() && target != ReactorStateType.MANUTENCAO) {
            return make(ReactorStateType.MANUTENCAO).requestTransition(target, ctx);
        }
        if (target == ReactorStateType.OPERACAO_NORMAL || target == ReactorStateType.MANUTENCAO) {
            return make(target);
        }
        throw new IllegalStateException("Transicao invalida a partir de DESLIGADA");
    }
}
