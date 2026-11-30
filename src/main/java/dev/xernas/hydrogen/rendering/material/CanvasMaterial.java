package dev.xernas.hydrogen.rendering.material;

import dev.xernas.photon.api.texture.Texture;

public class CanvasMaterial extends TextureMaterial {

    public CanvasMaterial(int width, int height) {
        super(new Texture(width, height, null));
    }

}
