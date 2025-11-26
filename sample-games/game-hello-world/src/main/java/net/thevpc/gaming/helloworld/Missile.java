package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.annotations.AtomSprite;
import net.thevpc.gaming.atom.annotations.Inject;
import net.thevpc.gaming.atom.annotations.OnInit;
import net.thevpc.gaming.atom.engine.SceneEngine;
import net.thevpc.gaming.atom.engine.maintasks.MoveSpriteMainTask;
import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollisionTask;
import net.thevpc.gaming.atom.engine.collisiontasks.BorderCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.TileCollision;
import net.thevpc.gaming.atom.model.Sprite;

/**
 * Missile sprite - Triggered by space click, moves in direction of Ball1
 */
@AtomSprite(name = "Missile", kind = "Projectile", sceneEngine = "hello", x = 0, y = 0, direction = 0, speed = 0.5, mainTask = MoveSpriteMainTask.class, collisionTask = MissileCollisionTask.class)
public class Missile {
    @Inject
    Sprite sprite;

    @Inject
    SceneEngine sceneEngine;

    @OnInit
    private void init() {
        // Missile will be positioned and directed when spawned
    }
}
