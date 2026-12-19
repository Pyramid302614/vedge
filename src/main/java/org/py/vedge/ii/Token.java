package org.py.vedge.ii;

import com.badlogic.gdx.scenes.scene2d.actions.RunnableAction;
import org.py.vedge.collide.CollisionEvent;
import org.py.vedge.data.JSONObject;
import org.py.vedge.graphics.external.Graphics;
import org.py.vedge.physics.external.PhysicsObject;
import org.py.vedge.util.Sparry;

import java.util.function.Consumer;

public class Token {

    public Position position = new Position(0,0);
    public Position previousPosition = new Position(0,0);
    public double rotation = 0;
    private final Sparry<Consumer<Position>> onPositionUpdates = new Sparry<>();
    public void onPositionUpdate(Consumer<Position> consumer) {
        onPositionUpdates.add(consumer);
    }
    public void offPositionUpdate(Consumer<Position> consumer) {
        onPositionUpdates.remove(consumer);
    }

    public Dimension size = new Dimension(1,1);

    public Hitbox hitbox = new Hitbox(this);
    public Hitbox physicsHitbox = new Hitbox(this);
    public PhysicsObject physics; // Short name to make it easier to do stuff with it
    public JSONObject physicsConfig; // Always directly inserted into PhysicsObject objects created from this token (it syncs)
    public boolean collidable = true;
    public Token hitbox(Polygon polygon) {
        hitbox.setShape(polygon);
        return this;
    }
    public Token physicsHitbox(Polygon polygon) {
        physicsHitbox.setShape(polygon);
        return this;
    }
    // Makes both hitboxes the same (if they are already set, it won't)
    public Token alikeHitboxes() {
        if(!hitbox.isElliptic && hitbox.length == 0) physicsHitbox.setShape(hitbox);
        if(!physicsHitbox.isElliptic && physicsHitbox.length == 0) hitbox.setShape(physicsHitbox);
        return this;
    }
    public Token physicsConfig(JSONObject object) {
        physicsConfig = object;
        return this;
    }
    public Token collidable(boolean collidable) {
        this.collidable = collidable;
        return this;
    }

    public double TCX(double x, double y) {
        return position.x + (Meth.rotate(new DoublePoint(x*size.w,y*size.h),-rotation,DoublePoint.HALF).x());
    }
    public double TCY(double x, double y) {
        return position.y + (Meth.rotate(new DoublePoint(x*size.w,y*size.h),-rotation,DoublePoint.HALF).y());
    }
    public double TCW(double w) {
        return w * size.w;
    }
    public double TCH(double h) {
        return h * size.h;
    }

    // Used for when you are updating the position from the game code
    public void updatePosition(double x, double y) {
        position.x = x;
        position.y = y;
        onPositionUpdates.forEach(i -> i.accept(position));
    }

    public Consumer<Graphics> tokenRender;
    public void tokenRender(Consumer<Graphics> c) {
        tokenRender = c;
    }
    public final void render(Graphics g) {
        if(tokenRender != null) tokenRender.accept(g);
    }

    // Collision is done with TokenGroups, rather than each token having an individual collide() call
    public Consumer<CollisionEvent> tokenOnCollide;
    public void tokenOnCollide(Consumer<CollisionEvent> c) {
        tokenOnCollide = c;
    }
    public void onCollide(CollisionEvent ce) {
        if(tokenOnCollide != null) tokenOnCollide.accept(ce);
    }


    public Runnable tokenTick;
    public void tokenTick(Runnable r) {
        tokenTick = r;
    }
    public final void tick() {

        previousPosition = position.copy();
        position.tick();
        if(tokenTick != null) tokenTick.run();

    }




    public final Consumer<CollisionEvent> COL_SOLID = (ce) -> {
        position.set(ce.pointOfCollision); // Solid
    };

}
