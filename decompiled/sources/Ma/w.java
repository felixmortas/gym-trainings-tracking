package Ma;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k.b f4935a = k.n();

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements BiConsumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f4936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w f4937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x f4938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private k f4939d;

        private b() {
        }

        void a(q qVar, w wVar, x xVar, k kVar) {
            this.f4936a = qVar;
            this.f4937b = wVar;
            this.f4938c = xVar;
            this.f4939d = kVar;
        }

        @Override // java.util.function.BiConsumer
        public void accept(Object obj, Object obj2) {
            try {
                this.f4937b.y1(this.f4936a, this.f4939d.i());
                this.f4938c.a(this.f4937b, obj, obj2, this.f4939d);
                this.f4937b.o1();
            } catch (IOException e10) {
                throw new UncheckedIOException(e10);
            }
        }
    }

    w() {
    }

    public static /* synthetic */ b a() {
        return new b();
    }

    public static /* synthetic */ b b() {
        return new b();
    }

    public abstract void A1(q qVar, byte[] bArr);

    public void B0(q qVar, String str, k kVar) {
        if (str == null) {
            return;
        }
        C1(qVar, str, kVar);
    }

    protected abstract void B1(q qVar, String str);

    protected void C1(q qVar, String str, k kVar) {
        B1(qVar, str);
    }

    protected abstract void D1(q qVar, int i10);

    public void M(q qVar, Object obj, Object obj2, x xVar, k kVar) {
        w1(qVar, kVar.i());
        xVar.a(this, obj, obj2, kVar);
        g1();
    }

    public void N0(q qVar, int i10) {
        if (i10 == 0) {
            return;
        }
        D1(qVar, i10);
    }

    public abstract void O0(q qVar, boolean z10);

    public abstract void R0(q qVar, byte[] bArr);

    public abstract void V(q qVar, List list);

    public abstract void W0(q qVar, double d10);

    public abstract void X(q qVar, AbstractC0818f[] abstractC0818fArr);

    public void Y(q qVar, X9.g gVar, x xVar, k kVar) throws IOException {
        x1(qVar);
        if (!gVar.isEmpty()) {
            b bVar = (b) kVar.g(f4935a, new Supplier() { // from class: Ma.v
                @Override // java.util.function.Supplier
                public final Object get() {
                    return w.a();
                }
            });
            bVar.a(qVar, this, xVar, kVar);
            try {
                gVar.forEach(bVar);
            } catch (UncheckedIOException e10) {
                throw e10.getCause();
            }
        }
        i1();
    }

    public abstract void a0(q qVar, List list, y yVar, k kVar);

    public void b0(q qVar, Map map, x xVar, k kVar, k.b bVar) throws IOException {
        x1(qVar);
        if (!map.isEmpty()) {
            b bVar2 = (b) kVar.g(bVar, new Supplier() { // from class: Ma.u
                @Override // java.util.function.Supplier
                public final Object get() {
                    return w.b();
                }
            });
            bVar2.a(qVar, this, xVar, kVar);
            try {
                map.forEach(bVar2);
            } catch (UncheckedIOException e10) {
                throw e10.getCause();
            }
        }
        i1();
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();

    public void d(q qVar, byte b10) {
        j(qVar, b10 & 255);
    }

    public void d0(q qVar, String str) {
        if (str == null) {
            return;
        }
        u1(qVar, str);
    }

    public void f0(q qVar, String str, k kVar) {
        if (str == null) {
            return;
        }
        v1(qVar, str, kVar);
    }

    protected abstract void g1();

    public void i(q qVar, p pVar) {
        if (pVar.b() == 0) {
            return;
        }
        p1(qVar, pVar);
    }

    public void i0(q qVar, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        A1(qVar, bArr);
    }

    public abstract void i1();

    public void j(q qVar, int i10) {
        if (i10 == 0) {
            return;
        }
        q1(qVar, i10);
    }

    public void j0(q qVar, String str, k kVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (kVar.o()) {
            z1(qVar, str, kVar.i(), kVar);
        } else {
            A1(qVar, (byte[]) kVar.e(byte[].class));
        }
    }

    public void k(q qVar, long j10) {
        if (j10 == 0) {
            return;
        }
        r1(qVar, j10);
    }

    public void o(q qVar, AbstractC0818f abstractC0818f) {
        w1(qVar, abstractC0818f.a());
        abstractC0818f.d(this);
        g1();
    }

    public abstract void o1();

    protected abstract void p1(q qVar, p pVar);

    public void q0(q qVar, String str) {
        if (str == null) {
            return;
        }
        B1(qVar, str);
    }

    protected abstract void q1(q qVar, int i10);

    protected abstract void r1(q qVar, long j10);

    public abstract void s1(q qVar, long j10);

    public abstract void t1(byte[] bArr, String str);

    protected abstract void u1(q qVar, String str);

    public void v(q qVar, Object obj, y yVar, k kVar) {
        w1(qVar, kVar.i());
        yVar.a(this, obj, kVar);
        g1();
    }

    protected void v1(q qVar, String str, k kVar) {
        u1(qVar, str);
    }

    protected abstract void w1(q qVar, int i10);

    public abstract void x1(q qVar);

    public abstract void y1(q qVar, int i10);

    public abstract void z1(q qVar, String str, int i10, k kVar);
}
