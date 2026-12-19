package org.py.vedge.ii;

import org.py.vedge.graphics.Color;
import org.py.vedge.graphics.external.Graphics;
import org.py.vedge.util.Sparry;

public class Hitbox extends Polygon {

    private final Token owner;

    public Hitbox(Token owner) {
        this.owner = owner;
    }
    public Hitbox(Token owner, Polygon shape) {
        this(owner);
        setShape(shape);
    }

    public Sparry<DoublePoint> getRelativePoints() {
        return this;
    }
    public Sparry<DoublePoint> getCanvasPoints() {
        Sparry<DoublePoint> result = new Sparry<>();
        this.forEach(i -> result.add(new DoublePoint(owner.TCX(i.x(),i.y()),owner.TCY(i.x(),i.y()))));
        return result;
    }
    public void setShape(Polygon polygon) {
        if(length > 0) clear();
        if(polygon.isElliptic) {
            isElliptic = true;
            isElliptic__x = polygon.isElliptic__x;
            isElliptic__y = polygon.isElliptic__y;
            isElliptic__w = polygon.isElliptic__w;
            isElliptic__h = polygon.isElliptic__h;
        }
        else addAll(polygon);
    }

    public void render(Graphics g, Color fill, Color outline, int strokeWeight) {
        g.fill(fill);
        g.stroke(outline);
        g.strokeWeight(strokeWeight);
        if(isElliptic) {
            g.ellipse(owner.TCX(isElliptic__x,isElliptic__y),owner.TCY(isElliptic__x,isElliptic__y),owner.TCW(isElliptic__w),owner.TCH(isElliptic__h),owner.rotation);
        } else {
            double[] X = new double[length];
            double[] Y = new double[length];
            for(int i = 0; i < length; i++) {
                // Accounts for scaling
                X[i] = owner.TCX(get(i).x(),get(i).y());
                Y[i] = owner.TCY(get(i).x(),get(i).y());
            }
            g.polygon(X,Y);
        }
    }

}
