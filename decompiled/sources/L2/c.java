package L2;

import S2.k;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.List;
import p323y2.m;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements g.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f4446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f4447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f4448k;

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f4449a;

        a(g gVar) {
            this.f4449a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, p271u2.a aVar, m mVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.e(context), aVar, i10, i11, mVar, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f4447j == null) {
            this.f4447j = new Rect();
        }
        return this.f4447j;
    }

    private Paint h() {
        if (this.f4446i == null) {
            this.f4446i = new Paint(2);
        }
        return this.f4446i;
    }

    private void j() {
        List list = this.f4448k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.vectordrawable.graphics.drawable.b) this.f4448k.get(i10)).b(this);
            }
        }
    }

    private void l() {
        this.f4443f = 0;
    }

    private void n() {
        k.a(!this.f4441d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f4438a.f4449a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f4439b) {
                return;
            }
            this.f4439b = true;
            this.f4438a.f4449a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f4439b = false;
        this.f4438a.f4449a.s(this);
    }

    @Override // L2.g.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f4443f++;
        }
        int i10 = this.f4444g;
        if (i10 == -1 || this.f4443f < i10) {
            return;
        }
        j();
        stop();
    }

    public ByteBuffer c() {
        return this.f4438a.f4449a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f4441d) {
            return;
        }
        if (this.f4445h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f4445h = false;
        }
        canvas.drawBitmap(this.f4438a.f4449a.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f4438a.f4449a.e();
    }

    public int f() {
        return this.f4438a.f4449a.f();
    }

    public int g() {
        return this.f4438a.f4449a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4438a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4438a.f4449a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4438a.f4449a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f4438a.f4449a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4439b;
    }

    public void k() {
        this.f4441d = true;
        this.f4438a.f4449a.a();
    }

    public void m(m mVar, Bitmap bitmap) {
        this.f4438a.f4449a.o(mVar, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f4445h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.a(!this.f4441d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f4442e = z10;
        if (!z10) {
            o();
        } else if (this.f4440c) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f4440c = true;
        l();
        if (this.f4442e) {
            n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4440c = false;
        o();
    }

    c(a aVar) {
        this.f4442e = true;
        this.f4444g = -1;
        this.f4438a = (a) k.d(aVar);
    }
}
