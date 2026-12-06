package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import io.sentry.metrics.MetricsBatchProcessor;

/* JADX INFO: loaded from: classes.dex */
public class g extends RecyclerView.A {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected PointF f15962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f15963l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f15965n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f15960i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f15961j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15964m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f15966o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f15967p = 0;

    public g(Context context) {
        this.f15963l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f15964m) {
            this.f15965n = v(this.f15963l);
            this.f15964m = true;
        }
        return this.f15965n;
    }

    private int y(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    protected int B() {
        PointF pointF = this.f15962k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.y;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    protected void C(RecyclerView.A.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(pointFA);
        this.f15962k = pointFA;
        this.f15966o = (int) (pointFA.x * 10000.0f);
        this.f15967p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f15966o * 1.2f), (int) (this.f15967p * 1.2f), (int) (x(MetricsBatchProcessor.MAX_QUEUE_SIZE) * 1.2f), this.f15960i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void l(int i10, int i11, RecyclerView.B b10, RecyclerView.A.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f15966o = y(this.f15966o, i10);
        int iY = y(this.f15967p, i11);
        this.f15967p = iY;
        if (this.f15966o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void n() {
        this.f15967p = 0;
        this.f15966o = 0;
        this.f15962k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A
    protected void o(View view, RecyclerView.B b10, RecyclerView.A.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f15961j);
        }
    }

    public int s(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    public int t(View view, int i10) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.p()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.V(view) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, pVarE.Y(view) + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, pVarE.i0(), pVarE.s0() - pVarE.j0(), i10);
    }

    public int u(View view, int i10) {
        RecyclerView.p pVarE = e();
        if (pVarE == null || !pVarE.q()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(pVarE.Z(view) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, pVarE.T(view) + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin, pVarE.k0(), pVarE.b0() - pVarE.h0(), i10);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i10) {
        return (int) Math.ceil(((double) x(i10)) / 0.3356d);
    }

    protected int x(int i10) {
        return (int) Math.ceil(Math.abs(i10) * A());
    }

    protected int z() {
        PointF pointF = this.f15962k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.x;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }
}
