package dev.xernas.hydrogen.ecs.module;

import dev.xernas.atom.math.MathUtils;
import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.photon.api.Transform;
import dev.xernas.photon.api.window.input.Input;
import dev.xernas.photon.api.window.input.Key;
import org.joml.Vector3f;

public class BasicCameraController extends Module {

    private Transform transform;
    private Transform.CameraTransform cameraTransform;

    private Vector3f direction = new Vector3f();
    private Vector3f rotation = new Vector3f();

    private final float speed;

    public BasicCameraController() {
        this.speed = 0.01f;
    }

    public BasicCameraController(float speed) {
        this.speed = speed * 0.01f;
    }


    @Override
    public void onStart(Actor parent) throws HydrogenException {
        cameraTransform = searchForCameraTransform(parent);
        transform = parent.getTransform();
    }

    @Override
    public void onUpdate() {
        cameraTransform.move(direction, transform);
        transform.rotate(rotation);
        // Clamp the camera rotation
        Vector3f rotation = transform.getRotation();
        rotation.x = MathUtils.clamp(rotation.x, -90, 90);
        transform.setRotation(rotation);
    }

    @Override
    public void onInput() {
        direction = new Vector3f();
        rotation = new Vector3f();
        if (Input.isPressing(Key.KEY_Z)) {
            direction.add(new Vector3f(0, 0, -speed));
        }
        if (Input.isPressing(Key.KEY_S)) {
            direction.add(new Vector3f(0, 0, speed));
        }
        if (Input.isPressing(Key.KEY_Q)) {
            direction.add(new Vector3f(-speed, 0, 0));
        }
        if (Input.isPressing(Key.KEY_D)) {
            direction.add(new Vector3f(speed, 0, 0));
        }
        if (Input.isPressing(Key.KEY_SPACE)) {
            direction.add(new Vector3f(0, speed, 0));
        }
        if (Input.isPressing(Key.KEY_LEFT_SHIFT)) {
            direction.add(new Vector3f(0, -speed, 0));
        }
        if (Input.isPressing(Key.KEY_ARROW_UP)) {
            rotation.add(new Vector3f(-0.1f, 0, 0));
        }
        if (Input.isPressing(Key.KEY_ARROW_DOWN)) {
            rotation.add(new Vector3f(0.1f, 0, 0));
        }
        if (Input.isPressing(Key.KEY_ARROW_LEFT)) {
            rotation.add(new Vector3f(0, -0.1f, 0));
        }
        if (Input.isPressing(Key.KEY_ARROW_RIGHT)) {
            rotation.add(new Vector3f(0, 0.1f, 0));
        }
    }

    private Transform.CameraTransform searchForCameraTransform(Actor parent) {
        if (parent.getTransform() instanceof Transform.CameraTransform camera) return camera;
        for (Actor child : parent.getChildren()) return searchForCameraTransform(child);
        return null;
    }

}
