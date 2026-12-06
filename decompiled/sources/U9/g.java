package U9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U9.a f8482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f8483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f8484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final View f8485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f8487g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8492l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f8493m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f8481a = 16.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f8488h = new int[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f8489i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f8490j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8491k = true;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            g.this.k();
            return true;
        }
    }

    public g(View view, ViewGroup viewGroup, int i10, U9.a aVar) {
        this.f8487g = viewGroup;
        this.f8485e = view;
        this.f8486f = i10;
        this.f8482b = aVar;
        if (aVar instanceof p) {
            ((p) aVar).f(view.getContext());
        }
        i(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private void h() {
        this.f8484d = this.f8482b.e(this.f8484d, this.f8481a);
        if (this.f8482b.b()) {
            return;
        }
        this.f8483c.setBitmap(this.f8484d);
    }

    private void j() {
        this.f8487g.getLocationOnScreen(this.f8488h);
        this.f8485e.getLocationOnScreen(this.f8489i);
        int[] iArr = this.f8489i;
        int i10 = iArr[0];
        int[] iArr2 = this.f8488h;
        int i11 = i10 - iArr2[0];
        int i12 = iArr[1] - iArr2[1];
        float height = this.f8485e.getHeight() / this.f8484d.getHeight();
        float width = this.f8485e.getWidth() / this.f8484d.getWidth();
        this.f8483c.translate((-i11) / width, (-i12) / height);
        this.f8483c.scale(1.0f / width, 1.0f / height);
    }

    @Override // U9.e
    public e a(int i10) {
        if (this.f8486f != i10) {
            this.f8486f = i10;
            this.f8485e.invalidate();
        }
        return this;
    }

    @Override // U9.e
    public e b(boolean z10) {
        this.f8491k = z10;
        c(z10);
        this.f8485e.invalidate();
        return this;
    }

    @Override // U9.e
    public e c(boolean z10) {
        this.f8487g.getViewTreeObserver().removeOnPreDrawListener(this.f8490j);
        if (z10) {
            this.f8487g.getViewTreeObserver().addOnPreDrawListener(this.f8490j);
        }
        return this;
    }

    @Override // U9.e
    public e d(Drawable drawable) {
        this.f8493m = drawable;
        return this;
    }

    @Override // U9.b
    public void destroy() {
        c(false);
        this.f8482b.destroy();
        this.f8492l = false;
    }

    @Override // U9.b
    public void e() {
        i(this.f8485e.getMeasuredWidth(), this.f8485e.getMeasuredHeight());
    }

    @Override // U9.b
    public boolean f(Canvas canvas) {
        if (this.f8491k && this.f8492l) {
            if (canvas instanceof d) {
                return false;
            }
            float height = this.f8485e.getHeight() / this.f8484d.getHeight();
            float width = this.f8485e.getWidth() / this.f8484d.getWidth();
            canvas.save();
            canvas.scale(width, height);
            this.f8482b.c(canvas, this.f8484d);
            canvas.restore();
            int i10 = this.f8486f;
            if (i10 != 0) {
                canvas.drawColor(i10);
            }
        }
        return true;
    }

    @Override // U9.e
    public e g(float f10) {
        this.f8481a = f10;
        return this;
    }

    void i(int i10, int i11) {
        c(true);
        r rVar = new r(this.f8482b.d());
        if (rVar.b(i10, i11)) {
            this.f8485e.setWillNotDraw(true);
            return;
        }
        this.f8485e.setWillNotDraw(false);
        r.a aVarD = rVar.d(i10, i11);
        this.f8484d = Bitmap.createBitmap(aVarD.f8510a, aVarD.f8511b, this.f8482b.a());
        this.f8483c = new d(this.f8484d);
        this.f8492l = true;
        k();
    }

    void k() {
        if (this.f8491k && this.f8492l) {
            Drawable drawable = this.f8493m;
            if (drawable == null) {
                this.f8484d.eraseColor(0);
            } else {
                drawable.draw(this.f8483c);
            }
            this.f8483c.save();
            j();
            this.f8487g.draw(this.f8483c);
            this.f8483c.restore();
            h();
        }
    }
}
