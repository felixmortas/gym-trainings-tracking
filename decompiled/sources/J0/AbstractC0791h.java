package J0;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0791h extends AbstractC0784a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f4019h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f4020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p230r0.C f4021j;

    /* JADX INFO: renamed from: J0.h$a */
    private final class a implements K, A0.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f4022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private K.a f4023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A0.t.a f4024c;

        public a(Object obj) {
            this.f4023b = AbstractC0791h.this.x(null);
            this.f4024c = AbstractC0791h.this.v(null);
            this.f4022a = obj;
        }

        private boolean a(int i10, D.b bVar) {
            D.b bVarG;
            if (bVar != null) {
                bVarG = AbstractC0791h.this.G(this.f4022a, bVar);
                if (bVarG == null) {
                    return false;
                }
            } else {
                bVarG = null;
            }
            int I10 = AbstractC0791h.this.I(this.f4022a, i10);
            K.a aVar = this.f4023b;
            if (aVar.f3759a != I10 || !p191o0.N.c(aVar.f3760b, bVarG)) {
                this.f4023b = AbstractC0791h.this.w(I10, bVarG);
            }
            A0.t.a aVar2 = this.f4024c;
            if (aVar2.f224a == I10 && p191o0.N.c(aVar2.f225b, bVarG)) {
                return true;
            }
            this.f4024c = AbstractC0791h.this.u(I10, bVarG);
            return true;
        }

        private B b(B b10, D.b bVar) {
            long jH = AbstractC0791h.this.H(this.f4022a, b10.f3726f, bVar);
            long jH2 = AbstractC0791h.this.H(this.f4022a, b10.f3727g, bVar);
            return (jH == b10.f3726f && jH2 == b10.f3727g) ? b10 : new B(b10.f3721a, b10.f3722b, b10.f3723c, b10.f3724d, b10.f3725e, jH, jH2);
        }

        @Override // A0.t
        public void D(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f4024c.h();
            }
        }

        @Override // A0.t
        public void I(int i10, D.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f4024c.k(i11);
            }
        }

        @Override // A0.t
        public void K(int i10, D.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f4024c.l(exc);
            }
        }

        @Override // J0.K
        public void S(int i10, D.b bVar, C0807y c0807y, B b10) {
            if (a(i10, bVar)) {
                this.f4023b.l(c0807y, b(b10, bVar));
            }
        }

        @Override // A0.t
        public void V(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f4024c.j();
            }
        }

        @Override // A0.t
        public void X(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f4024c.m();
            }
        }

        @Override // J0.K
        public void Z(int i10, D.b bVar, C0807y c0807y, B b10) {
            if (a(i10, bVar)) {
                this.f4023b.u(c0807y, b(b10, bVar));
            }
        }

        @Override // J0.K
        public void a0(int i10, D.b bVar, B b10) {
            if (a(i10, bVar)) {
                this.f4023b.x(b(b10, bVar));
            }
        }

        @Override // J0.K
        public void e0(int i10, D.b bVar, C0807y c0807y, B b10, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f4023b.r(c0807y, b(b10, bVar), iOException, z10);
            }
        }

        @Override // A0.t
        public void h0(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f4024c.i();
            }
        }

        @Override // J0.K
        public void j0(int i10, D.b bVar, C0807y c0807y, B b10) {
            if (a(i10, bVar)) {
                this.f4023b.o(c0807y, b(b10, bVar));
            }
        }

        @Override // J0.K
        public void k(int i10, D.b bVar, B b10) {
            if (a(i10, bVar)) {
                this.f4023b.i(b(b10, bVar));
            }
        }
    }

    /* JADX INFO: renamed from: J0.h$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f4026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.c f4027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f4028c;

        public b(D d10, D.c cVar, a aVar) {
            this.f4026a = d10;
            this.f4027b = cVar;
            this.f4028c = aVar;
        }
    }

    protected AbstractC0791h() {
    }

    @Override // J0.AbstractC0784a
    protected void C(p230r0.C c10) {
        this.f4021j = c10;
        this.f4020i = p191o0.N.A();
    }

    @Override // J0.AbstractC0784a
    protected void E() {
        for (b bVar : this.f4019h.values()) {
            bVar.f4026a.h(bVar.f4027b);
            bVar.f4026a.f(bVar.f4028c);
            bVar.f4026a.g(bVar.f4028c);
        }
        this.f4019h.clear();
    }

    protected abstract D.b G(Object obj, D.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void J(Object obj, D d10, p152l0.K k10);

    protected final void K(final Object obj, D d10) {
        AbstractC2240a.a(!this.f4019h.containsKey(obj));
        D.c cVar = new D.c() { // from class: J0.g
            @Override // J0.D.c
            public final void a(D d11, p152l0.K k10) {
                this.f4003a.J(obj, d11, k10);
            }
        };
        a aVar = new a(obj);
        this.f4019h.put(obj, new b(d10, cVar, aVar));
        d10.b((Handler) AbstractC2240a.e(this.f4020i), aVar);
        d10.c((Handler) AbstractC2240a.e(this.f4020i), aVar);
        d10.k(cVar, this.f4021j, A());
        if (B()) {
            return;
        }
        d10.j(cVar);
    }

    @Override // J0.D
    public void r() {
        Iterator it = this.f4019h.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f4026a.r();
        }
    }

    @Override // J0.AbstractC0784a
    protected void y() {
        for (b bVar : this.f4019h.values()) {
            bVar.f4026a.j(bVar.f4027b);
        }
    }

    @Override // J0.AbstractC0784a
    protected void z() {
        for (b bVar : this.f4019h.values()) {
            bVar.f4026a.l(bVar.f4027b);
        }
    }

    protected int I(Object obj, int i10) {
        return i10;
    }

    protected long H(Object obj, long j10, D.b bVar) {
        return j10;
    }
}
