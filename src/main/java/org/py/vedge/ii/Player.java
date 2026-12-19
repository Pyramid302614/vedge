package org.py.vedge.ii;

import org.py.vedge.collide.CollisionEvent;
import org.py.vedge.graphics.external.ModifiedGraphics;

import java.util.function.Consumer;

public class Player extends Token {

    public static Player me;

    public Player() {}
    public Player(Polygon hitbox) {
        this.hitbox = new Hitbox(this,hitbox);
    }

    public Consumer<ModifiedGraphics> playerRender;
    public void playerRender(Consumer<ModifiedGraphics> c) {
        playerRender = c;
    }
    { tokenRender((g) -> {
        if(playerRender != null) playerRender.accept(new ModifiedGraphics(g,position.x,position.y,size.w,size.h,rotation));
    }); }

    public Runnable playerTick;
    public void playerTick(Runnable r) {
        playerTick = r;
    }
    { tokenTick(() -> {
        if(playerTick != null) playerTick.run();
    }); }


    public Consumer<CollisionEvent> playerOnCollide;
    public void playerOnCollide(Consumer<CollisionEvent> c) {
        playerOnCollide = c;
    }
    { tokenOnCollide((ce) -> {
        if(playerOnCollide != null) playerOnCollide.accept(ce);
    }); }



}
