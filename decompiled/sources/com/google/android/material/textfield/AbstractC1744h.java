package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: com.google.android.material.textfield.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1744h extends G6.g {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    b f22788z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$c */
    private static class c extends AbstractC1744h {
        c(b bVar) {
            super(bVar);
        }

        @Override // G6.g
        protected void r(Canvas canvas) {
            if (this.f22788z.f22789w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f22788z.f22789w);
            } else {
                canvas.clipRect(this.f22788z.f22789w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    static AbstractC1744h h0(G6.k kVar) {
        if (kVar == null) {
            kVar = new G6.k();
        }
        return i0(new b(kVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1744h i0(b bVar) {
        return new c(bVar);
    }

    boolean j0() {
        return !this.f22788z.f22789w.isEmpty();
    }

    void k0() {
        l0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void l0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f22788z.f22789w.left && f11 == this.f22788z.f22789w.top && f12 == this.f22788z.f22789w.right && f13 == this.f22788z.f22789w.bottom) {
            return;
        }
        this.f22788z.f22789w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void m0(RectF rectF) {
        l0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f22788z = new b(this.f22788z);
        return this;
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$b */
    private static final class b extends G6.g.c {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f22789w;

        @Override // G6.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC1744h abstractC1744hI0 = AbstractC1744h.i0(this);
            abstractC1744hI0.invalidateSelf();
            return abstractC1744hI0;
        }

        private b(G6.k kVar, RectF rectF) {
            super(kVar, null);
            this.f22789w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f22789w = bVar.f22789w;
        }
    }

    private AbstractC1744h(b bVar) {
        super(bVar);
        this.f22788z = bVar;
    }
}
