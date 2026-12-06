package Ma;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class t extends w implements AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f4932d = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0816d f4933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4934c = G1();

    t(OutputStream outputStream) {
        this.f4933b = AbstractC0816d.o(outputStream);
    }

    private static Map G1() {
        ThreadLocal threadLocal = f4932d;
        Map map = (Map) threadLocal.get();
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        threadLocal.set(map2);
        return map2;
    }

    @Override // Ma.w
    public void A1(q qVar, byte[] bArr) {
        R0(qVar, bArr);
    }

    @Override // Ma.w
    protected void B1(q qVar, String str) {
        R0(qVar, (byte[]) this.f4934c.computeIfAbsent(str, new Function() { // from class: Ma.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return p053da.m.g((String) obj, p095ga.m.b());
            }
        }));
    }

    @Override // Ma.w
    protected void C1(q qVar, String str, k kVar) {
        byte[] bArrK = (byte[]) this.f4934c.get(str);
        if (bArrK == null) {
            bArrK = kVar.k();
            p053da.m.f(str, p095ga.m.b(), bArrK);
            this.f4934c.put(str, bArrK);
        }
        R0(qVar, bArrK);
    }

    @Override // Ma.w
    protected void D1(q qVar, int i10) {
        this.f4933b.B(qVar.d());
        this.f4933b.B(i10);
    }

    @Override // Ma.w
    public void O0(q qVar, boolean z10) {
        this.f4933b.B(qVar.d());
        this.f4933b.r(z10);
    }

    @Override // Ma.w
    public void R0(q qVar, byte[] bArr) {
        this.f4933b.B(qVar.d());
        this.f4933b.s(bArr);
    }

    @Override // Ma.w
    public void V(q qVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o(qVar, (AbstractC0818f) it.next());
        }
    }

    @Override // Ma.w
    public void W0(q qVar, double d10) {
        this.f4933b.B(qVar.d());
        this.f4933b.u(d10);
    }

    @Override // Ma.w
    public void X(q qVar, AbstractC0818f[] abstractC0818fArr) {
        for (AbstractC0818f abstractC0818f : abstractC0818fArr) {
            o(qVar, abstractC0818f);
        }
    }

    @Override // Ma.w
    public void a0(q qVar, List list, y yVar, k kVar) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            w1(qVar, kVar.i());
            yVar.a(this, obj, kVar);
            g1();
        }
    }

    @Override // Ma.w, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f4933b.n();
            this.f4934c.clear();
        } catch (IOException e10) {
            throw new IOException(e10);
        }
    }

    @Override // Ma.w
    public void o1() {
        g1();
    }

    @Override // Ma.w
    protected void p1(q qVar, p pVar) {
        this.f4933b.B(qVar.d());
        this.f4933b.v(pVar.b());
    }

    @Override // Ma.w
    protected void q1(q qVar, int i10) {
        this.f4933b.B(qVar.d());
        this.f4933b.w(i10);
    }

    @Override // Ma.w
    protected void r1(q qVar, long j10) {
        this.f4933b.B(qVar.d());
        this.f4933b.x(j10);
    }

    @Override // Ma.w
    public void s1(q qVar, long j10) {
        this.f4933b.B(qVar.d());
        this.f4933b.z(j10);
    }

    @Override // Ma.w
    public void t1(byte[] bArr, String str) {
        this.f4933b.A(bArr);
    }

    @Override // Ma.w
    protected void u1(q qVar, String str) {
        R0(qVar, (byte[]) this.f4934c.computeIfAbsent(str, new Function() { // from class: Ma.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return p053da.m.g((String) obj, p095ga.k.b());
            }
        }));
    }

    @Override // Ma.w
    protected void v1(q qVar, String str, k kVar) {
        byte[] bArrJ = (byte[]) this.f4934c.get(str);
        if (bArrJ == null) {
            bArrJ = kVar.j();
            p053da.m.f(str, p095ga.k.b(), bArrJ);
            this.f4934c.put(str, bArrJ);
        }
        R0(qVar, bArrJ);
    }

    @Override // Ma.w
    protected void w1(q qVar, int i10) {
        this.f4933b.B(qVar.d());
        this.f4933b.B(i10);
    }

    @Override // Ma.w
    public void y1(q qVar, int i10) {
        w1(qVar, i10);
    }

    @Override // Ma.w
    public void z1(q qVar, String str, int i10, k kVar) {
        this.f4933b.B(qVar.d());
        this.f4933b.B(i10);
        C.r(this.f4933b, str, i10, kVar);
    }

    @Override // Ma.w
    protected void g1() {
    }

    @Override // Ma.w
    public void i1() {
    }

    @Override // Ma.w
    public void x1(q qVar) {
    }
}
