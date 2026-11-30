package dev.xernas.hydrogen.physics;

import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.ecs.Scene;
import dev.xernas.hydrogen.ecs.module.BodyModule;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class DefaultSolver implements PhysicsSolver {

    private final List<BodyModule> bodies = new ArrayList<>();

    @Override
    public void solve(float dt) {
        for (BodyModule body : bodies) {
            // Simple gravity effect
            Vector3f position = body.getPosition();
            position.y -= 0.1f; // Apply gravity
            body.setPosition(position.x, position.y, position.z);
        }
    }

    @Override
    public void loadScene(Scene scene) {
        scene.getActorsWithModule(BodyModule.class).forEach(this::loadActor);
    }

    @Override
    public void unloadScene() {
        bodies.clear();
    }

    @Override
    public void loadActor(Actor actor) {
        BodyModule body = actor.getModule(BodyModule.class);
        if (body != null) bodies.add(body);
    }

    @Override
    public void unloadActor(Actor actor) {
        BodyModule body = actor.getModule(BodyModule.class);
        if (body != null) bodies.remove(body);
    }
}
