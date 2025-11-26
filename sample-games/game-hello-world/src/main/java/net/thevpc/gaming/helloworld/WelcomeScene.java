package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.annotations.AtomScene;
import net.thevpc.gaming.atom.annotations.AtomSceneEngine;
import net.thevpc.gaming.atom.annotations.Inject;
import net.thevpc.gaming.atom.annotations.OnSceneStarted;
import net.thevpc.gaming.atom.engine.SceneEngine;
import net.thevpc.gaming.atom.presentation.Scene;
import net.thevpc.gaming.atom.presentation.components.SLabel;
import net.thevpc.gaming.atom.presentation.layers.Layers;
import net.thevpc.gaming.atom.model.Point;

import java.awt.*;
import java.awt.event.KeyEvent;

/**
 * Welcome Scene - Press Space to switch to game
 */
@AtomScene(id = "welcome", title = "Welcome", tileWidth = 80, tileHeight = 80)
@AtomSceneEngine(id = "welcome", columns = 10, rows = 10, fps = 25)
public class WelcomeScene {

    @Inject
    private Scene scene;

    @Inject
    private SceneEngine sceneEngine;

    @OnSceneStarted
    private void init() {
        scene.addLayer(Layers.fillScreen(Color.BLACK));

        scene.addComponent(
                new SLabel("Welcome to Hello World Game!")
                        .setLocation(Point.ratio(0.5f, 0.4f)));

        scene.addComponent(
                new SLabel("Press SPACE to start")
                        .setLocation(Point.ratio(0.5f, 0.6f)));

        // Note: Scene switching requires framework support for key listeners
    }
}
