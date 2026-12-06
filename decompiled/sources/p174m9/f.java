package p174m9;

import C.d;
import android.os.CancellationSignal;
import android.view.View;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.D0;
import androidx.core.view.K0;
import androidx.core.view.L0;
import androidx.core.view.m1;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p001a0.b;
import p001a0.c;
import p001a0.g;
import p293vb.H;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private K0 f32268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f32269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Function1 f32270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f32271d = k.a(new Function0() { // from class: m9.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return f.m(this.f32267a);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p001a0.f f32273f;

    public static final class a implements D0 {
        a() {
        }

        @Override // androidx.core.view.D0
        public void a(K0 k10) {
            f.this.w();
        }

        @Override // androidx.core.view.D0
        public void b(K0 controller, int i10) {
            q.g(controller, "controller");
            f.this.v(controller);
        }

        @Override // androidx.core.view.D0
        public void c(K0 controller) {
            q.g(controller, "controller");
            f.this.w();
        }
    }

    private final void g(boolean z10, Float f10) {
        final K0 k10 = this.f32268a;
        if (k10 == null) {
            throw new IllegalStateException("Controller should not be null");
        }
        p001a0.f fVarB = c.b(new Function1() { // from class: m9.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f.i(this.f32264a, ((Float) obj).floatValue());
            }
        }, new Function0() { // from class: m9.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(f.j(k10));
            }
        }, z10 ? k10.e().f903d : k10.d().f903d);
        if (fVarB.u() == null) {
            fVarB.x(new g());
        }
        g spring = fVarB.u();
        q.c(spring, "spring");
        spring.d(1.0f);
        spring.f(1500.0f);
        if (f10 != null) {
            fVarB.o(f10.floatValue());
        }
        fVarB.b(new b.q() { // from class: m9.d
            @Override // a0.b.q
            public final void a(b bVar, boolean z11, float f11, float f12) {
                f.k(this.f32266a, bVar, z11, f11, f12);
            }
        });
        fVarB.q();
        this.f32273f = fVarB;
    }

    static /* synthetic */ void h(f fVar, boolean z10, Float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = null;
        }
        fVar.g(z10, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H i(f fVar, float f10) {
        fVar.s(Lb.a.d(f10));
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(K0 k10) {
        return k10.c().f903d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(f fVar, b bVar, boolean z10, float f10, float f11) {
        if (q.b(bVar, fVar.f32273f)) {
            fVar.f32273f = null;
        }
        fVar.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m(f fVar) {
        return fVar.new a();
    }

    private final a p() {
        return (a) this.f32271d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(K0 k10) {
        this.f32269b = null;
        this.f32268a = k10;
        Function1 function1 = this.f32270c;
        if (function1 != null) {
            function1.invoke(k10);
        }
        this.f32270c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        this.f32268a = null;
        this.f32269b = null;
        this.f32272e = false;
        p001a0.f fVar = this.f32273f;
        if (fVar != null) {
            fVar.d();
        }
        this.f32273f = null;
        this.f32270c = null;
        p174m9.a.f32262a.b(false);
    }

    public static /* synthetic */ void y(f fVar, View view, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        fVar.x(view, function1);
    }

    public final void l(Float f10) {
        K0 k10 = this.f32268a;
        if (k10 == null) {
            CancellationSignal cancellationSignal = this.f32269b;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
                return;
            }
            return;
        }
        p174m9.a.f32262a.b(false);
        int i10 = k10.c().f903d;
        int i11 = k10.e().f903d;
        int i12 = k10.d().f903d;
        if (f10 != null) {
            g(f10.floatValue() < 0.0f, f10);
            return;
        }
        if (i10 == i11) {
            k10.a(true);
            return;
        }
        if (i10 == i12) {
            k10.a(false);
        } else if (k10.b() >= 0.15f) {
            h(this, !this.f32272e, null, 2, null);
        } else {
            h(this, this.f32272e, null, 2, null);
        }
    }

    public final void n() {
        K0 k10 = this.f32268a;
        if (k10 != null) {
            k10.a(this.f32272e);
        }
        CancellationSignal cancellationSignal = this.f32269b;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        p001a0.f fVar = this.f32273f;
        if (fVar != null) {
            fVar.d();
        }
        w();
    }

    public final void o() {
        K0 k10 = this.f32268a;
        if (k10 == null) {
            CancellationSignal cancellationSignal = this.f32269b;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
                return;
            }
            return;
        }
        int i10 = k10.c().f903d;
        int i11 = k10.e().f903d;
        int i12 = k10.d().f903d;
        if (i10 == i11) {
            k10.a(true);
            return;
        }
        if (i10 == i12) {
            k10.a(false);
        } else if (k10.b() >= 0.15f) {
            k10.a(!this.f32272e);
        } else {
            k10.a(this.f32272e);
        }
    }

    public final int q() {
        K0 k10 = this.f32268a;
        if (k10 != null) {
            return k10.c().f903d;
        }
        throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
    }

    public final int r(int i10) {
        K0 k10 = this.f32268a;
        if (k10 == null) {
            throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
        }
        p174m9.a.f32262a.b(true);
        return s(k10.c().f903d - i10);
    }

    public final int s(int i10) {
        K0 k10 = this.f32268a;
        if (k10 == null) {
            throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
        }
        int i11 = k10.d().f903d;
        int i12 = k10.e().f903d;
        boolean z10 = this.f32272e;
        int i13 = z10 ? i12 : i11;
        int i14 = z10 ? i11 : i12;
        int iJ = Ob.k.j(i10, i11, i12);
        int i15 = k10.c().f903d - iJ;
        k10.f(d.b(0, 0, 0, iJ), 1.0f, (iJ - i13) / (i14 - i13));
        return i15;
    }

    public final boolean t() {
        return this.f32268a != null;
    }

    public final boolean u() {
        return this.f32269b != null;
    }

    public final void x(View view, Function1 function1) {
        q.g(view, "view");
        if (t()) {
            throw new IllegalStateException("Animation in progress. Can not start a new request to controlWindowInsetsAnimation()");
        }
        L0 l0G = AbstractC1099b0.G(view);
        boolean z10 = false;
        if (l0G != null && l0G.p(L0.n.b())) {
            z10 = true;
        }
        this.f32272e = z10;
        this.f32269b = new CancellationSignal();
        this.f32270c = function1;
        p174m9.a.f32262a.b(true);
        m1 m1VarK = AbstractC1099b0.K(view);
        if (m1VarK != null) {
            m1VarK.a(L0.n.b(), -1L, g.f32275a, this.f32269b, p());
        }
    }
}
