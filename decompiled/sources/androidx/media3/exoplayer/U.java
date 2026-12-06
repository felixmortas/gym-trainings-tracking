package androidx.media3.exoplayer;

import A0.InterfaceC0681m;
import J0.C0785b;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.google.common.collect.AbstractC1768x;
import io.sentry.SentryLockReason;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.vendor.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p191o0.InterfaceC2252m;
import p295w0.InterfaceC2333a;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
final class U implements Handler.Callback, J0.C.a, N0.D.a, p0.d, C1220g.a, r0.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final long f14334e0 = p191o0.N.A1(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private e f14335A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14336B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14337C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f14338D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f14339E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f14341G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f14342H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f14343I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f14344Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f14345R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f14346S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f14347T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private h f14348U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f14349V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private long f14350W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f14351X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f14352Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private C1221h f14353Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0[] f14354a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long f14355a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f14356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0[] f14358c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ExoPlayer.c f14359c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.D f14360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N0.E f14362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final V f14363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O0.d f14364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC2252m f14365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HandlerThread f14366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Looper f14367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l0.K.c f14368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final l0.K.b f14369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f14370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f14371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C1220g f14372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f14373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2243d f14374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f14375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a0 f14376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p0 f14377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p282v0.B f14378u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f14379v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final x1 f14380w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f14381x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p282v0.F f14382y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q0 f14383z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f14357b0 = -9223372036854775807L;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f14340F = -9223372036854775807L;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private p152l0.K f14361d0 = p152l0.K.f31072a;

    class a implements t0.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.t0.a
        public void a() {
            U.this.f14345R = true;
        }

        @Override // androidx.media3.exoplayer.t0.a
        public void b() {
            if (U.this.f14381x || U.this.f14346S) {
                U.this.f14365h.j(2);
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f14385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J0.d0 f14386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f14387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f14388d;

        /* synthetic */ b(List list, J0.d0 d0Var, int i10, long j10, a aVar) {
            this(list, d0Var, i10, j10);
        }

        private b(List list, J0.d0 d0Var, int i10, long j10) {
            this.f14385a = list;
            this.f14386b = d0Var;
            this.f14387c = i10;
            this.f14388d = j10;
        }
    }

    private static class c {
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f14389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f14391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f14392d;

        public d(r0 r0Var) {
            this.f14389a = r0Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f14392d;
            if ((obj == null) != (dVar.f14392d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f14390b - dVar.f14390b;
            return i10 != 0 ? i10 : p191o0.N.n(this.f14391c, dVar.f14391c);
        }

        public void b(int i10, long j10, Object obj) {
            this.f14390b = i10;
            this.f14391c = j10;
            this.f14392d = obj;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public q0 f14394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14397e;

        public e(q0 q0Var) {
            this.f14394b = q0Var;
        }

        public void b(int i10) {
            this.f14393a |= i10 > 0;
            this.f14395c += i10;
        }

        public void c(q0 q0Var) {
            this.f14393a |= this.f14394b != q0Var;
            this.f14394b = q0Var;
        }

        public void d(int i10) {
            if (this.f14396d && this.f14397e != 5) {
                AbstractC2240a.a(i10 == 5);
                return;
            }
            this.f14393a = true;
            this.f14396d = true;
            this.f14397e = i10;
        }
    }

    public interface f {
        void a(e eVar);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J0.D.b f14398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f14402e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f14403f;

        public g(J0.D.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f14398a = bVar;
            this.f14399b = j10;
            this.f14400c = j11;
            this.f14401d = z10;
            this.f14402e = z11;
            this.f14403f = z12;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p152l0.K f14404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f14406c;

        public h(p152l0.K k10, int i10, long j10) {
            this.f14404a = k10;
            this.f14405b = i10;
            this.f14406c = j10;
        }
    }

    public U(t0[] t0VarArr, N0.D d10, N0.E e10, V v10, O0.d dVar, int i10, boolean z10, InterfaceC2333a interfaceC2333a, p282v0.F f10, p282v0.B b10, long j10, boolean z11, boolean z12, Looper looper, InterfaceC2243d interfaceC2243d, f fVar, x1 x1Var, Looper looper2, ExoPlayer.c cVar) {
        this.f14375r = fVar;
        this.f14354a = t0VarArr;
        this.f14360d = d10;
        this.f14362e = e10;
        this.f14363f = v10;
        this.f14364g = dVar;
        this.f14342H = i10;
        this.f14343I = z10;
        this.f14382y = f10;
        this.f14378u = b10;
        this.f14379v = j10;
        this.f14355a0 = j10;
        this.f14337C = z11;
        this.f14381x = z12;
        this.f14374q = interfaceC2243d;
        this.f14380w = x1Var;
        this.f14359c0 = cVar;
        this.f14370m = v10.f(x1Var);
        this.f14371n = v10.e(x1Var);
        q0 q0VarK = q0.k(e10);
        this.f14383z = q0VarK;
        this.f14335A = new e(q0VarK);
        this.f14358c = new u0[t0VarArr.length];
        u0.a aVarD = d10.d();
        for (int i11 = 0; i11 < t0VarArr.length; i11++) {
            t0VarArr[i11].q(i11, x1Var, interfaceC2243d);
            this.f14358c[i11] = t0VarArr[i11].F();
            if (aVarD != null) {
                this.f14358c[i11].G(aVarD);
            }
        }
        this.f14372o = new C1220g(this, interfaceC2243d);
        this.f14373p = new ArrayList();
        this.f14356b = com.google.common.collect.Y.h();
        this.f14368k = new l0.K.c();
        this.f14369l = new l0.K.b();
        d10.e(this, dVar);
        this.f14352Y = true;
        InterfaceC2252m interfaceC2252mE = interfaceC2243d.e(looper, null);
        this.f14376s = new a0(interfaceC2333a, interfaceC2252mE, new X.a() { // from class: androidx.media3.exoplayer.T
            @Override // androidx.media3.exoplayer.X.a
            public final X a(Y y10, long j11) {
                return this.f14333a.t(y10, j11);
            }
        }, cVar);
        this.f14377t = new p0(this, interfaceC2333a, interfaceC2252mE, x1Var);
        if (looper2 != null) {
            this.f14366i = null;
            this.f14367j = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f14366i = handlerThread;
            handlerThread.start();
            this.f14367j = handlerThread.getLooper();
        }
        this.f14365h = interfaceC2243d.e(this.f14367j, this);
    }

    private void A(t0 t0Var) {
        if (t0Var.getState() == 2) {
            t0Var.stop();
        }
    }

    private void A0() {
        X xT = this.f14376s.t();
        this.f14338D = xT != null && xT.f14427f.f14444h && this.f14337C;
    }

    private void A1(boolean z10, boolean z11) {
        this.f14339E = z10;
        this.f14340F = (!z10 || z11) ? -9223372036854775807L : this.f14374q.c();
    }

    private void B0(long j10) {
        X xT = this.f14376s.t();
        long jB = xT == null ? j10 + 1000000000000L : xT.B(j10);
        this.f14349V = jB;
        this.f14372o.c(jB);
        for (t0 t0Var : this.f14354a) {
            if (X(t0Var)) {
                t0Var.O(this.f14349V);
            }
        }
        l0();
    }

    private void B1(float f10) {
        for (X xT = this.f14376s.t(); xT != null; xT = xT.k()) {
            for (N0.x xVar : xT.p().f4951c) {
                if (xVar != null) {
                    xVar.i(f10);
                }
            }
        }
    }

    private AbstractC1768x C(N0.x[] xVarArr) {
        AbstractC1768x.a aVar = new AbstractC1768x.a();
        boolean z10 = false;
        for (N0.x xVar : xVarArr) {
            if (xVar != null) {
                p152l0.A a10 = xVar.f(0).f31417k;
                if (a10 == null) {
                    aVar.a(new p152l0.A(new l0.A.b[0]));
                } else {
                    aVar.a(a10);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.k() : AbstractC1768x.w();
    }

    private static void C0(p152l0.K k10, d dVar, l0.K.c cVar, l0.K.b bVar) {
        int i10 = k10.n(k10.h(dVar.f14392d, bVar).f31083c, cVar).f31118o;
        Object obj = k10.g(i10, bVar, true).f31082b;
        long j10 = bVar.f31084d;
        dVar.b(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private synchronized void C1(K6.r rVar, long j10) {
        long jC = this.f14374q.c() + j10;
        boolean z10 = false;
        while (!((Boolean) rVar.get()).booleanValue() && j10 > 0) {
            try {
                this.f14374q.f();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jC - this.f14374q.c();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private long D() {
        q0 q0Var = this.f14383z;
        return F(q0Var.f14979a, q0Var.f14980b.f3729a, q0Var.f14997s);
    }

    private static boolean D0(d dVar, p152l0.K k10, p152l0.K k11, int i10, boolean z10, l0.K.c cVar, l0.K.b bVar) {
        Object obj = dVar.f14392d;
        if (obj == null) {
            Pair pairG0 = G0(k10, new h(dVar.f14389a.h(), dVar.f14389a.d(), dVar.f14389a.f() == Long.MIN_VALUE ? -9223372036854775807L : p191o0.N.U0(dVar.f14389a.f())), false, i10, z10, cVar, bVar);
            if (pairG0 == null) {
                return false;
            }
            dVar.b(k10.b(pairG0.first), ((Long) pairG0.second).longValue(), pairG0.first);
            if (dVar.f14389a.f() == Long.MIN_VALUE) {
                C0(k10, dVar, cVar, bVar);
            }
            return true;
        }
        int iB = k10.b(obj);
        if (iB == -1) {
            return false;
        }
        if (dVar.f14389a.f() == Long.MIN_VALUE) {
            C0(k10, dVar, cVar, bVar);
            return true;
        }
        dVar.f14390b = iB;
        k11.h(dVar.f14392d, bVar);
        if (bVar.f31086f && k11.n(bVar.f31083c, cVar).f31117n == k11.b(dVar.f14392d)) {
            Pair pairJ = k10.j(cVar, bVar, k10.h(dVar.f14392d, bVar).f31083c, dVar.f14391c + bVar.o());
            dVar.b(k10.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    private static C2212t[] E(N0.x xVar) {
        int length = xVar != null ? xVar.length() : 0;
        C2212t[] c2212tArr = new C2212t[length];
        for (int i10 = 0; i10 < length; i10++) {
            c2212tArr[i10] = xVar.f(i10);
        }
        return c2212tArr;
    }

    private void E0(p152l0.K k10, p152l0.K k11) {
        if (k10.q() && k11.q()) {
            return;
        }
        int size = this.f14373p.size() - 1;
        while (size >= 0) {
            p152l0.K k12 = k10;
            p152l0.K k13 = k11;
            if (!D0((d) this.f14373p.get(size), k12, k13, this.f14342H, this.f14343I, this.f14368k, this.f14369l)) {
                ((d) this.f14373p.get(size)).f14389a.k(false);
                this.f14373p.remove(size);
            }
            size--;
            k10 = k12;
            k11 = k13;
        }
        Collections.sort(this.f14373p);
    }

    private long F(p152l0.K k10, Object obj, long j10) {
        k10.n(k10.h(obj, this.f14369l).f31083c, this.f14368k);
        l0.K.c cVar = this.f14368k;
        if (cVar.f31109f != -9223372036854775807L && cVar.f()) {
            l0.K.c cVar2 = this.f14368k;
            if (cVar2.f31112i) {
                return p191o0.N.U0(cVar2.a() - this.f14368k.f31109f) - (j10 + this.f14369l.o());
            }
        }
        return -9223372036854775807L;
    }

    private static g F0(p152l0.K k10, q0 q0Var, h hVar, a0 a0Var, int i10, boolean z10, l0.K.c cVar, l0.K.b bVar) {
        int i11;
        long j10;
        int iA;
        long jLongValue;
        boolean z11;
        boolean z12;
        boolean z13;
        int iA2;
        boolean z14;
        p152l0.K k11;
        l0.K.b bVar2;
        long j11;
        int i12;
        long jLongValue2;
        int iA3;
        boolean z15;
        boolean z16;
        boolean z17;
        if (k10.q()) {
            return new g(q0.l(), 0L, -9223372036854775807L, false, true, false);
        }
        J0.D.b bVar3 = q0Var.f14980b;
        Object obj = bVar3.f3729a;
        boolean Z10 = Z(q0Var, bVar);
        long jG = (q0Var.f14980b.b() || Z10) ? q0Var.f14981c : q0Var.f14997s;
        if (hVar != null) {
            i11 = -1;
            j10 = -9223372036854775807L;
            Pair pairG0 = G0(k10, hVar, true, i10, z10, cVar, bVar);
            if (pairG0 == null) {
                iA3 = k10.a(z10);
                jLongValue2 = jG;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                if (hVar.f14406c == -9223372036854775807L) {
                    iA3 = k10.h(pairG0.first, bVar).f31083c;
                    jLongValue2 = jG;
                    z15 = false;
                } else {
                    obj = pairG0.first;
                    jLongValue2 = ((Long) pairG0.second).longValue();
                    iA3 = -1;
                    z15 = true;
                }
                z16 = q0Var.f14983e == 4;
                z17 = false;
            }
            iA = iA3;
            jG = jLongValue2;
            z13 = z15;
            z11 = z16;
            z12 = z17;
        } else {
            i11 = -1;
            j10 = -9223372036854775807L;
            if (q0Var.f14979a.q()) {
                iA = k10.a(z10);
            } else if (k10.b(obj) == -1) {
                int iH0 = H0(cVar, bVar, i10, z10, obj, q0Var.f14979a, k10);
                if (iH0 == -1) {
                    iA2 = k10.a(z10);
                    z14 = true;
                } else {
                    iA2 = iH0;
                    z14 = false;
                }
                iA = iA2;
                obj = obj;
                jG = jG;
                z12 = z14;
                z11 = false;
                z13 = false;
            } else if (jG == -9223372036854775807L) {
                iA = k10.h(obj, bVar).f31083c;
                obj = obj;
            } else if (Z10) {
                q0Var.f14979a.h(bVar3.f3729a, bVar);
                if (q0Var.f14979a.n(bVar.f31083c, cVar).f31117n == q0Var.f14979a.b(bVar3.f3729a)) {
                    Pair pairJ = k10.j(cVar, bVar, k10.h(obj, bVar).f31083c, bVar.o() + jG);
                    obj = pairJ.first;
                    jLongValue = ((Long) pairJ.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = jG;
                }
                jG = jLongValue;
                iA = -1;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                obj = obj;
                iA = -1;
                z11 = false;
                z12 = false;
                z13 = false;
            }
            z11 = false;
            z12 = false;
            z13 = false;
        }
        if (iA != i11) {
            bVar2 = bVar;
            Pair pairJ2 = k10.j(cVar, bVar2, iA, -9223372036854775807L);
            k11 = k10;
            obj = pairJ2.first;
            jG = ((Long) pairJ2.second).longValue();
            j11 = j10;
        } else {
            k11 = k10;
            bVar2 = bVar;
            j11 = jG;
        }
        J0.D.b bVarK = a0Var.K(k11, obj, jG);
        int i13 = bVarK.f3733e;
        boolean z18 = bVar3.f3729a.equals(obj) && !bVar3.b() && !bVarK.b() && (i13 == i11 || ((i12 = bVar3.f3733e) != i11 && i13 >= i12));
        long j12 = j11;
        J0.D.b bVar4 = bVarK;
        boolean zV = V(Z10, bVar3, jG, bVar4, k11.h(obj, bVar2), j12);
        if (z18 || zV) {
            bVar4 = bVar3;
        }
        if (bVar4.b()) {
            if (bVar4.equals(bVar3)) {
                jG = q0Var.f14997s;
            } else {
                k11.h(bVar4.f3729a, bVar2);
                jG = bVar4.f3731c == bVar2.l(bVar4.f3730b) ? bVar2.g() : 0L;
            }
        }
        return new g(bVar4, jG, j12, z11, z12, z13);
    }

    private long G() {
        X xU = this.f14376s.u();
        if (xU == null) {
            return 0L;
        }
        long jM = xU.m();
        if (!xU.f14425d) {
            return jM;
        }
        int i10 = 0;
        while (true) {
            t0[] t0VarArr = this.f14354a;
            if (i10 >= t0VarArr.length) {
                return jM;
            }
            if (X(t0VarArr[i10]) && this.f14354a[i10].M() == xU.f14424c[i10]) {
                long jN = this.f14354a[i10].N();
                if (jN == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jN, jM);
            }
            i10++;
        }
    }

    private static Pair G0(p152l0.K k10, h hVar, boolean z10, int i10, boolean z11, l0.K.c cVar, l0.K.b bVar) {
        int iH0;
        p152l0.K k11 = hVar.f14404a;
        if (k10.q()) {
            return null;
        }
        boolean zQ = k11.q();
        p152l0.K k12 = k11;
        if (zQ) {
            k12 = k10;
        }
        try {
            Pair pairJ = k12.j(cVar, bVar, hVar.f14405b, hVar.f14406c);
            p152l0.K k13 = k12;
            if (k10.equals(k13)) {
                return pairJ;
            }
            if (k10.b(pairJ.first) != -1) {
                return (k13.h(pairJ.first, bVar).f31086f && k13.n(bVar.f31083c, cVar).f31117n == k13.b(pairJ.first)) ? k10.j(cVar, bVar, k10.h(pairJ.first, bVar).f31083c, hVar.f14406c) : pairJ;
            }
            if (z10 && (iH0 = H0(cVar, bVar, i10, z11, pairJ.first, k13, k10)) != -1) {
                return k10.j(cVar, bVar, iH0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private Pair H(p152l0.K k10) {
        if (k10.q()) {
            return Pair.create(q0.l(), 0L);
        }
        Pair pairJ = k10.j(this.f14368k, this.f14369l, k10.a(this.f14343I), -9223372036854775807L);
        J0.D.b bVarK = this.f14376s.K(k10, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (bVarK.b()) {
            k10.h(bVarK.f3729a, this.f14369l);
            jLongValue = bVarK.f3731c == this.f14369l.l(bVarK.f3730b) ? this.f14369l.g() : 0L;
        }
        return Pair.create(bVarK, Long.valueOf(jLongValue));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    static int H0(l0.K.c cVar, l0.K.b bVar, int i10, boolean z10, Object obj, p152l0.K k10, p152l0.K k11) {
        l0.K.b bVar2;
        Object obj2 = k10.n(k10.h(obj, bVar).f31083c, cVar).f31104a;
        int i11 = 0;
        for (int i12 = 0; i12 < k11.p(); i12++) {
            if (k11.n(i12, cVar).f31104a.equals(obj2)) {
                return i12;
            }
        }
        int iB = k10.b(obj);
        int i13 = k10.i();
        int iD = iB;
        int iB2 = -1;
        while (i11 < i13 && iB2 == -1) {
            l0.K.c cVar2 = cVar;
            bVar2 = bVar;
            int i14 = i10;
            boolean z11 = z10;
            p152l0.K k12 = k10;
            iD = k12.d(iD, bVar2, cVar2, i14, z11);
            if (iD == -1) {
                if (iB2 == -1) {
                    return -1;
                }
                return k11.f(iB2, bVar2).f31083c;
            }
            iB2 = k11.b(k12.m(iD));
            i11++;
            k10 = k12;
            bVar = bVar2;
            cVar = cVar2;
            i10 = i14;
            z10 = z11;
        }
        bVar2 = bVar;
        if (iB2 == -1) {
            return -1;
        }
        return k11.f(iB2, bVar2).f31083c;
    }

    private void I0(long j10) {
        long jMin = (this.f14383z.f14983e != 3 || (!this.f14381x && n1())) ? f14334e0 : 1000L;
        if (this.f14381x && n1()) {
            for (t0 t0Var : this.f14354a) {
                if (X(t0Var)) {
                    jMin = Math.min(jMin, p191o0.N.A1(t0Var.D(this.f14349V, this.f14350W)));
                }
            }
        }
        this.f14365h.k(2, j10 + jMin);
    }

    private long J() {
        return K(this.f14383z.f14995q);
    }

    private long K(long j10) {
        X xM = this.f14376s.m();
        if (xM == null) {
            return 0L;
        }
        return Math.max(0L, j10 - xM.A(this.f14349V));
    }

    private void K0(boolean z10) throws C1221h {
        J0.D.b bVar = this.f14376s.t().f14427f.f14437a;
        long jN0 = N0(bVar, this.f14383z.f14997s, true, false);
        if (jN0 != this.f14383z.f14997s) {
            q0 q0Var = this.f14383z;
            this.f14383z = S(bVar, jN0, q0Var.f14981c, q0Var.f14982d, z10, 5);
        }
    }

    private void L(J0.C c10) {
        if (this.f14376s.B(c10)) {
            this.f14376s.E(this.f14349V);
            a0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void L0(h hVar) throws Throwable {
        long jLongValue;
        J0.D.b bVarK;
        long j10;
        boolean z10;
        long j11;
        J0.D.b bVar;
        long j12;
        J0.D.b bVar2;
        X xT;
        long jG;
        q0 q0Var;
        int i10;
        int i11;
        long j13;
        J0.D.b bVar3;
        long j14;
        boolean z11;
        long jM0;
        J0.D.b bVar4;
        long j15;
        U u10 = this;
        u10.f14335A.b(1);
        Pair pairG0 = G0(u10.f14383z.f14979a, hVar, true, u10.f14342H, u10.f14343I, u10.f14368k, u10.f14369l);
        try {
            if (pairG0 != null) {
                Object obj = pairG0.first;
                jLongValue = ((Long) pairG0.second).longValue();
                long j16 = hVar.f14406c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                bVarK = u10.f14376s.K(u10.f14383z.f14979a, obj, jLongValue);
                if (bVarK.b()) {
                    u10.f14383z.f14979a.h(bVarK.f3729a, u10.f14369l);
                    jLongValue = u10.f14369l.l(bVarK.f3730b) == bVarK.f3731c ? u10.f14369l.g() : 0L;
                    z10 = true;
                    j11 = j16;
                } else {
                    j10 = 0;
                    z10 = hVar.f14406c == -9223372036854775807L;
                    j11 = j16;
                }
                if (u10.f14383z.f14979a.q()) {
                    if (pairG0 == null) {
                        if (u10.f14383z.f14983e != 1) {
                            u10.k1(4);
                        }
                        u10.z0(false, true, false, true);
                    } else {
                        if (bVarK.equals(u10.f14383z.f14980b)) {
                            try {
                                xT = u10.f14376s.t();
                                if (xT == null && xT.f14425d && jLongValue != j10) {
                                    jG = xT.f14422a.g(jLongValue, u10.f14382y);
                                } else {
                                    jG = jLongValue;
                                }
                                bVar2 = bVarK;
                                try {
                                    if (p191o0.N.A1(jG) != p191o0.N.A1(u10.f14383z.f14997s) && ((i10 = (q0Var = u10.f14383z).f14983e) == 2 || i10 == 3)) {
                                        long j17 = q0Var.f14997s;
                                        i11 = 2;
                                        z10 = z10;
                                        j13 = j17;
                                        bVar3 = bVar2;
                                        j14 = j17;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z10 = z10;
                                    bVar = bVar2;
                                    j12 = jLongValue;
                                    u10.f14383z = u10.S(bVar, j12, j11, j12, z10, 2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z10 = z10;
                                bVar2 = bVarK;
                            }
                        } else {
                            bVar2 = bVarK;
                            jG = jLongValue;
                        }
                        try {
                            if (u10.f14383z.f14983e == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            jM0 = u10.M0(bVar2, jG, z11);
                            z10 |= jLongValue != jM0;
                            try {
                                q0 q0Var2 = u10.f14383z;
                                p152l0.K k10 = q0Var2.f14979a;
                                bVar4 = bVar2;
                                j15 = j11;
                                try {
                                    u10.z1(k10, bVar4, k10, q0Var2.f14980b, j15, true);
                                    bVar3 = bVar4;
                                    j11 = j15;
                                    j14 = jM0;
                                    i11 = 2;
                                    j13 = j14;
                                    u10 = this;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bVar = bVar4;
                                    j11 = j15;
                                    j12 = jM0;
                                    u10.f14383z = u10.S(bVar, j12, j11, j12, z10, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                bVar = bVar2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bVar = bVar2;
                            j12 = jLongValue;
                            u10.f14383z = u10.S(bVar, j12, j11, j12, z10, 2);
                            throw th;
                        }
                    }
                    u10.f14383z = u10.S(bVar3, j14, j11, j13, z10, i11);
                    return;
                }
                u10.f14348U = hVar;
                z10 = z10;
                bVar3 = bVarK;
                j14 = jLongValue;
                i11 = 2;
                j13 = j14;
                u10 = this;
                u10.f14383z = u10.S(bVar3, j14, j11, j13, z10, i11);
                return;
            }
            Pair pairH = u10.H(u10.f14383z.f14979a);
            bVarK = (J0.D.b) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            z10 = !u10.f14383z.f14979a.q();
            j11 = -9223372036854775807L;
            if (u10.f14383z.f14979a.q()) {
                if (pairG0 == null) {
                    if (u10.f14383z.f14983e != 1) {
                        u10.k1(4);
                    }
                    u10.z0(false, true, false, true);
                } else {
                    if (bVarK.equals(u10.f14383z.f14980b)) {
                        xT = u10.f14376s.t();
                        if (xT == null) {
                            jG = jLongValue;
                        } else {
                            jG = jLongValue;
                        }
                        bVar2 = bVarK;
                        if (p191o0.N.A1(jG) != p191o0.N.A1(u10.f14383z.f14997s)) {
                        }
                    } else {
                        bVar2 = bVarK;
                        jG = jLongValue;
                    }
                    if (u10.f14383z.f14983e == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    jM0 = u10.M0(bVar2, jG, z11);
                    z10 |= jLongValue != jM0;
                    q0 q0Var3 = u10.f14383z;
                    p152l0.K k11 = q0Var3.f14979a;
                    bVar4 = bVar2;
                    j15 = j11;
                    u10.z1(k11, bVar4, k11, q0Var3.f14980b, j15, true);
                    bVar3 = bVar4;
                    j11 = j15;
                    j14 = jM0;
                    i11 = 2;
                    j13 = j14;
                    u10 = this;
                }
                u10.f14383z = u10.S(bVar3, j14, j11, j13, z10, i11);
                return;
            }
            u10.f14348U = hVar;
            z10 = z10;
            bVar3 = bVarK;
            j14 = jLongValue;
            i11 = 2;
            j13 = j14;
            u10 = this;
            u10.f14383z = u10.S(bVar3, j14, j11, j13, z10, i11);
            return;
        } catch (Throwable th6) {
            th = th6;
            z10 = z10;
            bVar = bVarK;
        }
        j10 = 0;
    }

    private void M(IOException iOException, int i10) {
        C1221h c1221hE = C1221h.e(iOException, i10);
        X xT = this.f14376s.t();
        if (xT != null) {
            c1221hE = c1221hE.c(xT.f14427f.f14437a);
        }
        p191o0.q.d("ExoPlayerImplInternal", "Playback error", c1221hE);
        s1(false, false);
        this.f14383z = this.f14383z.f(c1221hE);
    }

    private long M0(J0.D.b bVar, long j10, boolean z10) {
        return N0(bVar, j10, this.f14376s.t() != this.f14376s.u(), z10);
    }

    private void N(boolean z10) {
        X xM = this.f14376s.m();
        J0.D.b bVar = xM == null ? this.f14383z.f14980b : xM.f14427f.f14437a;
        boolean zEquals = this.f14383z.f14989k.equals(bVar);
        if (!zEquals) {
            this.f14383z = this.f14383z.c(bVar);
        }
        q0 q0Var = this.f14383z;
        q0Var.f14995q = xM == null ? q0Var.f14997s : xM.j();
        this.f14383z.f14996r = J();
        if ((!zEquals || z10) && xM != null && xM.f14425d) {
            v1(xM.f14427f.f14437a, xM.o(), xM.p());
        }
    }

    private long N0(J0.D.b bVar, long j10, boolean z10, boolean z11) throws C1221h {
        t1();
        A1(false, true);
        if (z11 || this.f14383z.f14983e == 3) {
            k1(2);
        }
        X xT = this.f14376s.t();
        X xK = xT;
        while (xK != null && !bVar.equals(xK.f14427f.f14437a)) {
            xK = xK.k();
        }
        if (z10 || xT != xK || (xK != null && xK.B(j10) < 0)) {
            for (t0 t0Var : this.f14354a) {
                v(t0Var);
            }
            if (xK != null) {
                while (this.f14376s.t() != xK) {
                    this.f14376s.b();
                }
                this.f14376s.H(xK);
                xK.z(1000000000000L);
                y();
            }
        }
        if (xK != null) {
            this.f14376s.H(xK);
            if (!xK.f14425d) {
                xK.f14427f = xK.f14427f.b(j10);
            } else if (xK.f14426e) {
                j10 = xK.f14422a.k(j10);
                xK.f14422a.u(j10 - this.f14370m, this.f14371n);
            }
            B0(j10);
            a0();
        } else {
            this.f14376s.f();
            B0(j10);
        }
        N(false);
        this.f14365h.j(2);
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0151  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    private void O(p152l0.K k10, boolean z10) throws Throwable {
        int i10;
        p152l0.K k11;
        long j10;
        Object obj;
        boolean z11;
        int i11;
        k10 = k10;
        g gVarF0 = F0(k10, this.f14383z, this.f14348U, this.f14376s, this.f14342H, this.f14343I, this.f14368k, this.f14369l);
        J0.D.b bVar = gVarF0.f14398a;
        long j11 = gVarF0.f14400c;
        boolean z12 = gVarF0.f14401d;
        long jM0 = gVarF0.f14399b;
        int i12 = 1;
        boolean z13 = (this.f14383z.f14980b.equals(bVar) && jM0 == this.f14383z.f14997s) ? false : true;
        try {
            if (gVarF0.f14402e) {
                if (this.f14383z.f14983e != 1) {
                    k1(4);
                }
                z0(false, false, false, true);
            }
            for (t0 t0Var : this.f14354a) {
                t0Var.u(k10);
            }
            try {
                if (z13) {
                    i10 = 4;
                    i12 = -1;
                    if (!k10.q()) {
                        for (X xT = this.f14376s.t(); xT != null; xT = xT.k()) {
                            if (xT.f14427f.f14437a.equals(bVar)) {
                                xT.f14427f = this.f14376s.v(k10, xT.f14427f);
                                xT.C();
                            }
                        }
                        jM0 = M0(bVar, jM0, z12);
                    }
                } else {
                    try {
                        try {
                            i10 = 4;
                            i12 = -1;
                            try {
                                k10 = k10;
                                if (!this.f14376s.Q(k10, this.f14349V, G())) {
                                    K0(false);
                                }
                            } catch (Throwable th) {
                                th = th;
                                k10 = k10;
                                k11 = k10;
                                q0 q0Var = this.f14383z;
                                p152l0.K k12 = q0Var.f14979a;
                                J0.D.b bVar2 = q0Var.f14980b;
                                if (gVarF0.f14403f) {
                                    j10 = jM0;
                                } else {
                                    j10 = -9223372036854775807L;
                                }
                                z1(k11, bVar, k12, bVar2, j10, false);
                                if (z13 || j11 != this.f14383z.f14981c) {
                                    q0 q0Var2 = this.f14383z;
                                    obj = q0Var2.f14980b.f3729a;
                                    p152l0.K k13 = q0Var2.f14979a;
                                    if (z13 || !z10 || k13.q() || k13.h(obj, this.f14369l).f31086f) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    long j12 = this.f14383z.f14982d;
                                    if (k11.b(obj) == i12) {
                                        i11 = i10;
                                    } else {
                                        i11 = 3;
                                    }
                                    this.f14383z = S(bVar, jM0, j11, j12, z11, i11);
                                }
                                A0();
                                E0(k11, this.f14383z.f14979a);
                                this.f14383z = this.f14383z.j(k11);
                                if (!k11.q()) {
                                    this.f14348U = null;
                                }
                                N(false);
                                this.f14365h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i10 = 4;
                            i12 = -1;
                            k11 = k10;
                            q0 q0Var3 = this.f14383z;
                            p152l0.K k14 = q0Var3.f14979a;
                            J0.D.b bVar3 = q0Var3.f14980b;
                            if (gVarF0.f14403f) {
                                j10 = jM0;
                            } else {
                                j10 = -9223372036854775807L;
                            }
                            z1(k11, bVar, k14, bVar3, j10, false);
                            if (z13) {
                                q0 q0Var4 = this.f14383z;
                                obj = q0Var4.f14980b.f3729a;
                                p152l0.K k15 = q0Var4.f14979a;
                                if (z13) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                long j13 = this.f14383z.f14982d;
                                if (k11.b(obj) == i12) {
                                    i11 = i10;
                                } else {
                                    i11 = 3;
                                }
                                this.f14383z = S(bVar, jM0, j11, j13, z11, i11);
                            } else {
                                q0 q0Var5 = this.f14383z;
                                obj = q0Var5.f14980b.f3729a;
                                p152l0.K k16 = q0Var5.f14979a;
                                if (z13) {
                                    z11 = false;
                                } else {
                                    z11 = false;
                                }
                                long j14 = this.f14383z.f14982d;
                                if (k11.b(obj) == i12) {
                                    i11 = i10;
                                } else {
                                    i11 = 3;
                                }
                                this.f14383z = S(bVar, jM0, j11, j14, z11, i11);
                            }
                            A0();
                            E0(k11, this.f14383z.f14979a);
                            this.f14383z = this.f14383z.j(k11);
                            if (!k11.q()) {
                                this.f14348U = null;
                            }
                            N(false);
                            this.f14365h.j(2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i10 = 4;
                    }
                }
                q0 q0Var6 = this.f14383z;
                z1(k10, bVar, q0Var6.f14979a, q0Var6.f14980b, gVarF0.f14403f ? jM0 : -9223372036854775807L, false);
                if (z13 || j11 != this.f14383z.f14981c) {
                    q0 q0Var7 = this.f14383z;
                    Object obj2 = q0Var7.f14980b.f3729a;
                    p152l0.K k17 = q0Var7.f14979a;
                    this.f14383z = S(bVar, jM0, j11, this.f14383z.f14982d, z13 && z10 && !k17.q() && !k17.h(obj2, this.f14369l).f31086f, k10.b(obj2) == i12 ? i10 : 3);
                }
                A0();
                E0(k10, this.f14383z.f14979a);
                this.f14383z = this.f14383z.j(k10);
                if (!k10.q()) {
                    this.f14348U = null;
                }
                N(false);
                this.f14365h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            i10 = 4;
            i12 = -1;
        }
    }

    private void O0(r0 r0Var) {
        if (r0Var.f() == -9223372036854775807L) {
            P0(r0Var);
            return;
        }
        if (this.f14383z.f14979a.q()) {
            this.f14373p.add(new d(r0Var));
            return;
        }
        d dVar = new d(r0Var);
        p152l0.K k10 = this.f14383z.f14979a;
        if (!D0(dVar, k10, k10, this.f14342H, this.f14343I, this.f14368k, this.f14369l)) {
            r0Var.k(false);
        } else {
            this.f14373p.add(dVar);
            Collections.sort(this.f14373p);
        }
    }

    private void P(J0.C c10) throws C1221h {
        if (this.f14376s.B(c10)) {
            X xM = this.f14376s.m();
            xM.q(this.f14372o.e().f31040a, this.f14383z.f14979a);
            v1(xM.f14427f.f14437a, xM.o(), xM.p());
            if (xM == this.f14376s.t()) {
                B0(xM.f14427f.f14438b);
                y();
                q0 q0Var = this.f14383z;
                J0.D.b bVar = q0Var.f14980b;
                long j10 = xM.f14427f.f14438b;
                this.f14383z = S(bVar, j10, q0Var.f14981c, j10, false, 5);
            }
            a0();
        }
    }

    private void P0(r0 r0Var) {
        if (r0Var.c() != this.f14367j) {
            this.f14365h.d(15, r0Var).a();
            return;
        }
        u(r0Var);
        int i10 = this.f14383z.f14983e;
        if (i10 == 3 || i10 == 2) {
            this.f14365h.j(2);
        }
    }

    private void Q(p152l0.E e10, float f10, boolean z10, boolean z11) {
        if (z10) {
            if (z11) {
                this.f14335A.b(1);
            }
            this.f14383z = this.f14383z.g(e10);
        }
        B1(e10.f31040a);
        for (t0 t0Var : this.f14354a) {
            if (t0Var != null) {
                t0Var.I(f10, e10.f31040a);
            }
        }
    }

    private void Q0(final r0 r0Var) {
        Looper looperC = r0Var.c();
        if (looperC.getThread().isAlive()) {
            this.f14374q.e(looperC, null).i(new Runnable() { // from class: androidx.media3.exoplayer.S
                @Override // java.lang.Runnable
                public final void run() {
                    U.g(this.f14331a, r0Var);
                }
            });
        } else {
            p191o0.q.h("TAG", "Trying to send message on a dead thread.");
            r0Var.k(false);
        }
    }

    private void R(p152l0.E e10, boolean z10) {
        Q(e10, e10.f31040a, true, z10);
    }

    private void R0(long j10) {
        for (t0 t0Var : this.f14354a) {
            if (t0Var.M() != null) {
                S0(t0Var, j10);
            }
        }
    }

    private q0 S(J0.D.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List list;
        J0.l0 l0Var;
        N0.E e10;
        this.f14352Y = (!this.f14352Y && j10 == this.f14383z.f14997s && bVar.equals(this.f14383z.f14980b)) ? false : true;
        A0();
        q0 q0Var = this.f14383z;
        J0.l0 l0Var2 = q0Var.f14986h;
        N0.E e11 = q0Var.f14987i;
        List listW = q0Var.f14988j;
        if (this.f14377t.t()) {
            X xT = this.f14376s.t();
            J0.l0 l0VarO = xT == null ? J0.l0.f4044d : xT.o();
            N0.E eP = xT == null ? this.f14362e : xT.p();
            AbstractC1768x abstractC1768xC = C(eP.f4951c);
            if (xT != null) {
                Y y10 = xT.f14427f;
                if (y10.f14439c != j11) {
                    xT.f14427f = y10.a(j11);
                }
            }
            e0();
            l0Var = l0VarO;
            e10 = eP;
            list = abstractC1768xC;
        } else {
            if (!bVar.equals(this.f14383z.f14980b)) {
                l0Var2 = J0.l0.f4044d;
                e11 = this.f14362e;
                listW = AbstractC1768x.w();
            }
            list = listW;
            l0Var = l0Var2;
            e10 = e11;
        }
        if (z10) {
            this.f14335A.d(i10);
        }
        return this.f14383z.d(bVar, j10, j11, j12, J(), l0Var, e10, list);
    }

    private void S0(t0 t0Var, long j10) {
        t0Var.m();
        if (t0Var instanceof M0.i) {
            ((M0.i) t0Var).E0(j10);
        }
    }

    private boolean T(t0 t0Var, X x10) {
        X xK = x10.k();
        if (x10.f14427f.f14442f && xK.f14425d) {
            return (t0Var instanceof M0.i) || (t0Var instanceof F0.c) || t0Var.N() >= xK.n();
        }
        return false;
    }

    private void T0(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.f14344Q != z10) {
            this.f14344Q = z10;
            if (!z10) {
                for (t0 t0Var : this.f14354a) {
                    if (!X(t0Var) && this.f14356b.remove(t0Var)) {
                        t0Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private boolean U() {
        X xU = this.f14376s.u();
        if (!xU.f14425d) {
            return false;
        }
        int i10 = 0;
        while (true) {
            t0[] t0VarArr = this.f14354a;
            if (i10 >= t0VarArr.length) {
                return true;
            }
            t0 t0Var = t0VarArr[i10];
            J0.b0 b0Var = xU.f14424c[i10];
            if (t0Var.M() != b0Var || (b0Var != null && !t0Var.j() && !T(t0Var, xU))) {
                return false;
            }
            i10++;
        }
    }

    private void U0(p152l0.E e10) {
        this.f14365h.l(16);
        this.f14372o.d(e10);
    }

    private static boolean V(boolean z10, J0.D.b bVar, long j10, J0.D.b bVar2, l0.K.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f3729a.equals(bVar2.f3729a)) {
            if (bVar.b() && bVar3.s(bVar.f3730b)) {
                return (bVar3.h(bVar.f3730b, bVar.f3731c) == 4 || bVar3.h(bVar.f3730b, bVar.f3731c) == 2) ? false : true;
            }
            if (bVar2.b() && bVar3.s(bVar2.f3730b)) {
                return true;
            }
        }
        return false;
    }

    private void V0(b bVar) throws Throwable {
        this.f14335A.b(1);
        if (bVar.f14387c != -1) {
            this.f14348U = new h(new s0(bVar.f14385a, bVar.f14386b), bVar.f14387c, bVar.f14388d);
        }
        O(this.f14377t.B(bVar.f14385a, bVar.f14386b), false);
    }

    private boolean W() {
        X xM = this.f14376s.m();
        return (xM == null || xM.r() || xM.l() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean X(t0 t0Var) {
        return t0Var.getState() != 0;
    }

    private void X0(boolean z10) {
        if (z10 == this.f14346S) {
            return;
        }
        this.f14346S = z10;
        if (z10 || !this.f14383z.f14994p) {
            return;
        }
        this.f14365h.j(2);
    }

    private boolean Y() {
        X xT = this.f14376s.t();
        long j10 = xT.f14427f.f14441e;
        if (xT.f14425d) {
            return j10 == -9223372036854775807L || this.f14383z.f14997s < j10 || !n1();
        }
        return false;
    }

    private void Y0(boolean z10) throws C1221h {
        this.f14337C = z10;
        A0();
        if (!this.f14338D || this.f14376s.u() == this.f14376s.t()) {
            return;
        }
        K0(true);
        N(false);
    }

    private static boolean Z(q0 q0Var, l0.K.b bVar) {
        J0.D.b bVar2 = q0Var.f14980b;
        p152l0.K k10 = q0Var.f14979a;
        return k10.q() || k10.h(bVar2.f3729a, bVar).f31086f;
    }

    private void a0() {
        boolean zM1 = m1();
        this.f14341G = zM1;
        if (zM1) {
            this.f14376s.m().e(this.f14349V, this.f14372o.e().f31040a, this.f14340F);
        }
        u1();
    }

    private void a1(boolean z10, int i10, boolean z11, int i11) {
        this.f14335A.b(z11 ? 1 : 0);
        this.f14383z = this.f14383z.e(z10, i11, i10);
        A1(false, false);
        m0(z10);
        if (!n1()) {
            t1();
            y1();
            return;
        }
        int i12 = this.f14383z.f14983e;
        if (i12 == 3) {
            this.f14372o.g();
            q1();
            this.f14365h.j(2);
        } else if (i12 == 2) {
            this.f14365h.j(2);
        }
    }

    private void b0() {
        this.f14335A.c(this.f14383z);
        if (this.f14335A.f14393a) {
            this.f14375r.a(this.f14335A);
            this.f14335A = new e(this.f14383z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.U.c0(long, long):void");
    }

    private void c1(p152l0.E e10) {
        U0(e10);
        R(this.f14372o.e(), true);
    }

    private boolean d0() {
        Y yS;
        this.f14376s.E(this.f14349V);
        boolean z10 = false;
        if (this.f14376s.N() && (yS = this.f14376s.s(this.f14349V, this.f14383z)) != null) {
            X xG = this.f14376s.g(yS);
            xG.f14422a.s(this, yS.f14438b);
            if (this.f14376s.t() == xG) {
                B0(yS.f14438b);
            }
            N(false);
            z10 = true;
        }
        if (!this.f14341G) {
            a0();
            return z10;
        }
        this.f14341G = W();
        u1();
        return z10;
    }

    private void d1(ExoPlayer.c cVar) {
        this.f14359c0 = cVar;
        this.f14376s.P(this.f14383z.f14979a, cVar);
    }

    private void e0() {
        boolean z10;
        X xT = this.f14376s.t();
        if (xT != null) {
            N0.E eP = xT.p();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f14354a.length) {
                    z10 = true;
                    break;
                }
                if (eP.c(i10)) {
                    if (this.f14354a[i10].g() != 1) {
                        z10 = false;
                        break;
                    } else if (eP.f4950b[i10].f36295a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            X0(z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    private void f0() {
        boolean z10;
        boolean z11 = false;
        while (l1()) {
            if (z11) {
                b0();
            }
            X x10 = (X) AbstractC2240a.e(this.f14376s.b());
            if (this.f14383z.f14980b.f3729a.equals(x10.f14427f.f14437a.f3729a)) {
                J0.D.b bVar = this.f14383z.f14980b;
                if (bVar.f3730b == -1) {
                    J0.D.b bVar2 = x10.f14427f.f14437a;
                    if (bVar2.f3730b != -1 || bVar.f3733e == bVar2.f3733e) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            Y y10 = x10.f14427f;
            J0.D.b bVar3 = y10.f14437a;
            long j10 = y10.f14438b;
            this.f14383z = S(bVar3, j10, y10.f14439c, j10, !z10, 0);
            A0();
            y1();
            if (this.f14383z.f14983e == 3) {
                q1();
            }
            r();
            z11 = true;
        }
    }

    private void f1(int i10) throws C1221h {
        this.f14342H = i10;
        if (!this.f14376s.R(this.f14383z.f14979a, i10)) {
            K0(true);
        }
        N(false);
    }

    public static /* synthetic */ void g(U u10, r0 r0Var) {
        u10.getClass();
        try {
            u10.u(r0Var);
        } catch (C1221h e10) {
            p191o0.q.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private void g0(boolean z10) {
        if (this.f14359c0.f14233a != -9223372036854775807L) {
            if (z10 || !this.f14383z.f14979a.equals(this.f14361d0)) {
                p152l0.K k10 = this.f14383z.f14979a;
                this.f14361d0 = k10;
                this.f14376s.x(k10);
            }
        }
    }

    private void g1(p282v0.F f10) {
        this.f14382y = f10;
    }

    private void h0() {
        X xU = this.f14376s.u();
        if (xU == null) {
            return;
        }
        int i10 = 0;
        if (xU.k() != null && !this.f14338D) {
            if (U()) {
                if (xU.k().f14425d || this.f14349V >= xU.k().n()) {
                    N0.E eP = xU.p();
                    X xC = this.f14376s.c();
                    N0.E eP2 = xC.p();
                    p152l0.K k10 = this.f14383z.f14979a;
                    z1(k10, xC.f14427f.f14437a, k10, xU.f14427f.f14437a, -9223372036854775807L, false);
                    if (xC.f14425d && xC.f14422a.l() != -9223372036854775807L) {
                        R0(xC.n());
                        if (xC.s()) {
                            return;
                        }
                        this.f14376s.H(xC);
                        N(false);
                        a0();
                        return;
                    }
                    for (int i11 = 0; i11 < this.f14354a.length; i11++) {
                        boolean zC = eP.c(i11);
                        boolean zC2 = eP2.c(i11);
                        if (zC && !this.f14354a[i11].z()) {
                            boolean z10 = this.f14358c[i11].g() == -2;
                            p282v0.D d10 = eP.f4950b[i11];
                            p282v0.D d11 = eP2.f4950b[i11];
                            if (!zC2 || !d11.equals(d10) || z10) {
                                S0(this.f14354a[i11], xC.n());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!xU.f14427f.f14445i && !this.f14338D) {
            return;
        }
        while (true) {
            t0[] t0VarArr = this.f14354a;
            if (i10 >= t0VarArr.length) {
                return;
            }
            t0 t0Var = t0VarArr[i10];
            J0.b0 b0Var = xU.f14424c[i10];
            if (b0Var != null && t0Var.M() == b0Var && t0Var.j()) {
                long j10 = xU.f14427f.f14441e;
                S0(t0Var, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : xU.m() + xU.f14427f.f14441e);
            }
            i10++;
        }
    }

    private void i0() throws C1221h {
        X xU = this.f14376s.u();
        if (xU == null || this.f14376s.t() == xU || xU.f14428g || !w0()) {
            return;
        }
        y();
    }

    private void i1(boolean z10) throws C1221h {
        this.f14343I = z10;
        if (!this.f14376s.S(this.f14383z.f14979a, z10)) {
            K0(true);
        }
        N(false);
    }

    private void j0() throws Throwable {
        O(this.f14377t.i(), true);
    }

    private void j1(J0.d0 d0Var) throws Throwable {
        this.f14335A.b(1);
        O(this.f14377t.C(d0Var), false);
    }

    private void k0(c cVar) {
        this.f14335A.b(1);
        throw null;
    }

    private void k1(int i10) {
        q0 q0Var = this.f14383z;
        if (q0Var.f14983e != i10) {
            if (i10 != 2) {
                this.f14357b0 = -9223372036854775807L;
            }
            this.f14383z = q0Var.h(i10);
        }
    }

    private void l0() {
        for (X xT = this.f14376s.t(); xT != null; xT = xT.k()) {
            for (N0.x xVar : xT.p().f4951c) {
                if (xVar != null) {
                    xVar.k();
                }
            }
        }
    }

    private boolean l1() {
        X xT;
        X xK;
        return n1() && !this.f14338D && (xT = this.f14376s.t()) != null && (xK = xT.k()) != null && this.f14349V >= xK.n() && xK.f14428g;
    }

    private void m0(boolean z10) {
        for (X xT = this.f14376s.t(); xT != null; xT = xT.k()) {
            for (N0.x xVar : xT.p().f4951c) {
                if (xVar != null) {
                    xVar.n(z10);
                }
            }
        }
    }

    private boolean m1() {
        if (!W()) {
            return false;
        }
        X xM = this.f14376s.m();
        long jK = K(xM.l());
        V.a aVar = new V.a(this.f14380w, this.f14383z.f14979a, xM.f14427f.f14437a, xM == this.f14376s.t() ? xM.A(this.f14349V) : xM.A(this.f14349V) - xM.f14427f.f14438b, jK, this.f14372o.e().f31040a, this.f14383z.f14990l, this.f14339E, p1(this.f14383z.f14979a, xM.f14427f.f14437a) ? this.f14378u.c() : -9223372036854775807L);
        boolean zG = this.f14363f.g(aVar);
        X xT = this.f14376s.t();
        if (zG || !xT.f14425d || jK >= 500000) {
            return zG;
        }
        if (this.f14370m <= 0 && !this.f14371n) {
            return zG;
        }
        xT.f14422a.u(this.f14383z.f14997s, false);
        return this.f14363f.g(aVar);
    }

    private void n0() {
        for (X xT = this.f14376s.t(); xT != null; xT = xT.k()) {
            for (N0.x xVar : xT.p().f4951c) {
                if (xVar != null) {
                    xVar.t();
                }
            }
        }
    }

    private boolean n1() {
        q0 q0Var = this.f14383z;
        return q0Var.f14990l && q0Var.f14992n == 0;
    }

    private boolean o1(boolean z10) {
        if (this.f14347T == 0) {
            return Y();
        }
        if (!z10) {
            return false;
        }
        if (!this.f14383z.f14985g) {
            return true;
        }
        X xT = this.f14376s.t();
        long jC = p1(this.f14383z.f14979a, xT.f14427f.f14437a) ? this.f14378u.c() : -9223372036854775807L;
        X xM = this.f14376s.m();
        return (xM.s() && xM.f14427f.f14445i) || (xM.f14427f.f14437a.b() && !xM.f14425d) || this.f14363f.a(new V.a(this.f14380w, this.f14383z.f14979a, xT.f14427f.f14437a, xT.A(this.f14349V), J(), this.f14372o.e().f31040a, this.f14383z.f14990l, this.f14339E, jC));
    }

    private boolean p1(p152l0.K k10, J0.D.b bVar) {
        if (!bVar.b() && !k10.q()) {
            k10.n(k10.h(bVar.f3729a, this.f14369l).f31083c, this.f14368k);
            if (this.f14368k.f()) {
                l0.K.c cVar = this.f14368k;
                if (cVar.f31112i && cVar.f31109f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private void q(b bVar, int i10) throws Throwable {
        this.f14335A.b(1);
        p0 p0Var = this.f14377t;
        if (i10 == -1) {
            i10 = p0Var.r();
        }
        O(p0Var.f(i10, bVar.f14385a, bVar.f14386b), false);
    }

    private void q0() {
        this.f14335A.b(1);
        z0(false, false, false, true);
        this.f14363f.i(this.f14380w);
        k1(this.f14383z.f14979a.q() ? 4 : 2);
        this.f14377t.v(this.f14364g.c());
        this.f14365h.j(2);
    }

    private void q1() {
        X xT = this.f14376s.t();
        if (xT == null) {
            return;
        }
        N0.E eP = xT.p();
        for (int i10 = 0; i10 < this.f14354a.length; i10++) {
            if (eP.c(i10) && this.f14354a[i10].getState() == 1) {
                this.f14354a[i10].start();
            }
        }
    }

    private void r() {
        N0.E eP = this.f14376s.t().p();
        for (int i10 = 0; i10 < this.f14354a.length; i10++) {
            if (eP.c(i10)) {
                this.f14354a[i10].f();
            }
        }
    }

    private void s() throws C1221h {
        y0();
    }

    private void s0() {
        try {
            z0(true, false, true, false);
            t0();
            this.f14363f.b(this.f14380w);
            k1(1);
            HandlerThread handlerThread = this.f14366i;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.f14336B = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f14366i;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.f14336B = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void s1(boolean z10, boolean z11) {
        z0(z10 || !this.f14344Q, false, true, false);
        this.f14335A.b(z11 ? 1 : 0);
        this.f14363f.c(this.f14380w);
        k1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public X t(Y y10, long j10) {
        return new X(this.f14358c, j10, this.f14360d, this.f14363f.d(), this.f14377t, y10, this.f14362e);
    }

    private void t0() {
        for (int i10 = 0; i10 < this.f14354a.length; i10++) {
            this.f14358c[i10].i();
            this.f14354a[i10].release();
        }
    }

    private void t1() {
        this.f14372o.h();
        for (t0 t0Var : this.f14354a) {
            if (X(t0Var)) {
                A(t0Var);
            }
        }
    }

    private void u(r0 r0Var) {
        if (r0Var.j()) {
            return;
        }
        try {
            r0Var.g().v(r0Var.i(), r0Var.e());
        } finally {
            r0Var.k(true);
        }
    }

    private void u0(int i10, int i11, J0.d0 d0Var) throws Throwable {
        this.f14335A.b(1);
        O(this.f14377t.z(i10, i11, d0Var), false);
    }

    private void u1() {
        X xM = this.f14376s.m();
        boolean z10 = this.f14341G || (xM != null && xM.f14422a.e());
        q0 q0Var = this.f14383z;
        if (z10 != q0Var.f14985g) {
            this.f14383z = q0Var.b(z10);
        }
    }

    private void v(t0 t0Var) {
        if (X(t0Var)) {
            this.f14372o.a(t0Var);
            A(t0Var);
            t0Var.disable();
            this.f14347T--;
        }
    }

    private void v1(J0.D.b bVar, J0.l0 l0Var, N0.E e10) {
        this.f14363f.h(this.f14380w, this.f14383z.f14979a, bVar, this.f14354a, l0Var, e10.f4951c);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0179  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0173 A[EDGE_INSN: B:151:0x0173->B:103:0x0173 BREAK  A[LOOP:1: B:95:0x014e->B:102:0x0170], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0170 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    private void w() throws C1221h {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        boolean z13;
        boolean z14;
        q0 q0Var;
        int i10;
        int i11;
        t0[] t0VarArr;
        q0 q0Var2;
        long jD = this.f14374q.d();
        this.f14365h.l(2);
        x1();
        int i12 = this.f14383z.f14983e;
        if (i12 == 1 || i12 == 4) {
            return;
        }
        X xT = this.f14376s.t();
        if (xT == null) {
            I0(jD);
            return;
        }
        p191o0.I.a("doSomeWork");
        y1();
        if (xT.f14425d) {
            this.f14350W = p191o0.N.U0(this.f14374q.c());
            xT.f14422a.u(this.f14383z.f14997s - this.f14370m, this.f14371n);
            z10 = true;
            z11 = true;
            int i13 = 0;
            while (true) {
                t0[] t0VarArr2 = this.f14354a;
                if (i13 >= t0VarArr2.length) {
                    break;
                }
                t0 t0Var = t0VarArr2[i13];
                if (X(t0Var)) {
                    t0Var.h(this.f14349V, this.f14350W);
                    z10 = z10 && t0Var.c();
                    boolean z15 = xT.f14424c[i13] != t0Var.M();
                    boolean z16 = z15 || (!z15 && t0Var.j()) || t0Var.b() || t0Var.c();
                    z11 = z11 && z16;
                    if (!z16) {
                        t0Var.w();
                    }
                }
                i13++;
            }
        } else {
            xT.f14422a.q();
            z10 = true;
            z11 = true;
        }
        long j11 = xT.f14427f.f14441e;
        if (z10 && xT.f14425d) {
            if (j11 != -9223372036854775807L) {
                j10 = -9223372036854775807L;
                if (j11 <= this.f14383z.f14997s) {
                }
                if (z12 && this.f14338D) {
                    this.f14338D = false;
                    a1(false, this.f14383z.f14992n, false, 5);
                }
                if (!z12 && xT.f14427f.f14445i) {
                    k1(4);
                    t1();
                } else if (this.f14383z.f14983e != 2 && o1(z11)) {
                    k1(3);
                    this.f14353Z = null;
                    if (n1()) {
                        A1(false, false);
                        this.f14372o.g();
                        q1();
                    }
                } else if (this.f14383z.f14983e == 3 && (this.f14347T != 0 ? !z11 : !Y())) {
                    A1(n1(), false);
                    k1(2);
                    if (this.f14339E) {
                        n0();
                        this.f14378u.d();
                    }
                    t1();
                }
                if (this.f14383z.f14983e == 2) {
                    i11 = 0;
                    while (true) {
                        t0VarArr = this.f14354a;
                        if (i11 >= t0VarArr.length) {
                            break;
                        }
                        if (!X(t0VarArr[i11]) && this.f14354a[i11].M() == xT.f14424c[i11]) {
                            this.f14354a[i11].w();
                        }
                        i11++;
                    }
                    q0Var2 = this.f14383z;
                    if (!q0Var2.f14985g || q0Var2.f14996r >= 500000 || !W()) {
                        this.f14357b0 = j10;
                    } else if (this.f14357b0 == j10) {
                        this.f14357b0 = this.f14374q.c();
                    } else if (this.f14374q.c() - this.f14357b0 >= AnrProfilingIntegration.THRESHOLD_ANR_MS) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                } else {
                    this.f14357b0 = j10;
                }
                if (n1() || this.f14383z.f14983e != 3) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                z14 = !this.f14346S && this.f14345R && z13;
                q0Var = this.f14383z;
                if (q0Var.f14994p != z14) {
                    this.f14383z = q0Var.i(z14);
                }
                this.f14345R = false;
                if (!z14 && (i10 = this.f14383z.f14983e) != 4 && (z13 || i10 == 2 || (i10 == 3 && this.f14347T != 0))) {
                    I0(jD);
                }
                p191o0.I.b();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.f14338D = false;
                a1(false, this.f14383z.f14992n, false, 5);
            }
            if (!z12) {
                if (this.f14383z.f14983e != 2) {
                    if (this.f14383z.f14983e == 3) {
                        A1(n1(), false);
                        k1(2);
                        if (this.f14339E) {
                            n0();
                            this.f14378u.d();
                        }
                        t1();
                    }
                } else if (this.f14383z.f14983e == 3) {
                    A1(n1(), false);
                    k1(2);
                    if (this.f14339E) {
                        n0();
                        this.f14378u.d();
                    }
                    t1();
                }
            } else if (this.f14383z.f14983e != 2) {
                if (this.f14383z.f14983e == 3) {
                    A1(n1(), false);
                    k1(2);
                    if (this.f14339E) {
                        n0();
                        this.f14378u.d();
                    }
                    t1();
                }
            } else if (this.f14383z.f14983e == 3) {
                A1(n1(), false);
                k1(2);
                if (this.f14339E) {
                    n0();
                    this.f14378u.d();
                }
                t1();
            }
            if (this.f14383z.f14983e == 2) {
                i11 = 0;
                while (true) {
                    t0VarArr = this.f14354a;
                    if (i11 >= t0VarArr.length) {
                        break;
                        break;
                    } else {
                        if (!X(t0VarArr[i11])) {
                        }
                        i11++;
                    }
                }
                q0Var2 = this.f14383z;
                if (!q0Var2.f14985g) {
                    this.f14357b0 = j10;
                } else {
                    this.f14357b0 = j10;
                }
            } else {
                this.f14357b0 = j10;
            }
            if (n1()) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (this.f14346S) {
            }
            q0Var = this.f14383z;
            if (q0Var.f14994p != z14) {
                this.f14383z = q0Var.i(z14);
            }
            this.f14345R = false;
            if (!z14) {
                I0(jD);
            }
            p191o0.I.b();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
            this.f14338D = false;
            a1(false, this.f14383z.f14992n, false, 5);
        }
        if (!z12) {
            if (this.f14383z.f14983e != 2) {
                if (this.f14383z.f14983e == 3) {
                    A1(n1(), false);
                    k1(2);
                    if (this.f14339E) {
                        n0();
                        this.f14378u.d();
                    }
                    t1();
                }
            } else if (this.f14383z.f14983e == 3) {
                A1(n1(), false);
                k1(2);
                if (this.f14339E) {
                    n0();
                    this.f14378u.d();
                }
                t1();
            }
        } else if (this.f14383z.f14983e != 2) {
            if (this.f14383z.f14983e == 3) {
                A1(n1(), false);
                k1(2);
                if (this.f14339E) {
                    n0();
                    this.f14378u.d();
                }
                t1();
            }
        } else if (this.f14383z.f14983e == 3) {
            A1(n1(), false);
            k1(2);
            if (this.f14339E) {
                n0();
                this.f14378u.d();
            }
            t1();
        }
        if (this.f14383z.f14983e == 2) {
            i11 = 0;
            while (true) {
                t0VarArr = this.f14354a;
                if (i11 >= t0VarArr.length) {
                    break;
                    break;
                } else {
                    if (!X(t0VarArr[i11])) {
                    }
                    i11++;
                }
            }
            q0Var2 = this.f14383z;
            if (!q0Var2.f14985g) {
                this.f14357b0 = j10;
            } else {
                this.f14357b0 = j10;
            }
        } else {
            this.f14357b0 = j10;
        }
        if (n1()) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (this.f14346S) {
        }
        q0Var = this.f14383z;
        if (q0Var.f14994p != z14) {
            this.f14383z = q0Var.i(z14);
        }
        this.f14345R = false;
        if (!z14) {
            I0(jD);
        }
        p191o0.I.b();
    }

    private boolean w0() {
        X xU = this.f14376s.u();
        N0.E eP = xU.p();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            t0[] t0VarArr = this.f14354a;
            if (i10 >= t0VarArr.length) {
                return !z10;
            }
            t0 t0Var = t0VarArr[i10];
            if (X(t0Var)) {
                boolean z11 = t0Var.M() != xU.f14424c[i10];
                if (!eP.c(i10) || z11) {
                    if (!t0Var.z()) {
                        t0Var.K(E(eP.f4951c[i10]), xU.f14424c[i10], xU.n(), xU.m(), xU.f14427f.f14437a);
                        if (this.f14346S) {
                            X0(false);
                        }
                    } else if (t0Var.c()) {
                        v(t0Var);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    private void w1(int i10, int i11, List list) throws Throwable {
        this.f14335A.b(1);
        O(this.f14377t.D(i10, i11, list), false);
    }

    private void x(int i10, boolean z10, long j10) throws C1221h {
        t0 t0Var = this.f14354a[i10];
        if (X(t0Var)) {
            return;
        }
        X xU = this.f14376s.u();
        boolean z11 = xU == this.f14376s.t();
        N0.E eP = xU.p();
        p282v0.D d10 = eP.f4950b[i10];
        C2212t[] c2212tArrE = E(eP.f4951c[i10]);
        boolean z12 = n1() && this.f14383z.f14983e == 3;
        boolean z13 = !z10 && z12;
        this.f14347T++;
        this.f14356b.add(t0Var);
        t0Var.A(d10, c2212tArrE, xU.f14424c[i10], this.f14349V, z13, z11, j10, xU.m(), xU.f14427f.f14437a);
        t0Var.v(11, new a());
        this.f14372o.b(t0Var);
        if (z12 && z11) {
            t0Var.start();
        }
    }

    private void x0() throws C1221h {
        float f10 = this.f14372o.e().f31040a;
        X xU = this.f14376s.u();
        N0.E e10 = null;
        boolean z10 = true;
        for (X xT = this.f14376s.t(); xT != null && xT.f14425d; xT = xT.k()) {
            N0.E eX = xT.x(f10, this.f14383z.f14979a);
            if (xT == this.f14376s.t()) {
                e10 = eX;
            }
            int i10 = 0;
            if (!eX.a(xT.p())) {
                if (z10) {
                    X xT2 = this.f14376s.t();
                    boolean zH = this.f14376s.H(xT2);
                    boolean[] zArr = new boolean[this.f14354a.length];
                    long jB = xT2.b((N0.E) AbstractC2240a.e(e10), this.f14383z.f14997s, zH, zArr);
                    q0 q0Var = this.f14383z;
                    boolean z11 = (q0Var.f14983e == 4 || jB == q0Var.f14997s) ? false : true;
                    q0 q0Var2 = this.f14383z;
                    this.f14383z = S(q0Var2.f14980b, jB, q0Var2.f14981c, q0Var2.f14982d, z11, 5);
                    if (z11) {
                        B0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f14354a.length];
                    while (true) {
                        t0[] t0VarArr = this.f14354a;
                        if (i10 >= t0VarArr.length) {
                            break;
                        }
                        t0 t0Var = t0VarArr[i10];
                        boolean zX = X(t0Var);
                        zArr2[i10] = zX;
                        J0.b0 b0Var = xT2.f14424c[i10];
                        if (zX) {
                            if (b0Var != t0Var.M()) {
                                v(t0Var);
                            } else if (zArr[i10]) {
                                t0Var.O(this.f14349V);
                            }
                        }
                        i10++;
                    }
                    z(zArr2, this.f14349V);
                } else {
                    this.f14376s.H(xT);
                    if (xT.f14425d) {
                        xT.a(eX, Math.max(xT.f14427f.f14438b, xT.A(this.f14349V)), false);
                    }
                }
                N(true);
                if (this.f14383z.f14983e != 4) {
                    a0();
                    y1();
                    this.f14365h.j(2);
                    return;
                }
                return;
            }
            if (xT == xU) {
                z10 = false;
            }
        }
    }

    private void x1() throws C1221h {
        if (this.f14383z.f14979a.q() || !this.f14377t.t()) {
            return;
        }
        boolean zD0 = d0();
        h0();
        i0();
        f0();
        g0(zD0);
    }

    private void y() throws C1221h {
        z(new boolean[this.f14354a.length], this.f14376s.u().n());
    }

    private void y0() throws C1221h {
        x0();
        K0(true);
    }

    private void y1() {
        X xT = this.f14376s.t();
        if (xT == null) {
            return;
        }
        long jL = xT.f14425d ? xT.f14422a.l() : -9223372036854775807L;
        if (jL != -9223372036854775807L) {
            if (!xT.s()) {
                this.f14376s.H(xT);
                N(false);
                a0();
            }
            B0(jL);
            if (jL != this.f14383z.f14997s) {
                q0 q0Var = this.f14383z;
                long j10 = jL;
                this.f14383z = S(q0Var.f14980b, j10, q0Var.f14981c, j10, true, 5);
            }
        } else {
            long jI = this.f14372o.i(xT != this.f14376s.u());
            this.f14349V = jI;
            long jA = xT.A(jI);
            c0(this.f14383z.f14997s, jA);
            if (this.f14372o.t()) {
                boolean z10 = !this.f14335A.f14396d;
                q0 q0Var2 = this.f14383z;
                this.f14383z = S(q0Var2.f14980b, jA, q0Var2.f14981c, jA, z10, 6);
            } else {
                this.f14383z.o(jA);
            }
        }
        this.f14383z.f14995q = this.f14376s.m().j();
        this.f14383z.f14996r = J();
        q0 q0Var3 = this.f14383z;
        if (q0Var3.f14990l && q0Var3.f14983e == 3 && p1(q0Var3.f14979a, q0Var3.f14980b) && this.f14383z.f14993o.f31040a == 1.0f) {
            float fB = this.f14378u.b(D(), J());
            if (this.f14372o.e().f31040a != fB) {
                U0(this.f14383z.f14993o.b(fB));
                Q(this.f14383z.f14993o, this.f14372o.e().f31040a, false, false);
            }
        }
    }

    private void z(boolean[] zArr, long j10) throws C1221h {
        X xU = this.f14376s.u();
        N0.E eP = xU.p();
        for (int i10 = 0; i10 < this.f14354a.length; i10++) {
            if (!eP.c(i10) && this.f14356b.remove(this.f14354a[i10])) {
                this.f14354a[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f14354a.length; i11++) {
            if (eP.c(i11)) {
                x(i11, zArr[i11], j10);
            }
        }
        xU.f14428g = true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[PHI: r5 r6 r8
      0x00a4: PHI (r5v3 J0.D$b) = (r5v2 J0.D$b), (r5v6 J0.D$b) binds: [B:30:0x007a, B:32:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r6v2 long) = (r6v1 long), (r6v9 long) binds: [B:30:0x007a, B:32:0x009f] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r8v3 long) = (r8v2 long), (r8v8 long) binds: [B:30:0x007a, B:32:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[PHI: r0
      0x00eb: PHI (r0v10 l0.K) = (r0v9 l0.K), (r0v9 l0.K), (r0v20 l0.K), (r0v20 l0.K) binds: [B:36:0x00b1, B:38:0x00b5, B:40:0x00c6, B:42:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    private void z0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        p152l0.K k10;
        J0.D.b bVar;
        this.f14365h.l(2);
        this.f14353Z = null;
        A1(false, true);
        this.f14372o.h();
        this.f14349V = 1000000000000L;
        for (t0 t0Var : this.f14354a) {
            try {
                v(t0Var);
            } catch (C1221h | RuntimeException e10) {
                p191o0.q.d("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (t0 t0Var2 : this.f14354a) {
                if (this.f14356b.remove(t0Var2)) {
                    try {
                        t0Var2.reset();
                    } catch (RuntimeException e11) {
                        p191o0.q.d("ExoPlayerImplInternal", "Reset failed.", e11);
                    }
                }
            }
        }
        this.f14347T = 0;
        q0 q0Var = this.f14383z;
        J0.D.b bVar2 = q0Var.f14980b;
        long jLongValue = q0Var.f14997s;
        long j10 = (this.f14383z.f14980b.b() || Z(this.f14383z, this.f14369l)) ? this.f14383z.f14981c : this.f14383z.f14997s;
        if (z11) {
            this.f14348U = null;
            Pair pairH = H(this.f14383z.f14979a);
            bVar2 = (J0.D.b) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            j10 = -9223372036854775807L;
            z14 = bVar2.equals(this.f14383z.f14980b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        this.f14376s.f();
        this.f14341G = false;
        p152l0.K kE = this.f14383z.f14979a;
        if (z12 && (kE instanceof s0)) {
            kE = ((s0) kE).E(this.f14377t.q());
            if (bVar2.f3730b != -1) {
                kE.h(bVar2.f3729a, this.f14369l);
                if (kE.n(this.f14369l.f31083c, this.f14368k).f()) {
                    k10 = kE;
                    bVar = new J0.D.b(bVar2.f3729a, bVar2.f3732d);
                } else {
                    k10 = kE;
                    bVar = bVar2;
                }
            } else {
                k10 = kE;
                bVar = bVar2;
            }
        } else {
            k10 = kE;
            bVar = bVar2;
        }
        q0 q0Var2 = this.f14383z;
        int i10 = q0Var2.f14983e;
        C1221h c1221h = z13 ? null : q0Var2.f14984f;
        J0.l0 l0Var = z14 ? J0.l0.f4044d : q0Var2.f14986h;
        N0.E e12 = z14 ? this.f14362e : q0Var2.f14987i;
        List listW = z14 ? AbstractC1768x.w() : q0Var2.f14988j;
        q0 q0Var3 = this.f14383z;
        this.f14383z = new q0(k10, bVar, j12, j11, i10, c1221h, false, l0Var, e12, listW, bVar, q0Var3.f14990l, q0Var3.f14991m, q0Var3.f14992n, q0Var3.f14993o, j11, 0L, j11, 0L, false);
        if (z12) {
            this.f14376s.G();
            this.f14377t.x();
        }
    }

    private void z1(p152l0.K k10, J0.D.b bVar, p152l0.K k11, J0.D.b bVar2, long j10, boolean z10) {
        if (!p1(k10, bVar)) {
            p152l0.E e10 = bVar.b() ? p152l0.E.f31037d : this.f14383z.f14993o;
            if (this.f14372o.e().equals(e10)) {
                return;
            }
            U0(e10);
            Q(this.f14383z.f14993o, e10.f31040a, false, false);
            return;
        }
        k10.n(k10.h(bVar.f3729a, this.f14369l).f31083c, this.f14368k);
        this.f14378u.a((l0.x.g) p191o0.N.i(this.f14368k.f31113j));
        if (j10 != -9223372036854775807L) {
            this.f14378u.e(F(k10, bVar.f3729a, j10));
            return;
        }
        if (!p191o0.N.c(!k11.q() ? k11.n(k11.h(bVar2.f3729a, this.f14369l).f31083c, this.f14368k).f31104a : null, this.f14368k.f31104a) || z10) {
            this.f14378u.e(-9223372036854775807L);
        }
    }

    public void B(long j10) {
        this.f14355a0 = j10;
    }

    public Looper I() {
        return this.f14367j;
    }

    public void J0(p152l0.K k10, int i10, long j10) {
        this.f14365h.d(3, new h(k10, i10, j10)).a();
    }

    public void W0(List list, int i10, long j10, J0.d0 d0Var) {
        this.f14365h.d(17, new b(list, d0Var, i10, j10, null)).a();
    }

    public void Z0(boolean z10, int i10, int i11) {
        this.f14365h.g(1, z10 ? 1 : 0, i10 | (i11 << 4)).a();
    }

    @Override // N0.D.a
    public void a(t0 t0Var) {
        this.f14365h.j(26);
    }

    public void b1(p152l0.E e10) {
        this.f14365h.d(4, e10).a();
    }

    @Override // N0.D.a
    public void c() {
        this.f14365h.j(10);
    }

    @Override // androidx.media3.exoplayer.p0.d
    public void d() {
        this.f14365h.l(2);
        this.f14365h.j(22);
    }

    @Override // androidx.media3.exoplayer.r0.a
    public synchronized void e(r0 r0Var) {
        if (!this.f14336B && this.f14367j.getThread().isAlive()) {
            this.f14365h.d(14, r0Var).a();
            return;
        }
        p191o0.q.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        r0Var.k(false);
    }

    public void e1(int i10) {
        this.f14365h.g(11, i10, 0).a();
    }

    public void h1(boolean z10) {
        this.f14365h.g(12, z10 ? 1 : 0, 0).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        int i11;
        X xU;
        int i12 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i13 = message.arg2;
                    a1(z10, i13 >> 4, true, i13 & 15);
                    break;
                case 2:
                    w();
                    break;
                case 3:
                    L0((h) message.obj);
                    break;
                case 4:
                    c1((p152l0.E) message.obj);
                    break;
                case 5:
                    g1((p282v0.F) message.obj);
                    break;
                case 6:
                    s1(false, true);
                    break;
                case 7:
                    s0();
                    return true;
                case 8:
                    P((J0.C) message.obj);
                    break;
                case Spacing.BLOCK /* 9 */:
                    L((J0.C) message.obj);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    x0();
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    f1(message.arg1);
                    break;
                case 12:
                    i1(message.arg1 != 0);
                    break;
                case 13:
                    T0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    O0((r0) message.obj);
                    break;
                case SentryLockReason.ANY /* 15 */:
                    Q0((r0) message.obj);
                    break;
                case 16:
                    R((p152l0.E) message.obj, false);
                    break;
                case 17:
                    V0((b) message.obj);
                    break;
                case 18:
                    q((b) message.obj, message.arg1);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    android.support.v4.media.session.b.a(message.obj);
                    k0(null);
                    break;
                case 20:
                    u0(message.arg1, message.arg2, (J0.d0) message.obj);
                    break;
                case 21:
                    j1((J0.d0) message.obj);
                    break;
                case 22:
                    j0();
                    break;
                case 23:
                    Y0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    s();
                    break;
                case 26:
                    y0();
                    break;
                case 27:
                    w1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    d1((ExoPlayer.c) message.obj);
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    q0();
                    break;
            }
        } catch (InterfaceC0681m.a e10) {
            M(e10, e10.f209a);
        } catch (C0785b e11) {
            M(e11, 1002);
        } catch (C1221h e12) {
            e = e12;
            if (e.f14713j == 1 && (xU = this.f14376s.u()) != null) {
                e = e.c(xU.f14427f.f14437a);
            }
            if (e.f14719p && (this.f14353Z == null || (i11 = e.f31034a) == 5004 || i11 == 5003)) {
                p191o0.q.i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                C1221h c1221h = this.f14353Z;
                if (c1221h != null) {
                    c1221h.addSuppressed(e);
                    e = this.f14353Z;
                } else {
                    this.f14353Z = e;
                }
                InterfaceC2252m interfaceC2252m = this.f14365h;
                interfaceC2252m.h(interfaceC2252m.d(25, e));
            } else {
                C1221h c1221h2 = this.f14353Z;
                if (c1221h2 != null) {
                    c1221h2.addSuppressed(e);
                    e = this.f14353Z;
                }
                p191o0.q.d("ExoPlayerImplInternal", "Playback error", e);
                if (e.f14713j == 1 && this.f14376s.t() != this.f14376s.u()) {
                    while (this.f14376s.t() != this.f14376s.u()) {
                        this.f14376s.b();
                    }
                    X x10 = (X) AbstractC2240a.e(this.f14376s.t());
                    b0();
                    Y y10 = x10.f14427f;
                    J0.D.b bVar = y10.f14437a;
                    long j10 = y10.f14438b;
                    this.f14383z = S(bVar, j10, y10.f14439c, j10, true, 0);
                }
                s1(true, false);
                this.f14383z = this.f14383z.f(e);
            }
        } catch (RuntimeException e13) {
            C1221h c1221hF = C1221h.f(e13, ((e13 instanceof IllegalStateException) || (e13 instanceof IllegalArgumentException)) ? 1004 : 1000);
            p191o0.q.d("ExoPlayerImplInternal", "Playback error", c1221hF);
            s1(true, false);
            this.f14383z = this.f14383z.f(c1221hF);
        } catch (p152l0.C e14) {
            int i14 = e14.f31027b;
            if (i14 == 1) {
                i10 = e14.f31026a ? 3001 : 3003;
            } else {
                if (i14 == 4) {
                    i10 = e14.f31026a ? 3002 : 3004;
                }
                M(e14, i12);
            }
            i12 = i10;
            M(e14, i12);
        } catch (p230r0.h e15) {
            M(e15, e15.f34924a);
        } catch (IOException e16) {
            M(e16, 2000);
        }
        b0();
        return true;
    }

    @Override // androidx.media3.exoplayer.C1220g.a
    public void j(p152l0.E e10) {
        this.f14365h.d(16, e10).a();
    }

    @Override // J0.C.a
    public void m(J0.C c10) {
        this.f14365h.d(8, c10).a();
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void b(J0.C c10) {
        this.f14365h.d(9, c10).a();
    }

    public void p0() {
        this.f14365h.a(29).a();
    }

    public synchronized boolean r0() {
        if (!this.f14336B && this.f14367j.getThread().isAlive()) {
            this.f14365h.j(7);
            C1(new K6.r() { // from class: androidx.media3.exoplayer.Q
                @Override // K6.r
                public final Object get() {
                    return Boolean.valueOf(this.f14330a.f14336B);
                }
            }, this.f14379v);
            return this.f14336B;
        }
        return true;
    }

    public void r1() {
        this.f14365h.a(6).a();
    }

    public void v0(int i10, int i11, J0.d0 d0Var) {
        this.f14365h.c(20, i10, i11, d0Var).a();
    }
}
