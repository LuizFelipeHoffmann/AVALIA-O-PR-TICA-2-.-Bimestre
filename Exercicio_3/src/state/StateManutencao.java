package state;

import plant.PlantContext;
import plant.ReactorStateType;

public class StateManutencao extends BaseState {
    private final ReactorState underlying;
    public StateManutencao(ReactorState underlying) { this.underlying = underlying; }
    @Override public ReactorStateType type() { return ReactorStateType.MANUTENCAO; }

    @Override
    public ReactorState requestTransition(ReactorStateType target, PlantContext ctx) {
        if (target == ReactorStateType.MANUTENCAO) return this;
        if (target == ReactorStateType.EMERGENCIA && underlying.type() != ReactorStateType.ALERTA_VERMELHO) {
            throw new IllegalStateException("EMERGENCIA so apos ALERTA_VERMELHO (mesmo em manutencao)");
        }
        return make(target);
    }
}
