package dev.xernas.hydrogen;

import dev.xernas.hydrogen.physics.PhysicsSolver;
import dev.xernas.hydrogen.rendering.Renderer;
import dev.xernas.hydrogen.task.TaskManager;
import dev.xernas.photon.api.window.Window;

public class Engine {

    private static boolean initialized = false;
    private static Application application;
    private static Window window;
    private static Renderer renderer;
    private static PhysicsSolver solver;
    private static final TaskManager taskManager = new TaskManager();

    public static void init(Application application, Window window, Renderer renderer, PhysicsSolver solver) {
        Engine.application = application;
        Engine.window = window;
        Engine.renderer = renderer;
        Engine.solver = solver;
        Engine.initialized = true;
    }

    public static boolean isInitialized() {
        return initialized && application != null && window != null && renderer != null && solver != null;
    }

    public static Application getApplication() {
        return application;
    }

    public static Window getWindow() {
        return window;
    }

    public static Renderer getRenderer() {
        return renderer;
    }

    public static PhysicsSolver getSolver() {
        return solver;
    }

    public static TaskManager getTaskManager() {
        return taskManager;
    }
}
