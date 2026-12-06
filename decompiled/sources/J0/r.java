package J0;

import S0.C0880l;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import com.facebook.react.uimanager.ViewDefaults;
import com.google.common.collect.AbstractC1768x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p152l0.C2212t;
import p152l0.InterfaceC2196c;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class r implements L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r0.g.a f4063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p1.s.a f4064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private D.a f4065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private K0.a.InterfaceC0091a f4066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2196c f4067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O0.k f4068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f4069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f4072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f4073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4074o;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final S0.u f4075a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private r0.g.a f4078d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p1.s.a f4080f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private O0.e.a f4081g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private A0.w f4082h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private O0.k f4083i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f4076b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f4077c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4079e = true;

        public a(S0.u uVar, p1.s.a aVar) {
            this.f4075a = uVar;
            this.f4080f = aVar;
        }

        public static /* synthetic */ D.a c(a aVar, r0.g.a aVar2) {
            aVar.getClass();
            return new W.b(aVar2, aVar.f4075a);
        }

        private K6.r g(int i10) {
            K6.r rVar;
            K6.r rVar2;
            K6.r rVar3 = (K6.r) this.f4076b.get(Integer.valueOf(i10));
            if (rVar3 != null) {
                return rVar3;
            }
            final r0.g.a aVar = (r0.g.a) AbstractC2240a.e(this.f4078d);
            if (i10 == 0) {
                int i11 = DashMediaSource.Factory.f14541l;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(D.a.class);
                rVar = new K6.r() { // from class: J0.m
                    @Override // K6.r
                    public final Object get() {
                        return r.n(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int i12 = HlsMediaSource.Factory.f14738p;
                        final Class clsAsSubclass2 = HlsMediaSource.Factory.class.asSubclass(D.a.class);
                        rVar = new K6.r() { // from class: J0.o
                            @Override // K6.r
                            public final Object get() {
                                return r.n(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i10 == 3) {
                        int i13 = RtspMediaSource$Factory.f15014c;
                        final Class clsAsSubclass3 = RtspMediaSource$Factory.class.asSubclass(D.a.class);
                        rVar2 = new K6.r() { // from class: J0.p
                            @Override // K6.r
                            public final Object get() {
                                return r.m(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i10);
                        }
                        rVar2 = new K6.r() { // from class: J0.q
                            @Override // K6.r
                            public final Object get() {
                                return r.a.c(this.f4060a, aVar);
                            }
                        };
                    }
                    this.f4076b.put(Integer.valueOf(i10), rVar2);
                    return rVar2;
                }
                int i14 = SsMediaSource.Factory.f15045k;
                final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(D.a.class);
                rVar = new K6.r() { // from class: J0.n
                    @Override // K6.r
                    public final Object get() {
                        return r.n(clsAsSubclass4, aVar);
                    }
                };
            }
            rVar2 = rVar;
            this.f4076b.put(Integer.valueOf(i10), rVar2);
            return rVar2;
        }

        public D.a f(int i10) {
            D.a aVar = (D.a) this.f4077c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            D.a aVar2 = (D.a) g(i10).get();
            O0.e.a aVar3 = this.f4081g;
            if (aVar3 != null) {
                aVar2.e(aVar3);
            }
            A0.w wVar = this.f4082h;
            if (wVar != null) {
                aVar2.f(wVar);
            }
            O0.k kVar = this.f4083i;
            if (kVar != null) {
                aVar2.d(kVar);
            }
            aVar2.a(this.f4080f);
            aVar2.b(this.f4079e);
            this.f4077c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public void h(O0.e.a aVar) {
            this.f4081g = aVar;
            Iterator it = this.f4077c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).e(aVar);
            }
        }

        public void i(r0.g.a aVar) {
            if (aVar != this.f4078d) {
                this.f4078d = aVar;
                this.f4076b.clear();
                this.f4077c.clear();
            }
        }

        public void j(A0.w wVar) {
            this.f4082h = wVar;
            Iterator it = this.f4077c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).f(wVar);
            }
        }

        public void k(int i10) {
            S0.u uVar = this.f4075a;
            if (uVar instanceof C0880l) {
                ((C0880l) uVar).l(i10);
            }
        }

        public void l(O0.k kVar) {
            this.f4083i = kVar;
            Iterator it = this.f4077c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).d(kVar);
            }
        }

        public void m(boolean z10) {
            this.f4079e = z10;
            this.f4075a.b(z10);
            Iterator it = this.f4077c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).b(z10);
            }
        }

        public void n(p1.s.a aVar) {
            this.f4080f = aVar;
            this.f4075a.a(aVar);
            Iterator it = this.f4077c.values().iterator();
            while (it.hasNext()) {
                ((D.a) it.next()).a(aVar);
            }
        }
    }

    public r(Context context, S0.u uVar) {
        this(new r0.l.a(context), uVar);
    }

    public static /* synthetic */ InterfaceC0884p[] g(r rVar, C2212t c2212t) {
        return new InterfaceC0884p[]{rVar.f4064e.a(c2212t) ? new p205p1.o(rVar.f4064e.c(c2212t), c2212t) : new b(c2212t)};
    }

    private static D k(p152l0.x xVar, D d10) {
        l0.x.d dVar = xVar.f31498f;
        if (dVar.f31524b == 0 && dVar.f31526d == Long.MIN_VALUE && !dVar.f31528f) {
            return d10;
        }
        l0.x.d dVar2 = xVar.f31498f;
        return new C0789f(d10, dVar2.f31524b, dVar2.f31526d, !dVar2.f31529g, dVar2.f31527e, dVar2.f31528f);
    }

    private D l(p152l0.x xVar, D d10) {
        AbstractC2240a.e(xVar.f31494b);
        l0.x.b bVar = xVar.f31494b.f31590d;
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a m(Class cls) {
        try {
            return (D.a) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D.a n(Class cls, r0.g.a aVar) {
        try {
            return (D.a) cls.getConstructor(r0.g.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // J0.D.a
    public D c(p152l0.x xVar) {
        AbstractC2240a.e(xVar.f31494b);
        String scheme = xVar.f31494b.f31587a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((D.a) AbstractC2240a.e(this.f4065f)).c(xVar);
        }
        if (Objects.equals(xVar.f31494b.f31588b, "application/x-image-uri")) {
            long jU0 = p191o0.N.U0(xVar.f31494b.f31596j);
            android.support.v4.media.session.b.a(AbstractC2240a.e(null));
            return new C0804v.b(jU0, null).c(xVar);
        }
        l0.x.h hVar = xVar.f31494b;
        int iG0 = p191o0.N.G0(hVar.f31587a, hVar.f31588b);
        if (xVar.f31494b.f31596j != -9223372036854775807L) {
            this.f4062c.k(1);
        }
        try {
            D.a aVarF = this.f4062c.f(iG0);
            l0.x.g.a aVarA = xVar.f31496d.a();
            if (xVar.f31496d.f31569a == -9223372036854775807L) {
                aVarA.k(this.f4069j);
            }
            if (xVar.f31496d.f31572d == -3.4028235E38f) {
                aVarA.j(this.f4072m);
            }
            if (xVar.f31496d.f31573e == -3.4028235E38f) {
                aVarA.h(this.f4073n);
            }
            if (xVar.f31496d.f31570b == -9223372036854775807L) {
                aVarA.i(this.f4070k);
            }
            if (xVar.f31496d.f31571c == -9223372036854775807L) {
                aVarA.g(this.f4071l);
            }
            l0.x.g gVarF = aVarA.f();
            if (!gVarF.equals(xVar.f31496d)) {
                xVar = xVar.a().b(gVarF).a();
            }
            D dC = aVarF.c(xVar);
            AbstractC1768x abstractC1768x = ((l0.x.h) p191o0.N.i(xVar.f31494b)).f31593g;
            if (!abstractC1768x.isEmpty()) {
                D[] dArr = new D[abstractC1768x.size() + 1];
                dArr[0] = dC;
                for (int i10 = 0; i10 < abstractC1768x.size(); i10++) {
                    if (this.f4074o) {
                        final C2212t c2212tK = new C2212t.b().o0(((l0.x.k) abstractC1768x.get(i10)).f31615b).e0(((l0.x.k) abstractC1768x.get(i10)).f31616c).q0(((l0.x.k) abstractC1768x.get(i10)).f31617d).m0(((l0.x.k) abstractC1768x.get(i10)).f31618e).c0(((l0.x.k) abstractC1768x.get(i10)).f31619f).a0(((l0.x.k) abstractC1768x.get(i10)).f31620g).K();
                        W.b bVar = new W.b(this.f4063d, new S0.u() { // from class: J0.l
                            @Override // S0.u
                            public final InterfaceC0884p[] e() {
                                return r.g(this.f4042b, c2212tK);
                            }
                        });
                        O0.k kVar = this.f4068i;
                        if (kVar != null) {
                            bVar.d(kVar);
                        }
                        dArr[i10 + 1] = bVar.c(p152l0.x.b(((l0.x.k) abstractC1768x.get(i10)).f31614a.toString()));
                    } else {
                        g0.b bVar2 = new g0.b(this.f4063d);
                        O0.k kVar2 = this.f4068i;
                        if (kVar2 != null) {
                            bVar2.b(kVar2);
                        }
                        dArr[i10 + 1] = bVar2.a((l0.x.k) abstractC1768x.get(i10), -9223372036854775807L);
                    }
                }
                dC = new O(dArr);
            }
            return l(xVar, k(xVar, dC));
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // J0.D.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r b(boolean z10) {
        this.f4074o = z10;
        this.f4062c.m(z10);
        return this;
    }

    @Override // J0.D.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public r e(O0.e.a aVar) {
        this.f4062c.h((O0.e.a) AbstractC2240a.e(aVar));
        return this;
    }

    public r p(r0.g.a aVar) {
        this.f4063d = aVar;
        this.f4062c.i(aVar);
        return this;
    }

    @Override // J0.D.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public r f(A0.w wVar) {
        this.f4062c.j((A0.w) AbstractC2240a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // J0.D.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public r d(O0.k kVar) {
        this.f4068i = (O0.k) AbstractC2240a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f4062c.l(kVar);
        return this;
    }

    public r s(K0.a.InterfaceC0091a interfaceC0091a, InterfaceC2196c interfaceC2196c) {
        this.f4066g = (K0.a.InterfaceC0091a) AbstractC2240a.e(interfaceC0091a);
        this.f4067h = (InterfaceC2196c) AbstractC2240a.e(interfaceC2196c);
        return this;
    }

    @Override // J0.D.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public r a(p1.s.a aVar) {
        this.f4064e = (p1.s.a) AbstractC2240a.e(aVar);
        this.f4062c.n(aVar);
        return this;
    }

    public r(r0.g.a aVar) {
        this(aVar, new C0880l());
    }

    public r(r0.g.a aVar, S0.u uVar) {
        this.f4063d = aVar;
        p205p1.h hVar = new p205p1.h();
        this.f4064e = hVar;
        a aVar2 = new a(uVar, hVar);
        this.f4062c = aVar2;
        aVar2.i(aVar);
        this.f4069j = -9223372036854775807L;
        this.f4070k = -9223372036854775807L;
        this.f4071l = -9223372036854775807L;
        this.f4072m = -3.4028235E38f;
        this.f4073n = -3.4028235E38f;
        this.f4074o = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements InterfaceC0884p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2212t f4084a;

        public b(C2212t c2212t) {
            this.f4084a = c2212t;
        }

        @Override // S0.InterfaceC0884p
        public void b(S0.r rVar) {
            S0.O oB = rVar.b(0, 3);
            rVar.j(new S0.J.b(-9223372036854775807L));
            rVar.r();
            oB.d(this.f4084a.a().o0("text/x-unknown").O(this.f4084a.f31420n).K());
        }

        @Override // S0.InterfaceC0884p
        public int d(InterfaceC0885q interfaceC0885q, S0.I i10) {
            return interfaceC0885q.b(ViewDefaults.NUMBER_OF_LINES) == -1 ? -1 : 0;
        }

        @Override // S0.InterfaceC0884p
        public boolean i(InterfaceC0885q interfaceC0885q) {
            return true;
        }

        @Override // S0.InterfaceC0884p
        public void release() {
        }

        @Override // S0.InterfaceC0884p
        public void a(long j10, long j11) {
        }
    }
}
