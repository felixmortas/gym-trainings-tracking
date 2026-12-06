package W3;

import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f8992A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f8993B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f8994C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f8995D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f8996E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f8997F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Throwable f8998G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private e f8999H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private n f9000I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f9001J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f9002K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b.a f9003L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f9004s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f9005t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object f9006u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f9007v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f9008w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f9009x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f9010y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f9011z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k infra) {
        super(infra);
        q.g(infra, "infra");
        this.f9009x = -1L;
        this.f9010y = -1L;
        this.f9011z = -1L;
        this.f8992A = -1L;
        this.f8993B = -1L;
        this.f8994C = -1L;
        this.f8996E = -1;
        this.f8997F = -1;
        this.f8999H = e.UNKNOWN;
        this.f9000I = n.UNKNOWN;
        this.f9001J = -1L;
        this.f9002K = -1L;
    }

    public final void A(long j10) {
        this.f9011z = j10;
    }

    public final void B(String str) {
        this.f9004s = str;
    }

    public final void C(long j10) {
        this.f9010y = j10;
    }

    public final void D(long j10) {
        this.f9009x = j10;
    }

    public final void E(Throwable th) {
        this.f8998G = th;
    }

    public final void F(b.a aVar) {
        this.f9003L = aVar;
    }

    public final void G(Object obj) {
        this.f9008w = obj;
    }

    public final void H(e eVar) {
        q.g(eVar, "<set-?>");
        this.f8999H = eVar;
    }

    public final void I(Object obj) {
        this.f9006u = obj;
    }

    public final void J(long j10) {
        this.f8994C = j10;
    }

    public final void K(long j10) {
        this.f8993B = j10;
    }

    public final void L(long j10) {
        this.f9002K = j10;
    }

    public final void M(int i10) {
        this.f8997F = i10;
    }

    public final void N(int i10) {
        this.f8996E = i10;
    }

    public final void O(boolean z10) {
        this.f8995D = z10;
    }

    public final void P(String str) {
        this.f9005t = str;
    }

    public final void Q(long j10) {
        this.f9001J = j10;
    }

    public final void R(boolean z10) {
        this.f9000I = z10 ? n.VISIBLE : n.INVISIBLE;
    }

    public final f S() {
        return new f(j(), this.f9004s, this.f9005t, this.f9006u, this.f9007v, this.f9008w, this.f9009x, this.f9010y, this.f9011z, this.f8992A, this.f8993B, this.f8994C, f(), n(), this.f8995D, this.f8996E, this.f8997F, this.f8998G, this.f9000I, this.f9001J, this.f9002K, null, this.f9003L, a(), o(), c(), d(), b(), r(), q(), l(), p(), AbstractC2399p.F0(k()), m(), h(), i(), g(), e());
    }

    public final void w() {
        this.f9005t = null;
        this.f9006u = null;
        this.f9007v = null;
        this.f9008w = null;
        this.f8995D = false;
        this.f8996E = -1;
        this.f8997F = -1;
        this.f8998G = null;
        this.f8999H = e.UNKNOWN;
        this.f9000I = n.UNKNOWN;
        this.f9003L = null;
        x();
        s();
    }

    public final void x() {
        this.f8993B = -1L;
        this.f8994C = -1L;
        this.f9009x = -1L;
        this.f9011z = -1L;
        this.f8992A = -1L;
        this.f9001J = -1L;
        this.f9002K = -1L;
        k().clear();
        u(false);
        t(null);
        v(null);
    }

    public final void y(Object obj) {
        this.f9007v = obj;
    }

    public final void z(long j10) {
        this.f8992A = j10;
    }
}
