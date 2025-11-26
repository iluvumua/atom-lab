package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.annotations.AtomSprite;
import net.thevpc.gaming.atom.annotations.Inject;
import net.thevpc.gaming.atom.annotations.OnInit;
import net.thevpc.gaming.atom.engine.SceneEngine;
import net.thevpc.gaming.atom.engine.collisiontasks.BounceSpriteCollisionTask;
import net.thevpc.gaming.atom.engine.collisiontasks.StopSpriteCollisionTask;
import net.thevpc.gaming.atom.engine.maintasks.MoveSpriteMainTask;
import net.thevpc.gaming.atom.model.Sprite;

/**
 * Created by vpc on 9/23/16.
 */
@AtomSprite(name = "Ball2", kind = "Ball", sceneEngine = "hello", x = 2, y = 2, direction = 5 * Math.PI
        / 4, speed = 0.4, width = 2, // 2x size
        height = 2, // 2x size
        mainTask = MoveSpriteMainTask.class,
        // collisionTask = StopSpriteCollisionTask.class
        collisionTask = Ball2DefaultSpriteCollisionManager.class

)
public class Ball2 {
    @Inject
    Sprite sprite;
    @Inject
    SceneEngine sceneEngine;

    @OnInit
    private void init() {
        sprite.setLocation(4, 6);
    }
}
