package tc;

import java.util.List;
import kotlin.jvm.internal.q;
import nc.B;
import nc.D;
import nc.InterfaceC2235e;
import nc.v;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sc.e f36052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f36053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final sc.c f36055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B f36056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f36060i;

    public g(sc.e call, List interceptors, int i10, sc.c cVar, B request, int i11, int i12, int i13) {
        q.g(call, "call");
        q.g(interceptors, "interceptors");
        q.g(request, "request");
        this.f36052a = call;
        this.f36053b = interceptors;
        this.f36054c = i10;
        this.f36055d = cVar;
        this.f36056e = request;
        this.f36057f = i11;
        this.f36058g = i12;
        this.f36059h = i13;
    }

    public static /* synthetic */ g c(g gVar, int i10, sc.c cVar, B b10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f36054c;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f36055d;
        }
        if ((i14 & 4) != 0) {
            b10 = gVar.f36056e;
        }
        if ((i14 & 8) != 0) {
            i11 = gVar.f36057f;
        }
        if ((i14 & 16) != 0) {
            i12 = gVar.f36058g;
        }
        if ((i14 & 32) != 0) {
            i13 = gVar.f36059h;
        }
        int i15 = i12;
        int i16 = i13;
        return gVar.b(i10, cVar, b10, i11, i15, i16);
    }

    @Override // nc.v.a
    public D a(B request) {
        q.g(request, "request");
        if (this.f36054c >= this.f36053b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f36060i++;
        sc.c cVar = this.f36055d;
        if (cVar != null) {
            if (!cVar.j().g(request.l())) {
                throw new IllegalStateException(("network interceptor " + this.f36053b.get(this.f36054c - 1) + " must retain the same host and port").toString());
            }
            if (this.f36060i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f36053b.get(this.f36054c - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarC = c(this, this.f36054c + 1, null, request, 0, 0, 0, 58, null);
        v vVar = (v) this.f36053b.get(this.f36054c);
        D dIntercept = vVar.intercept(gVarC);
        if (dIntercept == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (this.f36055d != null && this.f36054c + 1 < this.f36053b.size() && gVarC.f36060i != 1) {
            throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
        }
        if (dIntercept.a() != null) {
            return dIntercept;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }

    public final g b(int i10, sc.c cVar, B request, int i11, int i12, int i13) {
        q.g(request, "request");
        return new g(this.f36052a, this.f36053b, i10, cVar, request, i11, i12, i13);
    }

    @Override // nc.v.a
    public InterfaceC2235e call() {
        return this.f36052a;
    }

    public final sc.e d() {
        return this.f36052a;
    }

    public final int e() {
        return this.f36057f;
    }

    public final sc.c f() {
        return this.f36055d;
    }

    public final int g() {
        return this.f36058g;
    }

    public final B h() {
        return this.f36056e;
    }

    @Override // nc.v.a
    public B i() {
        return this.f36056e;
    }

    public final int j() {
        return this.f36059h;
    }

    public int k() {
        return this.f36058g;
    }
}
