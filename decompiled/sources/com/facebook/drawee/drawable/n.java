package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes.dex */
public class n extends m {
    public n(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (p221q4.b.d()) {
            p221q4.b.a("RoundedNinePatchDrawable#draw");
        }
        if (!k()) {
            super.draw(canvas);
            if (p221q4.b.d()) {
                p221q4.b.b();
                return;
            }
            return;
        }
        m();
        l();
        canvas.clipPath(this.f19488e);
        super.draw(canvas);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }
}
