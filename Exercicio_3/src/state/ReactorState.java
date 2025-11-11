package state;

import plant.PlantContext;
import plant.ReactorStateType;

public interface ReactorState {
    ReactorStateType type();
    ReactorState requestTransition(ReactorStateType target, PlantContext ctx);
}
