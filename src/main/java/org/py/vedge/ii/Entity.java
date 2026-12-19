package org.py.vedge.ii;

import org.py.vedge.data.JSONObject;
import org.py.vedge.graphics.external.Graphics;
import org.py.vedge.graphics.external.ModifiedGraphics;

import java.util.function.Consumer;

public class Entity extends Token {

    public enum State {
        Stained, // Loaded forever
        Loaded, // Loaded, ticked, all that good stuff
        Offloaded, // Not loaded, but still in cache
        Unloaded, // Marked for removal from cache
        Deleted, // Completely gone, prevented from being loaded ever again
    }
    public boolean loaded() {
        return switch(state) {
            case Stained, Loaded -> true;
            default -> false;
        };
    }

    public Consumer<ModifiedGraphics> entityRender;
    public void entityRender(Consumer<ModifiedGraphics> c) {
        entityRender = c;
    }
    { tokenRender((g) -> {
        if(entityRender != null) entityRender.accept(new ModifiedGraphics(
            g,
            position.x,
            position.y,
            size.w,
            size.h,
            rotation
        ));
    }); }

    public Runnable entityTick;
    public void entityTick(Runnable r) {
        entityTick = r;
    }
    { tokenTick(() -> {
        if(entityTick != null) entityTick.run();
    }); }


    public State state;

    public Entity() {
        state = State.Loaded;
    }


}
