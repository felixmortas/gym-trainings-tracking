package androidx.media3.exoplayer;

import J0.C0807y;
import J0.C0808z;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2252m;
import p282v0.AbstractC2290a;
import p295w0.InterfaceC2333a;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f14955a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f14959e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC2333a f14962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC2252m f14963i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p230r0.C f14966l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J0.d0 f14964j = new J0.d0.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f14957c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14958d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f14956b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f14960f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f14961g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements J0.K, A0.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f14967a;

        public a(c cVar) {
            this.f14967a = cVar;
        }

        private Pair N(int i10, J0.D.b bVar) {
            J0.D.b bVar2 = null;
            if (bVar != null) {
                J0.D.b bVarN = p0.n(this.f14967a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(p0.s(this.f14967a, i10)), bVar2);
        }

        @Override // A0.t
        public void D(int i10, J0.D.b bVar) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14695a;
                        Pair pair = pairN;
                        p0.this.f14962h.D(((Integer) pair.first).intValue(), (J0.D.b) pair.second);
                    }
                });
            }
        }

        @Override // A0.t
        public void I(int i10, J0.D.b bVar, final int i11) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14941a;
                        Pair pair = pairN;
                        p0.this.f14962h.I(((Integer) pair.first).intValue(), (J0.D.b) pair.second, i11);
                    }
                });
            }
        }

        @Override // A0.t
        public void K(int i10, J0.D.b bVar, final Exception exc) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14720a;
                        Pair pair = pairN;
                        p0.this.f14962h.K(((Integer) pair.first).intValue(), (J0.D.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // J0.K
        public void S(int i10, J0.D.b bVar, final C0807y c0807y, final J0.B b10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14703a;
                        Pair pair = pairN;
                        p0.this.f14962h.S(((Integer) pair.first).intValue(), (J0.D.b) pair.second, c0807y, b10);
                    }
                });
            }
        }

        @Override // A0.t
        public void V(int i10, J0.D.b bVar) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14680a;
                        Pair pair = pairN;
                        p0.this.f14962h.V(((Integer) pair.first).intValue(), (J0.D.b) pair.second);
                    }
                });
            }
        }

        @Override // A0.t
        public void X(int i10, J0.D.b bVar) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14933a;
                        Pair pair = pairN;
                        p0.this.f14962h.X(((Integer) pair.first).intValue(), (J0.D.b) pair.second);
                    }
                });
            }
        }

        @Override // J0.K
        public void Z(int i10, J0.D.b bVar, final C0807y c0807y, final J0.B b10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14923a;
                        Pair pair = pairN;
                        p0.this.f14962h.Z(((Integer) pair.first).intValue(), (J0.D.b) pair.second, c0807y, b10);
                    }
                });
            }
        }

        @Override // J0.K
        public void a0(int i10, J0.D.b bVar, final J0.B b10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14502a;
                        Pair pair = pairN;
                        p0.this.f14962h.a0(((Integer) pair.first).intValue(), (J0.D.b) AbstractC2240a.e((J0.D.b) pair.second), b10);
                    }
                });
            }
        }

        @Override // J0.K
        public void e0(int i10, J0.D.b bVar, final C0807y c0807y, final J0.B b10, final IOException iOException, final boolean z10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14945a;
                        Pair pair = pairN;
                        p0.this.f14962h.e0(((Integer) pair.first).intValue(), (J0.D.b) pair.second, c0807y, b10, iOException, z10);
                    }
                });
            }
        }

        @Override // A0.t
        public void h0(int i10, J0.D.b bVar) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14953a;
                        Pair pair = pairN;
                        p0.this.f14962h.h0(((Integer) pair.first).intValue(), (J0.D.b) pair.second);
                    }
                });
            }
        }

        @Override // J0.K
        public void j0(int i10, J0.D.b bVar, final C0807y c0807y, final J0.B b10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14936a;
                        Pair pair = pairN;
                        p0.this.f14962h.j0(((Integer) pair.first).intValue(), (J0.D.b) pair.second, c0807y, b10);
                    }
                });
            }
        }

        @Override // J0.K
        public void k(int i10, J0.D.b bVar, final J0.B b10) {
            final Pair pairN = N(i10, bVar);
            if (pairN != null) {
                p0.this.f14963i.i(new Runnable() { // from class: androidx.media3.exoplayer.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        p0.a aVar = this.f14929a;
                        Pair pair = pairN;
                        p0.this.f14962h.k(((Integer) pair.first).intValue(), (J0.D.b) pair.second, b10);
                    }
                });
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J0.D f14969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J0.D.c f14970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f14971c;

        public b(J0.D d10, J0.D.c cVar, a aVar) {
            this.f14969a = d10;
            this.f14970b = cVar;
            this.f14971c = aVar;
        }
    }

    static final class c implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J0.A f14972a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14976e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f14974c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f14973b = new Object();

        public c(J0.D d10, boolean z10) {
            this.f14972a = new J0.A(d10, z10);
        }

        @Override // androidx.media3.exoplayer.b0
        public Object a() {
            return this.f14973b;
        }

        @Override // androidx.media3.exoplayer.b0
        public p152l0.K b() {
            return this.f14972a.Y();
        }

        public void c(int i10) {
            this.f14975d = i10;
            this.f14976e = false;
            this.f14974c.clear();
        }
    }

    public interface d {
        void d();
    }

    public p0(d dVar, InterfaceC2333a interfaceC2333a, InterfaceC2252m interfaceC2252m, x1 x1Var) {
        this.f14955a = x1Var;
        this.f14959e = dVar;
        this.f14962h = interfaceC2333a;
        this.f14963i = interfaceC2252m;
    }

    private void A(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVar = (c) this.f14956b.remove(i12);
            this.f14958d.remove(cVar.f14973b);
            g(i12, -cVar.f14972a.Y().p());
            cVar.f14976e = true;
            if (this.f14965k) {
                u(cVar);
            }
        }
    }

    private void g(int i10, int i11) {
        while (i10 < this.f14956b.size()) {
            ((c) this.f14956b.get(i10)).f14975d += i11;
            i10++;
        }
    }

    private void j(c cVar) {
        b bVar = (b) this.f14960f.get(cVar);
        if (bVar != null) {
            bVar.f14969a.j(bVar.f14970b);
        }
    }

    private void k() {
        Iterator it = this.f14961g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f14974c.isEmpty()) {
                j(cVar);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f14961g.add(cVar);
        b bVar = (b) this.f14960f.get(cVar);
        if (bVar != null) {
            bVar.f14969a.l(bVar.f14970b);
        }
    }

    private static Object m(Object obj) {
        return AbstractC2290a.v(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static J0.D.b n(c cVar, J0.D.b bVar) {
        for (int i10 = 0; i10 < cVar.f14974c.size(); i10++) {
            if (((J0.D.b) cVar.f14974c.get(i10)).f3732d == bVar.f3732d) {
                return bVar.a(p(cVar, bVar.f3729a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return AbstractC2290a.w(obj);
    }

    private static Object p(c cVar, Object obj) {
        return AbstractC2290a.y(cVar.f14973b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i10) {
        return i10 + cVar.f14975d;
    }

    private void u(c cVar) {
        if (cVar.f14976e && cVar.f14974c.isEmpty()) {
            b bVar = (b) AbstractC2240a.e((b) this.f14960f.remove(cVar));
            bVar.f14969a.h(bVar.f14970b);
            bVar.f14969a.f(bVar.f14971c);
            bVar.f14969a.g(bVar.f14971c);
            this.f14961g.remove(cVar);
        }
    }

    private void w(c cVar) {
        J0.A a10 = cVar.f14972a;
        J0.D.c cVar2 = new J0.D.c() { // from class: androidx.media3.exoplayer.c0
            @Override // J0.D.c
            public final void a(J0.D d10, p152l0.K k10) {
                this.f14484a.f14959e.d();
            }
        };
        a aVar = new a(cVar);
        this.f14960f.put(cVar, new b(a10, cVar2, aVar));
        a10.b(p191o0.N.C(), aVar);
        a10.c(p191o0.N.C(), aVar);
        a10.k(cVar2, this.f14966l, this.f14955a);
    }

    public p152l0.K B(List list, J0.d0 d0Var) {
        A(0, this.f14956b.size());
        return f(this.f14956b.size(), list, d0Var);
    }

    public p152l0.K C(J0.d0 d0Var) {
        int iR = r();
        if (d0Var.getLength() != iR) {
            d0Var = d0Var.e().g(0, iR);
        }
        this.f14964j = d0Var;
        return i();
    }

    public p152l0.K D(int i10, int i11, List list) {
        AbstractC2240a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        AbstractC2240a.a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((c) this.f14956b.get(i12)).f14972a.p((p152l0.x) list.get(i12 - i10));
        }
        return i();
    }

    public p152l0.K f(int i10, List list, J0.d0 d0Var) {
        if (!list.isEmpty()) {
            this.f14964j = d0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = (c) list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = (c) this.f14956b.get(i11 - 1);
                    cVar.c(cVar2.f14975d + cVar2.f14972a.Y().p());
                } else {
                    cVar.c(0);
                }
                g(i11, cVar.f14972a.Y().p());
                this.f14956b.add(i11, cVar);
                this.f14958d.put(cVar.f14973b, cVar);
                if (this.f14965k) {
                    w(cVar);
                    if (this.f14957c.isEmpty()) {
                        this.f14961g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public J0.C h(J0.D.b bVar, O0.b bVar2, long j10) {
        Object objO = o(bVar.f3729a);
        J0.D.b bVarA = bVar.a(m(bVar.f3729a));
        c cVar = (c) AbstractC2240a.e((c) this.f14958d.get(objO));
        l(cVar);
        cVar.f14974c.add(bVarA);
        C0808z c0808zN = cVar.f14972a.n(bVarA, bVar2, j10);
        this.f14957c.put(c0808zN, cVar);
        k();
        return c0808zN;
    }

    public p152l0.K i() {
        if (this.f14956b.isEmpty()) {
            return p152l0.K.f31072a;
        }
        int iP = 0;
        for (int i10 = 0; i10 < this.f14956b.size(); i10++) {
            c cVar = (c) this.f14956b.get(i10);
            cVar.f14975d = iP;
            iP += cVar.f14972a.Y().p();
        }
        return new s0(this.f14956b, this.f14964j);
    }

    public J0.d0 q() {
        return this.f14964j;
    }

    public int r() {
        return this.f14956b.size();
    }

    public boolean t() {
        return this.f14965k;
    }

    public void v(p230r0.C c10) {
        AbstractC2240a.g(!this.f14965k);
        this.f14966l = c10;
        for (int i10 = 0; i10 < this.f14956b.size(); i10++) {
            c cVar = (c) this.f14956b.get(i10);
            w(cVar);
            this.f14961g.add(cVar);
        }
        this.f14965k = true;
    }

    public void x() {
        for (b bVar : this.f14960f.values()) {
            try {
                bVar.f14969a.h(bVar.f14970b);
            } catch (RuntimeException e10) {
                p191o0.q.d("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f14969a.f(bVar.f14971c);
            bVar.f14969a.g(bVar.f14971c);
        }
        this.f14960f.clear();
        this.f14961g.clear();
        this.f14965k = false;
    }

    public void y(J0.C c10) {
        c cVar = (c) AbstractC2240a.e((c) this.f14957c.remove(c10));
        cVar.f14972a.d(c10);
        cVar.f14974c.remove(((C0808z) c10).f4111a);
        if (!this.f14957c.isEmpty()) {
            k();
        }
        u(cVar);
    }

    public p152l0.K z(int i10, int i11, J0.d0 d0Var) {
        AbstractC2240a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        this.f14964j = d0Var;
        A(i10, i11);
        return i();
    }
}
