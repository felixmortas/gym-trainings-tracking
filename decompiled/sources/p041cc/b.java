package p041cc;

import Ab.d;
import Ab.g;
import Jb.n;
import Tb.AbstractC0946p;
import Tb.C0942n;
import Tb.G;
import Tb.InterfaceC0940m;
import Tb.N;
import Tb.e1;
import Yb.C;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public class b extends d implements p041cc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f17191i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n f17192h;
    private volatile Object owner;

    private final class a implements InterfaceC0940m, e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0942n f17193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f17194b;

        /* JADX INFO: renamed from: cc.b$a$a, reason: collision with other inner class name */
        static final class C0315a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f17196a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f17197b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0315a(b bVar, a aVar) {
                super(1);
                this.f17196a = bVar;
                this.f17197b = aVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return H.f36859a;
            }

            public final void invoke(Throwable th) {
                this.f17196a.c(this.f17197b.f17194b);
            }
        }

        /* JADX INFO: renamed from: cc.b$a$b, reason: collision with other inner class name */
        static final class C0316b extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f17198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f17199b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0316b(b bVar, a aVar) {
                super(1);
                this.f17198a = bVar;
                this.f17199b = aVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return H.f36859a;
            }

            public final void invoke(Throwable th) {
                b.f17191i.set(this.f17198a, this.f17199b.f17194b);
                this.f17198a.c(this.f17199b.f17194b);
            }
        }

        public a(C0942n c0942n, Object obj) {
            this.f17193a = c0942n;
            this.f17194b = obj;
        }

        @Override // Tb.InterfaceC0940m
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(H h10, Function1 function1) {
            b.f17191i.set(b.this, this.f17194b);
            this.f17193a.i(h10, new C0315a(b.this, this));
        }

        @Override // Tb.InterfaceC0940m
        public boolean b() {
            return this.f17193a.b();
        }

        @Override // Tb.e1
        public void c(C c10, int i10) {
            this.f17193a.c(c10, i10);
        }

        @Override // Tb.InterfaceC0940m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void h(G g10, H h10) {
            this.f17193a.h(g10, h10);
        }

        @Override // Tb.InterfaceC0940m
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Object l(H h10, Object obj, Function1 function1) {
            Object objL = this.f17193a.l(h10, obj, new C0316b(b.this, this));
            if (objL != null) {
                b.f17191i.set(b.this, this.f17194b);
            }
            return objL;
        }

        @Override // Tb.InterfaceC0940m
        public void f(Function1 function1) {
            this.f17193a.f(function1);
        }

        @Override // Ab.d
        public g getContext() {
            return this.f17193a.getContext();
        }

        @Override // Tb.InterfaceC0940m
        public void p(Object obj) {
            this.f17193a.p(obj);
        }

        @Override // Ab.d
        public void resumeWith(Object obj) {
            this.f17193a.resumeWith(obj);
        }
    }

    /* JADX INFO: renamed from: cc.b$b, reason: collision with other inner class name */
    static final class C0317b extends r implements n {

        /* JADX INFO: renamed from: cc.b$b$a */
        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f17201a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f17202b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, Object obj) {
                super(1);
                this.f17201a = bVar;
                this.f17202b = obj;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return H.f36859a;
            }

            public final void invoke(Throwable th) {
                this.f17201a.c(this.f17202b);
            }
        }

        C0317b() {
            super(3);
        }

        public final Function1 a(p027bc.a aVar, Object obj, Object obj2) {
            return new a(b.this, obj);
        }

        @Override // Jb.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            android.support.v4.media.session.b.a(obj);
            return a(null, obj2, obj3);
        }
    }

    public b(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner = z10 ? null : c.f17203a;
        this.f17192h = new C0317b();
    }

    private final int n(Object obj) {
        while (o()) {
            Object obj2 = f17191i.get(this);
            if (obj2 != c.f17203a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object p(b bVar, Object obj, d dVar) {
        if (bVar.b(obj)) {
            return H.f36859a;
        }
        Object objQ = bVar.q(obj, dVar);
        return objQ == Bb.b.e() ? objQ : H.f36859a;
    }

    private final Object q(Object obj, d dVar) {
        C0942n c0942nB = AbstractC0946p.b(Bb.b.c(dVar));
        try {
            d(new a(c0942nB, obj));
            Object objY = c0942nB.y();
            if (objY == Bb.b.e()) {
                h.c(dVar);
            }
            return objY == Bb.b.e() ? objY : H.f36859a;
        } catch (Throwable th) {
            c0942nB.K();
            throw th;
        }
    }

    private final int r(Object obj) {
        while (!j()) {
            if (obj == null) {
                return 1;
            }
            int iN = n(obj);
            if (iN == 1) {
                return 2;
            }
            if (iN == 2) {
                return 1;
            }
        }
        f17191i.set(this, obj);
        return 0;
    }

    @Override // p041cc.a
    public Object a(Object obj, d dVar) {
        return p(this, obj, dVar);
    }

    @Override // p041cc.a
    public boolean b(Object obj) {
        int iR = r(obj);
        if (iR == 0) {
            return true;
        }
        if (iR == 1) {
            return false;
        }
        if (iR != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // p041cc.a
    public void c(Object obj) {
        while (o()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17191i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != c.f17203a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj2, c.f17203a)) {
                    i();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public boolean o() {
        return h() == 0;
    }

    public String toString() {
        return "Mutex@" + N.b(this) + "[isLocked=" + o() + ",owner=" + f17191i.get(this) + ']';
    }
}
