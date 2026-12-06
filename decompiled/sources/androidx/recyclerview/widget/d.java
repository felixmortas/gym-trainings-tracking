package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes.dex */
class d extends RecyclerView.o implements RecyclerView.t {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f15900D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f15901E = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f15902A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Runnable f15903B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RecyclerView.u f15904C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f15907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f15908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f15911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f15912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f15913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f15914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f15915k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f15916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f15917m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f15918n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f15919o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f15920p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f15923s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f15930z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15921q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f15922r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f15924t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f15925u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15926v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15927w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f15928x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f15929y = new int[2];

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    class b extends RecyclerView.u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15933a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15933a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f15933a) {
                this.f15933a = false;
                return;
            }
            if (((Float) d.this.f15930z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.f15902A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.f15902A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    private class C0277d implements ValueAnimator.AnimatorUpdateListener {
        C0277d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f15907c.setAlpha(iFloatValue);
            d.this.f15908d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f15930z = valueAnimatorOfFloat;
        this.f15902A = 0;
        this.f15903B = new a();
        this.f15904C = new b();
        this.f15907c = stateListDrawable;
        this.f15908d = drawable;
        this.f15911g = stateListDrawable2;
        this.f15912h = drawable2;
        this.f15909e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f15910f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f15913i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f15914j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f15905a = i11;
        this.f15906b = i12;
        stateListDrawable.setAlpha(SetSpanOperation.SPAN_MAX_PRIORITY);
        drawable.setAlpha(SetSpanOperation.SPAN_MAX_PRIORITY);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0277d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f10));
        if (Math.abs(this.f15916l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f15917m, fMax, iArrP, this.f15923s.computeVerticalScrollRange(), this.f15923s.computeVerticalScrollOffset(), this.f15922r);
        if (iX != 0) {
            this.f15923s.scrollBy(0, iX);
        }
        this.f15917m = fMax;
    }

    private void k() {
        this.f15923s.removeCallbacks(this.f15903B);
    }

    private void l() {
        this.f15923s.f1(this);
        this.f15923s.g1(this);
        this.f15923s.h1(this.f15904C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f15922r;
        int i11 = this.f15913i;
        int i12 = i10 - i11;
        int i13 = this.f15919o;
        int i14 = this.f15918n;
        int i15 = i13 - (i14 / 2);
        this.f15911g.setBounds(0, 0, i14, i11);
        this.f15912h.setBounds(0, 0, this.f15921q, this.f15914j);
        canvas.translate(0.0f, i12);
        this.f15912h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f15911g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f15921q;
        int i11 = this.f15909e;
        int i12 = i10 - i11;
        int i13 = this.f15916l;
        int i14 = this.f15915k;
        int i15 = i13 - (i14 / 2);
        this.f15907c.setBounds(0, 0, i11, i14);
        this.f15908d.setBounds(0, 0, this.f15910f, this.f15922r);
        if (!s()) {
            canvas.translate(i12, 0.0f);
            this.f15908d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f15907c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f15908d.draw(canvas);
        canvas.translate(this.f15909e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f15907c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f15909e, -i15);
    }

    private int[] o() {
        int[] iArr = this.f15929y;
        int i10 = this.f15906b;
        iArr[0] = i10;
        iArr[1] = this.f15921q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f15928x;
        int i10 = this.f15906b;
        iArr[0] = i10;
        iArr[1] = this.f15922r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f10));
        if (Math.abs(this.f15919o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f15920p, fMax, iArrO, this.f15923s.computeHorizontalScrollRange(), this.f15923s.computeHorizontalScrollOffset(), this.f15921q);
        if (iX != 0) {
            this.f15923s.scrollBy(iX, 0);
        }
        this.f15920p = fMax;
    }

    private boolean s() {
        return AbstractC1099b0.z(this.f15923s) == 1;
    }

    private void w(int i10) {
        k();
        this.f15923s.postDelayed(this.f15903B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f15923s.j(this);
        this.f15923s.m(this);
        this.f15923s.n(this.f15904C);
    }

    public void A() {
        int i10 = this.f15902A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f15930z.cancel();
            }
        }
        this.f15902A = 1;
        ValueAnimator valueAnimator = this.f15930z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f15930z.setDuration(500L);
        this.f15930z.setStartDelay(0L);
        this.f15930z.start();
    }

    void B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f15923s.computeVerticalScrollRange();
        int i12 = this.f15922r;
        this.f15924t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f15905a;
        int iComputeHorizontalScrollRange = this.f15923s.computeHorizontalScrollRange();
        int i13 = this.f15921q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f15905a;
        this.f15925u = z10;
        boolean z11 = this.f15924t;
        if (!z11 && !z10) {
            if (this.f15926v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f15916l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f15915k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f15925u) {
            float f11 = i13;
            this.f15919o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f15918n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f15926v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f15926v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f15927w = 1;
                    this.f15920p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f15927w = 2;
                    this.f15917m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f15926v == 2) {
            this.f15917m = 0.0f;
            this.f15920p = 0.0f;
            y(1);
            this.f15927w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f15926v == 2) {
            A();
            if (this.f15927w == 1) {
                r(motionEvent.getX());
            }
            if (this.f15927w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f15926v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zT = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zU && !zT)) {
            return false;
        }
        if (zT) {
            this.f15927w = 1;
            this.f15920p = (int) motionEvent.getX();
        } else if (zU) {
            this.f15927w = 2;
            this.f15917m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void c(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
        if (this.f15921q != this.f15923s.getWidth() || this.f15922r != this.f15923s.getHeight()) {
            this.f15921q = this.f15923s.getWidth();
            this.f15922r = this.f15923s.getHeight();
            y(0);
        } else if (this.f15902A != 0) {
            if (this.f15924t) {
                n(canvas);
            }
            if (this.f15925u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f15923s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f15923s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.f15902A;
        if (i11 == 1) {
            this.f15930z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f15902A = 3;
        ValueAnimator valueAnimator = this.f15930z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f15930z.setDuration(i10);
        this.f15930z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 < this.f15922r - this.f15913i) {
            return false;
        }
        int i10 = this.f15919o;
        int i11 = this.f15918n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    boolean u(float f10, float f11) {
        if (s()) {
            if (f10 > this.f15909e) {
                return false;
            }
        } else if (f10 < this.f15921q - this.f15909e) {
            return false;
        }
        int i10 = this.f15916l;
        int i11 = this.f15915k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    void v() {
        this.f15923s.invalidate();
    }

    void y(int i10) {
        if (i10 == 2 && this.f15926v != 2) {
            this.f15907c.setState(f15900D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f15926v == 2 && i10 != 2) {
            this.f15907c.setState(f15901E);
            w(1200);
        } else if (i10 == 1) {
            w(1500);
        }
        this.f15926v = i10;
    }
}
