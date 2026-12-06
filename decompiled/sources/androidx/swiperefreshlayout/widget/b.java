package androidx.swiperefreshlayout.widget;

import L.g;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Interpolator f16025g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Interpolator f16026h = new p085g0.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f16027i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f16029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f16030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f16031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f16032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f16033f;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f16034a;

        a(c cVar) {
            this.f16034a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f16034a);
            b.this.b(fFloatValue, this.f16034a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    class C0280b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f16036a;

        C0280b(c cVar) {
            this.f16036a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f16036a, true);
            this.f16036a.A();
            this.f16036a.l();
            b bVar = b.this;
            if (!bVar.f16033f) {
                bVar.f16032e += 1.0f;
                return;
            }
            bVar.f16033f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f16036a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f16032e = 0.0f;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f16038a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f16039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f16040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f16041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f16042e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f16043f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f16044g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f16045h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f16046i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16047j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f16048k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f16049l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f16050m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f16051n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f16052o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f16053p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f16054q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f16055r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f16056s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16057t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16058u;

        c() {
            Paint paint = new Paint();
            this.f16039b = paint;
            Paint paint2 = new Paint();
            this.f16040c = paint2;
            Paint paint3 = new Paint();
            this.f16041d = paint3;
            this.f16042e = 0.0f;
            this.f16043f = 0.0f;
            this.f16044g = 0.0f;
            this.f16045h = 5.0f;
            this.f16053p = 1.0f;
            this.f16057t = SetSpanOperation.SPAN_MAX_PRIORITY;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f16048k = this.f16042e;
            this.f16049l = this.f16043f;
            this.f16050m = this.f16044g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f16038a;
            float f10 = this.f16054q;
            float fMin = (this.f16045h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f16055r * this.f16053p) / 2.0f, this.f16045h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f16042e;
            float f12 = this.f16044g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f16043f + f12) * 360.0f) - f13;
            this.f16039b.setColor(this.f16058u);
            this.f16039b.setAlpha(this.f16057t);
            float f15 = this.f16045h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f16041d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f16039b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f16051n) {
                Path path = this.f16052o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f16052o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f16055r * this.f16053p) / 2.0f;
                this.f16052o.moveTo(0.0f, 0.0f);
                this.f16052o.lineTo(this.f16055r * this.f16053p, 0.0f);
                Path path3 = this.f16052o;
                float f13 = this.f16055r;
                float f14 = this.f16053p;
                path3.lineTo((f13 * f14) / 2.0f, this.f16056s * f14);
                this.f16052o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f16045h / 2.0f));
                this.f16052o.close();
                this.f16040c.setColor(this.f16058u);
                this.f16040c.setAlpha(this.f16057t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f16052o, this.f16040c);
                canvas.restore();
            }
        }

        int c() {
            return this.f16057t;
        }

        float d() {
            return this.f16043f;
        }

        int e() {
            return this.f16046i[f()];
        }

        int f() {
            return (this.f16047j + 1) % this.f16046i.length;
        }

        float g() {
            return this.f16042e;
        }

        int h() {
            return this.f16046i[this.f16047j];
        }

        float i() {
            return this.f16049l;
        }

        float j() {
            return this.f16050m;
        }

        float k() {
            return this.f16048k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f16048k = 0.0f;
            this.f16049l = 0.0f;
            this.f16050m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f16057t = i10;
        }

        void o(float f10, float f11) {
            this.f16055r = (int) f10;
            this.f16056s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f16053p) {
                this.f16053p = f10;
            }
        }

        void q(float f10) {
            this.f16054q = f10;
        }

        void r(int i10) {
            this.f16058u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f16039b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f16047j = i10;
            this.f16058u = this.f16046i[i10];
        }

        void u(int[] iArr) {
            this.f16046i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f16043f = f10;
        }

        void w(float f10) {
            this.f16044g = f10;
        }

        void x(boolean z10) {
            if (this.f16051n != z10) {
                this.f16051n = z10;
            }
        }

        void y(float f10) {
            this.f16042e = f10;
        }

        void z(float f10) {
            this.f16045h = f10;
            this.f16039b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f16030c = ((Context) g.g(context)).getResources();
        c cVar = new c();
        this.f16028a = cVar;
        cVar.u(f16027i);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY;
        int i13 = (i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY;
        int i14 = (i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY;
        int i15 = i10 & SetSpanOperation.SPAN_MAX_PRIORITY;
        return ((i12 + ((int) ((((i11 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & SetSpanOperation.SPAN_MAX_PRIORITY) - i15))));
    }

    private void h(float f10) {
        this.f16029b = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f16028a;
        float f14 = this.f16030c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f16028a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f16025g);
        valueAnimatorOfFloat.addListener(new C0280b(cVar));
        this.f16031d = valueAnimatorOfFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f16033f) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f16026h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f16026h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f16032e) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public void d(boolean z10) {
        this.f16028a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f16029b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f16028a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f16028a.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f16028a.u(iArr);
        this.f16028a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f16028a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f16028a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f16031d.isRunning();
    }

    public void j(float f10, float f11) {
        this.f16028a.y(f10);
        this.f16028a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f16028a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f16028a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f16028a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f16031d.cancel();
        this.f16028a.A();
        if (this.f16028a.d() != this.f16028a.g()) {
            this.f16033f = true;
            this.f16031d.setDuration(666L);
            this.f16031d.start();
        } else {
            this.f16028a.t(0);
            this.f16028a.m();
            this.f16031d.setDuration(1332L);
            this.f16031d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f16031d.cancel();
        h(0.0f);
        this.f16028a.x(false);
        this.f16028a.t(0);
        this.f16028a.m();
        invalidateSelf();
    }
}
