package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.annotations.AtomScene;
import net.thevpc.gaming.atom.annotations.AtomSceneEngine;
import net.thevpc.gaming.atom.annotations.Inject;
import net.thevpc.gaming.atom.annotations.OnSceneStarted;
import net.thevpc.gaming.atom.debug.AdjustViewController;
import net.thevpc.gaming.atom.engine.SceneEngine;
import net.thevpc.gaming.atom.engine.SpriteFilter;
import net.thevpc.gaming.atom.model.Orientation;
import net.thevpc.gaming.atom.model.Point;
import net.thevpc.gaming.atom.presentation.*;
import net.thevpc.gaming.atom.presentation.components.SLabel;
import net.thevpc.gaming.atom.presentation.layers.Layers;
import net.thevpc.gaming.atom.presentation.layers.FillBoardColorLayer;
import net.thevpc.gaming.atom.presentation.layers.ImageBoardLayer;
import net.thevpc.gaming.atom.annotations.OnNextFrame;
import net.thevpc.gaming.atom.model.Sprite;

import java.awt.*;

/**
 * Created by vpc on 9/23/16.
 */
@AtomScene(id = "hello", title = "Hello World", tileWidth = 80, tileHeight = 80

)
@AtomSceneEngine(id = "hello", columns = 10, rows = 10, fps = 25)
public class HelloWorldScene {

        @Inject
        private Scene scene;
        @Inject
        private SceneEngine sceneEngine;

        private SLabel scoreLabel;

        @OnSceneStarted
        private void init() {
                // 3.1 Layouts
                // scene.addLayer(Layers.fillBoardGradient(Color.GRAY, Color.BLUE,
                // Orientation.NORTH));
                // scene.addLayer(new FillBoardColorLayer(Color.YELLOW));
                scene.addLayer(new ImageBoardLayer("/background.png"));

                scene.addLayer(Layers.debug());
                scene.addLayer(Layers.fillScreen(Color.BLUE));
                scene.addController(new SpriteController(SpriteFilter.byName("Ball1")).setArrowKeysLayout());

                // Ball2 can also be controlled with arrow keys (simplified)

                scene.addController(new AdjustViewController());
                scene.addComponent(
                                new SLabel("Click CTRL-D to switch debug mode, use Arrows to move the ball")
                                                .setLocation(Point.ratio(0.5f, 0.5f)));
                scoreLabel = new SLabel("Vies : 3");
                scoreLabel.setLocation(Point.ratio(0.f, 0.f));
                scene.addComponent(scoreLabel);
                scene.setSpriteView(SpriteFilter.byKind("Ball"), new ImageSpriteView("/ball.png", 8, 4));

                // Note: Ball2 custom view and mouse controls require additional framework
                // support

        }

        @OnNextFrame
        public void aChaqueTic() {
                Sprite ball = sceneEngine.findSpriteByName("Ball1");
                if (ball != null) {
                        scoreLabel.setText("Vies : " + ball.getLife());
                }
        }

}
