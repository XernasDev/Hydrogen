package dev.xernas.hydrogen.ecs.module;

import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.photon.api.Transform;
import org.joml.Vector3f;

public class BodyModule extends Module {

    private final Vector3f position = new Vector3f();

    private Transform transform;

    @Override
    public void onStart(Actor actor) throws HydrogenException {
        transform = actor.getTransform();
    }

    @Override
    public void onUpdate() throws HydrogenException {
        transform.setPosition(position);
    }

    public void setPosition(float x, float y, float z) {
        position.set(x, y, z);
    }

    public Vector3f getPosition() {
        return position;
    }
}
