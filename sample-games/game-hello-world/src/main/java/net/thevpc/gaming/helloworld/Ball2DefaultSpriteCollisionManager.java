package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollisionTask;
import net.thevpc.gaming.atom.engine.collisiontasks.BorderCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.SpriteCollision;
import net.thevpc.gaming.atom.engine.collisiontasks.TileCollision;
import net.thevpc.gaming.atom.model.DirectionTransform;

/**
 * Custom collision manager for Ball2
 * - Bounces on borders
 * - Bounces both sprites on collision
 */
public class Ball2DefaultSpriteCollisionManager implements SpriteCollisionTask {

    @Override
    public void collideWithBorder(BorderCollision borderCollision) {
        // Inverse movement on border collision
        borderCollision.adjustSpritePosition();
        borderCollision.getSprite().setDirection(DirectionTransform.BACKWARD);
    }

    @Override
    public void collideWithSprite(SpriteCollision spriteCollision) {
        // Inverse movement of both sprites on collision
        spriteCollision.adjustSpritePosition();
        spriteCollision.getSprite().setDirection(DirectionTransform.BACKWARD);
        spriteCollision.getOther().setDirection(DirectionTransform.BACKWARD);
    }

    @Override
    public void collideWithTile(TileCollision tileCollision) {
        tileCollision.adjustSpritePosition();
    }
}
