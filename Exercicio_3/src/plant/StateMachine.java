package plant;

import state.*;

public class StateMachine {
    private ReactorState current = new StateDesligada();
    private ReactorState lastBeforeManutencao = null;

    public ReactorStateType state() { return current.type(); }

    public void enableManutencao(PlantContext ctx) {
        if (!ctx.isManutencaoAtiva()) {
            ctx.setManutencaoAtiva(true);
            lastBeforeManutencao = current;
            current = current.requestTransition(ReactorStateType.MANUTENCAO, ctx);
        }
    }

    public void disableManutencao(PlantContext ctx) {
        if (ctx.isManutencaoAtiva()) {
            ctx.setManutencaoAtiva(false);
            if (lastBeforeManutencao != null) current = lastBeforeManutencao;
            lastBeforeManutencao = null;
        }
    }

    public void request(ReactorStateType target, PlantContext ctx) {
        current = current.requestTransition(target, ctx);
    }
}
