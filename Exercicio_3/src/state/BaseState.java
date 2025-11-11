package state;

import plant.PlantContext;
import plant.ReactorStateType;

public abstract class BaseState implements ReactorState {
    protected void require(boolean cond, String msg) {
        if (!cond) throw new IllegalStateException(msg);
    }
    protected ReactorState same() { return this; }
    protected ReactorState make(ReactorStateType t) {
        switch (t) {
            case DESLIGADA: return new StateDesligada();
            case OPERACAO_NORMAL: return new StateOperacaoNormal();
            case ALERTA_AMARELO: return new StateAlertaAmarelo();
            case ALERTA_VERMELHO: return new StateAlertaVermelho();
            case EMERGENCIA: return new StateEmergencia();
            case MANUTENCAO: return new StateManutencao(this);
            default: throw new IllegalArgumentException("estado desconhecido");
        }
    }
}
