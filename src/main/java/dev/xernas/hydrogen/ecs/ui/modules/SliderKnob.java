package dev.xernas.hydrogen.ecs.ui.modules;

import dev.xernas.hydrogen.Application;
import dev.xernas.hydrogen.HydrogenException;
import dev.xernas.hydrogen.ecs.Actor;
import dev.xernas.hydrogen.ecs.ui.UITransform;
import dev.xernas.hydrogen.rendering.Renderer;
import dev.xernas.hydrogen.utils.ui.UnitHelper;
import dev.xernas.photon.api.window.Window;
import dev.xernas.photon.api.window.input.Input;
import dev.xernas.photon.api.window.input.Key;

public abstract class SliderKnob extends MouseBox {

    private UITransform transform;
    private Bar bar;

    private boolean isPressing;
    private int mouseStart;
    private int knobStart;

    @Override
    public void onStart(Actor actor) throws HydrogenException {
        super.onStart(actor);
        if (!actor.isChild() || !actor.getParent().hasModule(Bar.class)) throw new HydrogenException("A slider knob has to be a child of an actor that has the Bar.class module");
        this.bar = actor.getParent().getModule(Bar.class);
        this.transform = getUITransform();
        transform.setX(UnitHelper.sub(bar.getUITransform().getRawX(), () -> transform.getWidth() / 2));
        transform.setY(UnitHelper.sub(bar.getUITransform().getRawY(), () -> (transform.getHeight() - bar.getUITransform().getHeight()) / 2));
    }

    @Override
    public void onUpdate() {
        int minX = bar.getUITransform().getX() - transform.getWidth() / 2;
        int maxX = bar.getUITransform().getX() + bar.getMaxSize() - transform.getWidth() / 2;
        if (transform.getX() < minX) transform.setX(minX);
        if (transform.getX() > maxX) transform.setX(maxX);

        int range = maxX - minX;
        int currentX = transform.getX() - minX;
        float percent = (float) currentX / range;
        bar.setProgress(percent);
    }

    @Override
    public void onInput() throws HydrogenException {
        super.onInput();
        if (Input.hasReleased(Key.MOUSE_LEFT)) {
            if (isPressing) onRelease(bar);
            isPressing = false;
        }
        if (isPressing) transform.setX(knobStart + (int) (Input.getMouse().getX() - mouseStart));
    }

    @Override
    public void whileInside() {
        if (Input.hasPressed(Key.MOUSE_LEFT)) {
            isPressing = true;
            mouseStart = (int) Input.getMouse().getX();
            knobStart = transform.getX();
        }
    }

    @Override
    public void onMouseEnter() {

    }

    @Override
    public void onMouseLeave() {

    }

    public abstract void onRelease(Bar bar);
}
