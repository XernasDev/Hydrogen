package dev.xernas.hydrogen.ecs.module;

import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.rendering.RenderingData;
import dev.xernas.photon.api.IRenderer;
import dev.xernas.photon.api.framebuffer.IFramebuffer;
import dev.xernas.photon.api.model.IMesh;
import dev.xernas.photon.api.shader.IShader;
import dev.xernas.photon.api.texture.ITexture;

public abstract class Module {

    private boolean active = false;

    public abstract void onStart(Actor actor) throws HydrogenException;

    public void onUpdate() throws HydrogenException {

    }

    public void onInput() throws HydrogenException {

    }

    public void onRender(RenderingData data, IRenderer<IFramebuffer, IShader, IMesh, ITexture> renderer) {

    }

    public void onStop() {

    }

    public final void enable(Actor actor) throws HydrogenException {
        onStart(actor);
        active = true;
    }

    public final void disable() {
        onStop();
        active = false;
    }

    public boolean isActive() {
        return active;
    }

}
