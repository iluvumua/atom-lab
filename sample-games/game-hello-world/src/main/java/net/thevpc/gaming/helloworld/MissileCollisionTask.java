package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.engine.collisiontasks.BorderCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollisionTask;
import net.thevpc.gaming.atom.engine.collisiontasks.TileCollision;

/**
 * Missile collision task - Disappears on any collision
 */
public class MissileCollisionTask implements SpriteCollisionTask {

    public MissileCollisionTask() {
    }

    @Override
    public void collideWithBorder(BorderCollision borderCollision) {
        // Remove missile on border collision
        borderCollision.getSprite().setLife(0);
    }

    @Override
    public void collideWithSprite(SpriteCollision spriteCollision) {
        // Remove missile on sprite collision
        spriteCollision.getSprite().setLife(0);
    }

    @Override
    public void collideWithTile(TileCollision tileCollision) {
        tileCollision.getSprite().setLife(0);
    }
}
