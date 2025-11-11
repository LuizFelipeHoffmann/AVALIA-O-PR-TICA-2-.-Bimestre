package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateEmergencia extends BaseState {
    @Override public ReactorStateType type() { return ReactorStateType.EMERGENCIA; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (ctx.isManutencaoAtiva() && target != ReactorStateType.MANUTENCAO) {
            return make(ReactorStateType.MANUTENCAO).requestTransition(target, ctx);
        }
        if (target == ReactorStateType.DESLIGADA) return make(ReactorStateType.DESLIGADA);
        if (target == ReactorStateType.MANUTENCAO) return make(ReactorStateType.MANUTENCAO);
        throw new IllegalStateException("De EMERGENCIA so para DESLIGADA ou MANUTENCAO");
    }
}
