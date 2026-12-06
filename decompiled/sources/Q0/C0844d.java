package Q0;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.exoplayer.C1221h;
import com.google.common.collect.AbstractC1768x;
import io.sentry.protocol.OperatingSystem;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p152l0.C2203j;
import p152l0.C2212t;
import p152l0.InterfaceC2206m;
import p152l0.InterfaceC2209p;
import p152l0.P;
import p152l0.Q;
import p152l0.S;
import p152l0.T;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2243d;
import p191o0.InterfaceC2252m;
import p191o0.N;

/* JADX INFO: renamed from: Q0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0844d implements G, S {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Executor f5917n = new Executor() { // from class: Q0.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0844d.d(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f5919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f5920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f5921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l0.G.a f5922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC2243d f5923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet f5924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2212t f5925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f5926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC2252m f5927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Pair f5928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5930m;

    /* JADX INFO: renamed from: Q0.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f5932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Q.a f5933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l0.G.a f5934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC2243d f5935e = InterfaceC2243d.f33130a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5936f;

        public b(Context context, q qVar) {
            this.f5931a = context.getApplicationContext();
            this.f5932b = qVar;
        }

        public C0844d e() {
            AbstractC2240a.g(!this.f5936f);
            if (this.f5934d == null) {
                if (this.f5933c == null) {
                    this.f5933c = new e();
                }
                this.f5934d = new f(this.f5933c);
            }
            C0844d c0844d = new C0844d(this);
            this.f5936f = true;
            return c0844d;
        }

        public b f(InterfaceC2243d interfaceC2243d) {
            this.f5935e = interfaceC2243d;
            return this;
        }
    }

    /* JADX INFO: renamed from: Q0.d$c */
    private final class c implements t.a {
        private c() {
        }

        @Override // Q0.t.a
        public void a(T t10) {
            C0844d.this.f5925h = new C2212t.b().v0(t10.f31248a).Y(t10.f31249b).o0("video/raw").K();
            Iterator it = C0844d.this.f5924g.iterator();
            while (it.hasNext()) {
                ((InterfaceC0130d) it.next()).d(C0844d.this, t10);
            }
        }

        @Override // Q0.t.a
        public void b() {
            Iterator it = C0844d.this.f5924g.iterator();
            while (it.hasNext()) {
                ((InterfaceC0130d) it.next()).e(C0844d.this);
            }
            C0844d.q(C0844d.this);
            android.support.v4.media.session.b.a(AbstractC2240a.i(null));
            throw null;
        }

        @Override // Q0.t.a
        public void c(long j10, long j11, long j12, boolean z10) {
            if (z10 && C0844d.this.f5928k != null) {
                Iterator it = C0844d.this.f5924g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0130d) it.next()).a(C0844d.this);
                }
            }
            if (C0844d.this.f5926i != null) {
                C0844d.this.f5926i.d(j11, C0844d.this.f5923f.b(), C0844d.this.f5925h == null ? new C2212t.b().K() : C0844d.this.f5925h, null);
            }
            C0844d.q(C0844d.this);
            android.support.v4.media.session.b.a(AbstractC2240a.i(null));
            throw null;
        }
    }

    /* JADX INFO: renamed from: Q0.d$d, reason: collision with other inner class name */
    public interface InterfaceC0130d {
        void a(C0844d c0844d);

        void d(C0844d c0844d, T t10);

        void e(C0844d c0844d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0.d$e */
    static final class e implements Q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final K6.r f5938a = K6.s.a(new K6.r() { // from class: Q0.e
            @Override // K6.r
            public final Object get() {
                return C0844d.e.a();
            }
        });

        private e() {
        }

        public static /* synthetic */ Q.a a() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (Q.a) AbstractC2240a.e(cls.getMethod(OperatingSystem.JsonKeys.BUILD, new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: Q0.d$f */
    private static final class f implements l0.G.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Q.a f5939a;

        public f(Q.a aVar) {
            this.f5939a = aVar;
        }

        @Override // l0.G.a
        public p152l0.G a(Context context, C2203j c2203j, InterfaceC2206m interfaceC2206m, S s10, Executor executor, List list, long j10) throws P {
            try {
                ((l0.G.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(Q.a.class).newInstance(this.f5939a)).a(context, c2203j, interfaceC2206m, s10, executor, list, j10);
                return null;
            } catch (Exception e10) {
                throw P.a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: Q0.d$g */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Constructor f5940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f5941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f5942c;

        public static InterfaceC2209p a(float f10) {
            try {
                b();
                Object objNewInstance = f5940a.newInstance(new Object[0]);
                f5941b.invoke(objNewInstance, Float.valueOf(f10));
                android.support.v4.media.session.b.a(AbstractC2240a.e(f5942c.invoke(objNewInstance, new Object[0])));
                return null;
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        private static void b() throws ClassNotFoundException {
            if (f5940a == null || f5941b == null || f5942c == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                f5940a = cls.getConstructor(new Class[0]);
                f5941b = cls.getMethod("setRotationDegrees", Float.TYPE);
                f5942c = cls.getMethod(OperatingSystem.JsonKeys.BUILD, new Class[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0.d$h */
    final class h implements F, InterfaceC0130d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5944b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C2212t f5946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f5949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f5950h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f5953k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f5954l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f5945c = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5951i = -9223372036854775807L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f5952j = -9223372036854775807L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private F.a f5955m = F.a.f5913a;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Executor f5956n = C0844d.f5917n;

        public h(Context context) {
            this.f5943a = context;
            this.f5944b = N.i0(context);
        }

        public static /* synthetic */ void A(h hVar, F.a aVar) {
            hVar.getClass();
            aVar.c(hVar);
        }

        public static /* synthetic */ void B(h hVar, F.a aVar, T t10) {
            hVar.getClass();
            aVar.b(hVar, t10);
        }

        private void C() {
            if (this.f5946d == null) {
                return;
            }
            new ArrayList().addAll(this.f5945c);
            C2212t c2212t = (C2212t) AbstractC2240a.e(this.f5946d);
            android.support.v4.media.session.b.a(AbstractC2240a.i(null));
            new l0.u.b(C0844d.y(c2212t.f31395A), c2212t.f31426t, c2212t.f31427u).b(c2212t.f31430x).a();
            throw null;
        }

        public static /* synthetic */ void g(h hVar, F.a aVar) {
            hVar.getClass();
            aVar.a((F) AbstractC2240a.i(hVar));
        }

        public void D(List list) {
            this.f5945c.clear();
            this.f5945c.addAll(list);
        }

        @Override // Q0.C0844d.InterfaceC0130d
        public void a(C0844d c0844d) {
            final F.a aVar = this.f5955m;
            this.f5956n.execute(new Runnable() { // from class: Q0.h
                @Override // java.lang.Runnable
                public final void run() {
                    C0844d.h.A(this.f5963a, aVar);
                }
            });
        }

        @Override // Q0.F
        public boolean b() {
            return i() && C0844d.this.C();
        }

        @Override // Q0.F
        public boolean c() {
            if (!i()) {
                return false;
            }
            long j10 = this.f5951i;
            return j10 != -9223372036854775807L && C0844d.this.z(j10);
        }

        @Override // Q0.C0844d.InterfaceC0130d
        public void d(C0844d c0844d, final T t10) {
            final F.a aVar = this.f5955m;
            this.f5956n.execute(new Runnable() { // from class: Q0.f
                @Override // java.lang.Runnable
                public final void run() {
                    C0844d.h.B(this.f5958a, aVar, t10);
                }
            });
        }

        @Override // Q0.C0844d.InterfaceC0130d
        public void e(C0844d c0844d) {
            final F.a aVar = this.f5955m;
            this.f5956n.execute(new Runnable() { // from class: Q0.g
                @Override // java.lang.Runnable
                public final void run() {
                    C0844d.h.g(this.f5961a, aVar);
                }
            });
        }

        @Override // Q0.F
        public void f() {
            C0844d.this.f5920c.a();
        }

        @Override // Q0.F
        public void h(long j10, long j11) throws F.b {
            try {
                C0844d.this.F(j10, j11);
            } catch (C1221h e10) {
                C2212t c2212tK = this.f5946d;
                if (c2212tK == null) {
                    c2212tK = new C2212t.b().K();
                }
                throw new F.b(e10, c2212tK);
            }
        }

        @Override // Q0.F
        public boolean i() {
            return false;
        }

        @Override // Q0.F
        public void j(F.a aVar, Executor executor) {
            this.f5955m = aVar;
            this.f5956n = executor;
        }

        @Override // Q0.F
        public void k(Surface surface, p191o0.D d10) {
            C0844d.this.G(surface, d10);
        }

        @Override // Q0.F
        public long l(long j10, boolean z10) {
            AbstractC2240a.g(i());
            AbstractC2240a.g(this.f5944b != -1);
            long j11 = this.f5954l;
            if (j11 != -9223372036854775807L) {
                if (!C0844d.this.z(j11)) {
                    return -9223372036854775807L;
                }
                C();
                this.f5954l = -9223372036854775807L;
            }
            android.support.v4.media.session.b.a(AbstractC2240a.i(null));
            throw null;
        }

        @Override // Q0.F
        public void m(C2212t c2212t) throws F.b {
            AbstractC2240a.g(!i());
            C0844d.t(C0844d.this, c2212t);
        }

        @Override // Q0.F
        public void n() {
            C0844d.this.f5920c.l();
        }

        @Override // Q0.F
        public void o(List list) {
            if (this.f5945c.equals(list)) {
                return;
            }
            D(list);
            C();
        }

        @Override // Q0.F
        public void p(p pVar) {
            C0844d.this.I(pVar);
        }

        @Override // Q0.F
        public void q(long j10, long j11) {
            this.f5950h |= (this.f5948f == j10 && this.f5949g == j11) ? false : true;
            this.f5948f = j10;
            this.f5949g = j11;
        }

        @Override // Q0.F
        public boolean r() {
            return N.N0(this.f5943a);
        }

        @Override // Q0.F
        public void release() {
            C0844d.this.E();
        }

        @Override // Q0.F
        public void s(int i10, C2212t c2212t) {
            int i11;
            AbstractC2240a.g(i());
            if (i10 != 1 && i10 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i10);
            }
            C0844d.this.f5920c.p(c2212t.f31428v);
            if (i10 == 1 && N.f33109a < 21 && (i11 = c2212t.f31429w) != -1 && i11 != 0) {
                g.a(i11);
            }
            this.f5947e = i10;
            this.f5946d = c2212t;
            if (this.f5953k) {
                AbstractC2240a.g(this.f5952j != -9223372036854775807L);
                this.f5954l = this.f5952j;
            } else {
                C();
                this.f5953k = true;
                this.f5954l = -9223372036854775807L;
            }
        }

        @Override // Q0.F
        public void t(boolean z10) {
            C0844d.this.f5920c.h(z10);
        }

        @Override // Q0.F
        public Surface u() {
            AbstractC2240a.g(i());
            android.support.v4.media.session.b.a(AbstractC2240a.i(null));
            throw null;
        }

        @Override // Q0.F
        public void v() {
            C0844d.this.f5920c.k();
        }

        @Override // Q0.F
        public void w() {
            C0844d.this.f5920c.g();
        }

        @Override // Q0.F
        public void x(float f10) {
            C0844d.this.H(f10);
        }

        @Override // Q0.F
        public void y() {
            C0844d.this.v();
        }

        @Override // Q0.F
        public void z(boolean z10) {
            if (i()) {
                throw null;
            }
            this.f5953k = false;
            this.f5951i = -9223372036854775807L;
            this.f5952j = -9223372036854775807L;
            C0844d.this.w();
            if (z10) {
                C0844d.this.f5920c.m();
            }
        }
    }

    private Q A(C2212t c2212t) throws F.b {
        AbstractC2240a.g(this.f5930m == 0);
        C2203j c2203jY = y(c2212t.f31395A);
        if (c2203jY.f31324c == 7 && N.f33109a < 34) {
            c2203jY = c2203jY.a().e(6).a();
        }
        C2203j c2203j = c2203jY;
        final InterfaceC2252m interfaceC2252mE = this.f5923f.e((Looper) AbstractC2240a.i(Looper.myLooper()), null);
        this.f5927j = interfaceC2252mE;
        try {
            l0.G.a aVar = this.f5922e;
            Context context = this.f5918a;
            InterfaceC2206m interfaceC2206m = InterfaceC2206m.f31335a;
            Objects.requireNonNull(interfaceC2252mE);
            try {
                aVar.a(context, c2203j, interfaceC2206m, this, new Executor() { // from class: Q0.a
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        interfaceC2252mE.i(runnable);
                    }
                }, AbstractC1768x.w(), 0L);
                Pair pair = this.f5928k;
                if (pair == null) {
                    throw null;
                }
                Surface surface = (Surface) pair.first;
                p191o0.D d10 = (p191o0.D) pair.second;
                D(surface, d10.b(), d10.a());
                throw null;
            } catch (P e10) {
                e = e10;
                throw new F.b(e, c2212t);
            }
        } catch (P e11) {
            e = e11;
        }
    }

    private boolean B() {
        return this.f5930m == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C() {
        return this.f5929l == 0 && this.f5921d.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(float f10) {
        this.f5921d.j(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(p pVar) {
        this.f5926i = pVar;
    }

    public static /* synthetic */ void d(Runnable runnable) {
    }

    static /* synthetic */ p152l0.G q(C0844d c0844d) {
        c0844d.getClass();
        return null;
    }

    static /* synthetic */ Q t(C0844d c0844d, C2212t c2212t) throws F.b {
        c0844d.A(c2212t);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (B()) {
            this.f5929l++;
            this.f5921d.b();
            ((InterfaceC2252m) AbstractC2240a.i(this.f5927j)).i(new Runnable() { // from class: Q0.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5916a.x();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        int i10 = this.f5929l - 1;
        this.f5929l = i10;
        if (i10 > 0) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalStateException(String.valueOf(this.f5929l));
        }
        this.f5921d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C2203j y(C2203j c2203j) {
        return (c2203j == null || !c2203j.g()) ? C2203j.f31314h : c2203j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z(long j10) {
        return this.f5929l == 0 && this.f5921d.d(j10);
    }

    public void E() {
        if (this.f5930m == 2) {
            return;
        }
        InterfaceC2252m interfaceC2252m = this.f5927j;
        if (interfaceC2252m != null) {
            interfaceC2252m.e(null);
        }
        this.f5928k = null;
        this.f5930m = 2;
    }

    public void F(long j10, long j11) {
        if (this.f5929l == 0) {
            this.f5921d.h(j10, j11);
        }
    }

    public void G(Surface surface, p191o0.D d10) {
        Pair pair = this.f5928k;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((p191o0.D) this.f5928k.second).equals(d10)) {
            return;
        }
        this.f5928k = Pair.create(surface, d10);
        D(surface, d10.b(), d10.a());
    }

    @Override // Q0.G
    public q a() {
        return this.f5920c;
    }

    @Override // Q0.G
    public F b() {
        return this.f5919b;
    }

    public void u(InterfaceC0130d interfaceC0130d) {
        this.f5924g.add(interfaceC0130d);
    }

    public void v() {
        p191o0.D d10 = p191o0.D.f33092c;
        D(null, d10.b(), d10.a());
        this.f5928k = null;
    }

    private C0844d(b bVar) {
        Context context = bVar.f5931a;
        this.f5918a = context;
        h hVar = new h(context);
        this.f5919b = hVar;
        InterfaceC2243d interfaceC2243d = bVar.f5935e;
        this.f5923f = interfaceC2243d;
        q qVar = bVar.f5932b;
        this.f5920c = qVar;
        qVar.o(interfaceC2243d);
        this.f5921d = new t(new c(), qVar);
        this.f5922e = (l0.G.a) AbstractC2240a.i(bVar.f5934d);
        this.f5924g = new CopyOnWriteArraySet();
        this.f5930m = 0;
        u(hVar);
    }

    private void D(Surface surface, int i10, int i11) {
    }
}
