package p310x2;

import B2.d;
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
import androidx.vectordrawable.graphics.drawable.b;
import com.bumptech.glide.c;
import java.nio.ByteBuffer;
import java.util.List;
import p323y2.m;

/* JADX INFO: loaded from: classes.dex */
public class l extends Drawable implements p.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f38135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f38142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f38143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f38144k;

    static class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f38145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p f38146b;

        public a(d dVar, p pVar) {
            this.f38145a = dVar;
            this.f38146b = pVar;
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
            return new l(this);
        }
    }

    public l(Context context, i iVar, d dVar, m mVar, int i10, int i11, Bitmap bitmap) {
        this(new a(dVar, new p(c.e(context), iVar, i10, i11, mVar, bitmap)));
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
        if (this.f38143j == null) {
            this.f38143j = new Rect();
        }
        return this.f38143j;
    }

    private Paint h() {
        if (this.f38142i == null) {
            this.f38142i = new Paint(2);
        }
        return this.f38142i;
    }

    private void k() {
        List list = this.f38144k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f38144k.get(i10)).b(this);
            }
        }
    }

    private void m() {
        this.f38139f = 0;
    }

    private void o() {
        k.a(!this.f38137d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f38134a.f38146b.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f38135b) {
                return;
            }
            this.f38135b = true;
            this.f38134a.f38146b.s(this);
            invalidateSelf();
        }
    }

    private void p() {
        this.f38135b = false;
        this.f38134a.f38146b.t(this);
    }

    @Override // x2.p.b
    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f38139f++;
        }
        int i10 = this.f38140g;
        if (i10 == -1 || this.f38139f < i10) {
            return;
        }
        stop();
        k();
    }

    public ByteBuffer c() {
        return this.f38134a.f38146b.b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (j()) {
            return;
        }
        if (this.f38141h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
            this.f38141h = false;
        }
        canvas.drawBitmap(this.f38134a.f38146b.c(), (Rect) null, d(), h());
    }

    public Bitmap e() {
        return this.f38134a.f38146b.e();
    }

    public int f() {
        return this.f38134a.f38146b.f();
    }

    public int g() {
        return this.f38134a.f38146b.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f38134a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f38134a.f38146b.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f38134a.f38146b.l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f38134a.f38146b.k();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f38135b;
    }

    boolean j() {
        return this.f38137d;
    }

    public void l() {
        this.f38137d = true;
        this.f38134a.f38146b.a();
    }

    public void n(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to LOOP_FOREVER, or equal to LOOP_INTRINSIC");
        }
        if (i10 != 0) {
            this.f38140g = i10;
        } else {
            int i11 = this.f38134a.f38146b.i();
            this.f38140g = i11 != 0 ? i11 : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f38141h = true;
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
        k.a(!this.f38137d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f38138e = z10;
        if (!z10) {
            p();
        } else if (this.f38136c) {
            o();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f38136c = true;
        m();
        if (this.f38138e) {
            o();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f38136c = false;
        p();
    }

    l(a aVar) {
        this.f38140g = -1;
        this.f38138e = true;
        this.f38134a = (a) k.d(aVar);
        n(0);
    }
}
