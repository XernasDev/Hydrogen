package dev.xernas.hydrogen.task;

import java.util.function.Consumer;

public class SimpleTask extends Task {

    private final float timer;
    private final Consumer<Float> onUpdate;

    public SimpleTask(float timer, Consumer<Float> onUpdate) {
        this.timer = timer;
        this.onUpdate = onUpdate;
    }

    @Override
    public float getTimer() {
        return timer;
    }


    @Override
    public void update(float dt) {
        onUpdate.accept(dt);
    }

}
