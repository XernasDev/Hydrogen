package dev.xernas.hydrogen.ecs;

import dev.xernas.hydrogen.Application;
import dev.xernas.hydrogen.Engine;
import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.module.GlobalModule;
import dev.xernas.hydrogen.ecs.module.Module;
import dev.xernas.hydrogen.physics.PhysicsSolver;
import dev.xernas.hydrogen.rendering.Renderer;
import dev.xernas.photon.api.Transform;
import dev.xernas.photon.api.window.Window;
import dev.xernas.photon.api.window.input.Input;
import dev.xernas.photon.exceptions.PhotonException;

import java.util.*;

public class Scene {

    private final String name;
    private final List<Actor> actors = new ArrayList<>();
    private final Map<String, Actor> actorNames = new HashMap<>();

    private final List<GlobalModule> globalModules = new ArrayList<>();

    private Actor cameraActor;

    public Scene(String name, Actor... actors) {
        this.name = name;
        for (Actor actor : actors) newActor(actor);
    }

    public void load() throws PhotonException {
        cameraActor = findCameraActor();
        System.out.println("Camera actor name: " + cameraActor.getName());
        if (cameraActor == null) throw new HydrogenException("Scene " + name + " must have at least one camera actor to be loaded.");
        Engine.getRenderer().loadScene(this);
        Engine.getSolver().loadScene(this);
        for (Actor actor : actors) actor.start();
    }

    public void update() throws HydrogenException {
        for (Actor actor : new ArrayList<>(actors)) actor.update();
    }

    public void input() throws HydrogenException {
        for (Actor actor : new ArrayList<>(actors)) actor.input();
    }

    public void stop() throws PhotonException {
        actors.forEach(Actor::stop);
        Engine.getSolver().unloadScene();
        Engine.getRenderer().unloadScene();
    }

    public Scene newActor(Actor actor) {
        actors.add(actor);
        actorNames.put(actor.getName(), actor);
        actor.setScene(this);
        if (actor.hasModule(GlobalModule.class)) globalModules.add(actor.getModule(GlobalModule.class));
        globalModules.addAll(actor.getChildrenGlobalModules());
        return this;
    }

    public void instantiate(Actor actor) throws HydrogenException {
        if (!actor.isChild()) newActor(actor);
        try {
            Engine.getRenderer().loadActor(actor);
            Engine.getSolver().loadActor(actor);
        } catch (PhotonException e) {
            throw new HydrogenException("Failed to load actor: " + actor.getName(), e);
        }
        actor.start();
    }

    public void destroyActor(Actor actor) {
        if (!actor.isChild()) if (actor.hasModule(GlobalModule.class)) globalModules.remove(actor.getModule(GlobalModule.class));
        actor.stop();
        try {
            Engine.getSolver().unloadActor(actor);
            Engine.getRenderer().unloadActor(actor);
        } catch (PhotonException e) {
            e.printStackTrace(); // It'll do it for now but i have to do better error handling next
        }
        if (!actor.isChild()) {
            actors.remove(actor);
            actorNames.remove(actor.getName());
        }
    }

    public String getName() {
        return name;
    }

    public Actor getActor(String name) {
        return actorNames.get(name);
    }

    public boolean hasActor(Actor actor) {
        return actors.contains(actor);
    }

    public List<Actor> getActors() {
        return actors;
    }

    // Do NOT execute this every frame !
    public List<Actor> getActorsWithModule(Class<? extends Module> moduleClass) {
        List<Actor> moduleActors = new ArrayList<>(actors.stream()
                .filter(actor -> actor.hasModule(moduleClass))
                .toList());
        actors.forEach(actor -> moduleActors.addAll(actor.getChildrenWithModule(moduleClass)));
        return moduleActors;
    }

    public List<GlobalModule> getGlobalModules() {
        return globalModules;
    }

    private Actor findCameraActor() {
        for (Actor actor : actors) return actor.hasCamera();
        return null;
    }

    public Actor getCameraActor() {
        return cameraActor;
    }
}
