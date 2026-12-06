package p089g4;

import android.content.Context;
import com.facebook.imagepipeline.producers.B;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.q0;
import java.util.Set;
import p019b4.e;
import p033c4.a;
import p047d4.b;
import p061e4.InterfaceC1982a;
import p061e4.r;
import p061e4.s;
import p061e4.u;
import p061e4.v;
import p130j4.c;
import p234r4.d;
import p234r4.f;
import p234r4.h;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Class f28644o = x.class;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static x f28645p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static C2015t f28646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f28647r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f28648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2017v f28649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1997a f28650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f28651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p061e4.n f28652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u f28653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p061e4.n f28654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u f28655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f28656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f28657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private B f28658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private V f28659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f28660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p195o4.d f28661n;

    public x(InterfaceC2017v interfaceC2017v) {
        if (p221q4.b.d()) {
            p221q4.b.a("ImagePipelineConfig()");
        }
        InterfaceC2017v interfaceC2017v2 = (InterfaceC2017v) k.g(interfaceC2017v);
        this.f28649b = interfaceC2017v2;
        this.f28648a = interfaceC2017v2.G().E() ? new B(interfaceC2017v.H().a()) : new q0(interfaceC2017v.H().a());
        this.f28650c = new C1997a(interfaceC2017v.w());
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
        this.f28651d = interfaceC2017v2.v();
    }

    private C2015t a() {
        V vP = p();
        Set setE = this.f28649b.e();
        Set setA = this.f28649b.a();
        n nVarC = this.f28649b.C();
        u uVarE = e();
        u uVarH = h();
        n nVar = this.f28651d;
        p061e4.k kVarY = this.f28649b.y();
        p0 p0Var = this.f28648a;
        n nVarT = this.f28649b.G().t();
        n nVarG = this.f28649b.G().G();
        this.f28649b.F();
        return new C2015t(vP, setE, setA, nVarC, uVarE, uVarH, nVar, kVarY, p0Var, nVarT, nVarG, null, this.f28649b);
    }

    private a c() {
        b bVarM = m();
        InterfaceC2012p interfaceC2012pH = this.f28649b.H();
        p061e4.n nVarD = d();
        boolean zJ = this.f28649b.G().j();
        boolean zV = this.f28649b.G().v();
        int iC = this.f28649b.G().c();
        int iD = this.f28649b.G().d();
        this.f28649b.l();
        p033c4.b.a(bVarM, interfaceC2012pH, nVarD, zJ, zV, iC, iD, null);
        return null;
    }

    private c i() {
        if (this.f28656i == null) {
            if (this.f28649b.r() != null) {
                this.f28656i = this.f28649b.r();
            } else {
                c();
                if (this.f28649b.o() == null) {
                    this.f28656i = new p130j4.b(null, null, n());
                } else {
                    this.f28656i = new p130j4.b(null, null, n(), this.f28649b.o().a());
                    e.e().g(this.f28649b.o().b());
                }
            }
        }
        return this.f28656i;
    }

    private d k() {
        if (this.f28657j == null) {
            if (this.f28649b.n() == null && this.f28649b.m() == null && this.f28649b.G().H()) {
                this.f28657j = new h(this.f28649b.G().m());
            } else {
                this.f28657j = new f(this.f28649b.G().m(), this.f28649b.G().x(), this.f28649b.n(), this.f28649b.m(), this.f28649b.G().D());
            }
        }
        return this.f28657j;
    }

    public static x l() {
        return (x) k.h(f28645p, "ImagePipelineFactory was not initialized!");
    }

    private B o() {
        if (this.f28658k == null) {
            this.f28658k = this.f28649b.G().p().a(this.f28649b.getContext(), this.f28649b.t().i(), i(), this.f28649b.h(), this.f28649b.E(), this.f28649b.z(), this.f28649b.G().z(), this.f28649b.H(), this.f28649b.t().g(this.f28649b.u()), this.f28649b.t().h(), e(), h(), this.f28651d, this.f28649b.y(), m(), this.f28649b.G().g(), this.f28649b.G().f(), this.f28649b.G().e(), this.f28649b.G().m(), f(), this.f28649b.G().l(), this.f28649b.G().u());
        }
        return this.f28658k;
    }

    private V p() {
        boolean zW = this.f28649b.G().w();
        if (this.f28659l == null) {
            this.f28659l = new V(this.f28649b.getContext().getApplicationContext().getContentResolver(), o(), this.f28649b.b(), this.f28649b.z(), this.f28649b.G().J(), this.f28648a, this.f28649b.E(), zW, this.f28649b.G().I(), this.f28649b.p(), k(), this.f28649b.G().C(), this.f28649b.G().A(), this.f28649b.G().a(), this.f28649b.A());
        }
        return this.f28659l;
    }

    public static synchronized void q(Context context) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("ImagePipelineFactory#initialize");
            }
            r(C2016u.K(context).a());
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void r(InterfaceC2017v interfaceC2017v) {
        if (f28645p != null) {
            p298w3.a.E(f28644o, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (f28647r) {
                return;
            }
        }
        f28645p = new x(interfaceC2017v);
    }

    public p143k4.a b(Context context) {
        c();
        return null;
    }

    public p061e4.n d() {
        if (this.f28652e == null) {
            InterfaceC1982a interfaceC1982aX = this.f28649b.x();
            n nVarQ = this.f28649b.q();
            p324y3.d dVarD = this.f28649b.D();
            e4.x.a aVarG = this.f28649b.g();
            boolean zR = this.f28649b.G().r();
            boolean zQ = this.f28649b.G().q();
            this.f28649b.k();
            this.f28652e = interfaceC1982aX.a(nVarQ, dVarD, aVarG, zR, zQ, null);
        }
        return this.f28652e;
    }

    public u e() {
        if (this.f28653f == null) {
            this.f28653f = v.a(d(), this.f28649b.B());
        }
        return this.f28653f;
    }

    public C1997a f() {
        return this.f28650c;
    }

    public p061e4.n g() {
        if (this.f28654g == null) {
            this.f28654g = r.a(this.f28649b.s(), this.f28649b.D(), this.f28649b.f());
        }
        return this.f28654g;
    }

    public u h() {
        if (this.f28655h == null) {
            this.f28655h = s.a(this.f28649b.c() != null ? this.f28649b.c() : g(), this.f28649b.B());
        }
        return this.f28655h;
    }

    public C2015t j() {
        if (f28646q == null) {
            f28646q = a();
        }
        return f28646q;
    }

    public b m() {
        if (this.f28660m == null) {
            this.f28660m = p047d4.c.a(this.f28649b.t(), n(), f());
        }
        return this.f28660m;
    }

    public p195o4.d n() {
        if (this.f28661n == null) {
            this.f28661n = p195o4.e.a(this.f28649b.t(), this.f28649b.G().F(), this.f28649b.G().s(), this.f28649b.G().o());
        }
        return this.f28661n;
    }
}
