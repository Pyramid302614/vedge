package org.py.vedge.collide;

import org.py.vedge.Vedge;
import org.py.vedge.ii.DoublePoint;
import org.py.vedge.ii.Token;

public class CollisionEvent {

    public final Token[] colliders;
    public final DoublePoint pointOfCollision;
    public final DoublePoint pointLastFrame;
    public final DoublePoint pointThisFrame;


    public CollisionEvent(Token[] colliders, DoublePoint pointOfCollision, DoublePoint pointLastFrame, DoublePoint pointThisFrame) {
        this.colliders = colliders;
        this.pointOfCollision = pointOfCollision;
        this.pointLastFrame = pointLastFrame;
        this.pointThisFrame = pointThisFrame;
    }

    public DoublePoint calculateVelocity() {
        return new DoublePoint(
            Vedge.tickSpeed * pointThisFrame.x() - pointLastFrame.x(),
            Vedge.tickSpeed * pointThisFrame.y() - pointLastFrame.y()
        );
    }

}
