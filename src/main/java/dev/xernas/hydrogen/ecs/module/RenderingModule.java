package dev.xernas.hydrogen.ecs.module;

import dev.xernas.hydrogen.Engine;
import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.rendering.RenderingData;
import dev.xernas.hydrogen.rendering.material.Material;
import dev.xernas.photon.api.IRenderer;
import dev.xernas.photon.api.framebuffer.IFramebuffer;
import dev.xernas.photon.api.model.IMesh;
import dev.xernas.photon.api.model.Model;
import dev.xernas.photon.api.shader.IShader;
import dev.xernas.photon.api.texture.ITexture;
import dev.xernas.photon.exceptions.PhotonException;

public class RenderingModule extends Module {

    private Actor actor;

    private final String shader;
    private Model model;
    private Material material;

    private boolean isVisible = true;

    public RenderingModule(String shader, Model model, Material material) {
        this.shader = shader;
        this.model = model;
        this.material = material;
    }

    @Override
    public void onStart(Actor actor) {
        this.actor = actor;
    }

    @Override
    public void onRender(RenderingData data, IRenderer<IFramebuffer, IShader, IMesh, ITexture> renderer) {
        IShader shader = data.getShader();
        if (data.getMaterial().getBaseColor() != null) shader.setUniform("u_color", data.getMaterial().getBaseColor());
        if (data.getTexture() != null) {
            shader.setUniform("u_useTexture", true);
            renderer.useTexture("u_sampler", data.getTexture(), 0, shader);
        }
        else shader.setUniform("u_useTexture", false);
    }

    public void setModel(Model model) throws HydrogenException {
        this.model = model;
        try {
            Engine.getRenderer().reloadActor(actor);
        } catch (PhotonException e) {
            throw new HydrogenException(e);
        }
    }

    public void setMaterial(Material material) throws HydrogenException {
        this.material = material;
        try {
            Engine.getRenderer().reloadActor(actor);
        } catch (PhotonException e) {
            throw new HydrogenException(e);
        }
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }

    public String getShader() {
        return shader;
    }

    public Model getModel() {
        return model;
    }

    public float getDrawnWidth() {
        return model.getDrawnWidth(actor.getTransform());
    }

    public float getDrawnHeight() {
        return model.getDrawnHeight(actor.getTransform());
    }

    public float getDrawnDepth() {
        return model.getDrawnDepth(actor.getTransform());
    }

    public Material getMaterial() {
        return material;
    }

    public boolean isVisible() {
        return isVisible;
    }
}
