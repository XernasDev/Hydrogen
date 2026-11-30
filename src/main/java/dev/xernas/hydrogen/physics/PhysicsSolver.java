package dev.xernas.hydrogen.physics;

import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.ecs.Scene;

public interface PhysicsSolver {

    void solve(float dt);

    void loadScene(Scene scene);
    void unloadScene();

    void loadActor(Actor actor);
    void unloadActor(Actor actor);

}
