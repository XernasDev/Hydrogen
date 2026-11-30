package dev.xernas.hydrogen.ecs.module;

import com.github.sarxos.webcam.Webcam;
import dev.xernas.hydrogen.Engine;
import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.rendering.RenderingData;
import dev.xernas.hydrogen.rendering.material.CanvasMaterial;
import dev.xernas.photon.api.IRenderer;
import dev.xernas.photon.api.framebuffer.IFramebuffer;
import dev.xernas.photon.api.model.IMesh;
import dev.xernas.photon.api.shader.IShader;
import dev.xernas.photon.api.texture.ITexture;

public class VideoStreamModule extends Module {

    private final Webcam webcam;

    private boolean drawing = false;

    public VideoStreamModule(Webcam webcam) {
        this.webcam = webcam;
    }

    @Override
    public void onStart(Actor actor) throws HydrogenException {
        RenderingModule rm = actor.getModule(RenderingModule.class);
        if (rm == null)
            throw new HydrogenException("Actor must have a RenderingModule to use VideoStreamModule");
        if (!(rm.getMaterial() instanceof CanvasMaterial))
            throw new HydrogenException("Actor's RenderingModule must have a CanvasMaterial to use VideoStreamModule");
    }

    public void draw() {
        drawing = true;
    }

    @Override
    public void onRender(RenderingData data, IRenderer<IFramebuffer, IShader, IMesh, ITexture> renderer) {
        if (drawing) {
            renderer.updateTexture(data.getTexture(), webcam.getImageBytes());
            drawing = false;
        }
    }
}
