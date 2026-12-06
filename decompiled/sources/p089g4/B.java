package p089g4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.C1393a;
import com.facebook.imagepipeline.producers.C1399g;
import com.facebook.imagepipeline.producers.C1400h;
import com.facebook.imagepipeline.producers.C1401i;
import com.facebook.imagepipeline.producers.C1402j;
import com.facebook.imagepipeline.producers.C1403k;
import com.facebook.imagepipeline.producers.C1404l;
import com.facebook.imagepipeline.producers.C1407o;
import com.facebook.imagepipeline.producers.C1408p;
import com.facebook.imagepipeline.producers.C1410s;
import com.facebook.imagepipeline.producers.C1413v;
import com.facebook.imagepipeline.producers.C1414w;
import com.facebook.imagepipeline.producers.C1416y;
import com.facebook.imagepipeline.producers.C1417z;
import com.facebook.imagepipeline.producers.H;
import com.facebook.imagepipeline.producers.I;
import com.facebook.imagepipeline.producers.J;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.M;
import com.facebook.imagepipeline.producers.N;
import com.facebook.imagepipeline.producers.S;
import com.facebook.imagepipeline.producers.T;
import com.facebook.imagepipeline.producers.W;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.a0;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.r0;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.producers.u0;
import p047d4.b;
import p061e4.C1985d;
import p061e4.k;
import p061e4.x;
import p130j4.c;
import p130j4.f;
import p234r4.d;
import p285v3.n;
import p285v3.o;
import p324y3.a;
import p324y3.i;

/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ContentResolver f28353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Resources f28354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AssetManager f28355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final a f28356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final c f28357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final f f28358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final EnumC2010n f28359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f28360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f28361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final InterfaceC2012p f28362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final i f28363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final n f28364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final x f28365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final x f28366n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final k f28367o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final C1985d f28368p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final C1985d f28369q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final b f28370r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final int f28371s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected final int f28372t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f28373u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final C1997a f28374v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected final int f28375w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final boolean f28376x;

    public B(Context context, a aVar, c cVar, f fVar, EnumC2010n enumC2010n, boolean z10, boolean z11, InterfaceC2012p interfaceC2012p, i iVar, x xVar, x xVar2, n nVar, k kVar, b bVar, int i10, int i11, boolean z12, int i12, C1997a c1997a, boolean z13, int i13) {
        this.f28353a = context.getApplicationContext().getContentResolver();
        this.f28354b = context.getApplicationContext().getResources();
        this.f28355c = context.getApplicationContext().getAssets();
        this.f28356d = aVar;
        this.f28357e = cVar;
        this.f28358f = fVar;
        this.f28359g = enumC2010n;
        this.f28360h = z10;
        this.f28361i = z11;
        this.f28362j = interfaceC2012p;
        this.f28363k = iVar;
        this.f28366n = xVar;
        this.f28365m = xVar2;
        this.f28364l = nVar;
        this.f28367o = kVar;
        this.f28370r = bVar;
        this.f28368p = new C1985d(i13);
        this.f28369q = new C1985d(i13);
        this.f28371s = i10;
        this.f28372t = i11;
        this.f28373u = z12;
        this.f28375w = i12;
        this.f28374v = c1997a;
        this.f28376x = z13;
    }

    public static C1393a a(d0 d0Var) {
        return new C1393a(d0Var);
    }

    public static C1404l h(d0 d0Var, d0 d0Var2) {
        return new C1404l(d0Var, d0Var2);
    }

    public a0 A(d0 d0Var) {
        return new a0(this.f28366n, this.f28367o, d0Var);
    }

    public b0 B(d0 d0Var) {
        return new b0(d0Var, this.f28370r, this.f28362j.e());
    }

    public i0 C() {
        return new i0(this.f28362j.f(), this.f28363k, this.f28353a);
    }

    public k0 D(d0 d0Var, boolean z10, d dVar) {
        return new k0(this.f28362j.e(), this.f28363k, d0Var, z10, dVar);
    }

    public n0 E(d0 d0Var) {
        return new n0(d0Var);
    }

    public r0 F(d0 d0Var) {
        return new r0(5, this.f28362j.a(), d0Var);
    }

    public t0 G(u0[] u0VarArr) {
        return new t0(u0VarArr);
    }

    public d0 b(d0 d0Var, p0 p0Var) {
        return new o0(d0Var, p0Var);
    }

    public C1399g c(d0 d0Var) {
        return new C1399g(this.f28366n, this.f28367o, d0Var);
    }

    public C1400h d(d0 d0Var) {
        return new C1400h(this.f28367o, d0Var);
    }

    public C1401i e(d0 d0Var) {
        return new C1401i(this.f28366n, this.f28367o, d0Var);
    }

    public C1402j f(d0 d0Var) {
        return new C1402j(d0Var, this.f28371s, this.f28372t, this.f28373u);
    }

    public C1403k g(d0 d0Var) {
        return new C1403k(this.f28365m, this.f28364l, this.f28367o, this.f28368p, this.f28369q, d0Var);
    }

    public C1407o i() {
        return new C1407o(this.f28363k);
    }

    public C1408p j(d0 d0Var) {
        return new C1408p(this.f28356d, this.f28362j.d(), this.f28357e, this.f28358f, this.f28359g, this.f28360h, this.f28361i, d0Var, this.f28375w, this.f28374v, null, o.f36429b);
    }

    public C1410s k(d0 d0Var) {
        return new C1410s(d0Var, this.f28362j.c());
    }

    public C1413v l(d0 d0Var) {
        return new C1413v(this.f28364l, this.f28367o, d0Var);
    }

    public C1414w m(d0 d0Var) {
        return new C1414w(this.f28364l, this.f28367o, d0Var);
    }

    public C1416y n(d0 d0Var) {
        return new C1416y(this.f28367o, this.f28376x, d0Var);
    }

    public d0 o(d0 d0Var) {
        return new C1417z(this.f28365m, this.f28367o, d0Var);
    }

    public A p(d0 d0Var) {
        return new A(this.f28364l, this.f28367o, this.f28368p, this.f28369q, d0Var);
    }

    public H q() {
        return new H(this.f28362j.f(), this.f28363k, this.f28355c);
    }

    public I r() {
        return new I(this.f28362j.f(), this.f28363k, this.f28353a);
    }

    public J s() {
        return new J(this.f28362j.f(), this.f28363k, this.f28353a);
    }

    public LocalExifThumbnailProducer t() {
        return new LocalExifThumbnailProducer(this.f28362j.g(), this.f28363k, this.f28353a);
    }

    public M u() {
        return new M(this.f28362j.f(), this.f28363k);
    }

    public N v() {
        return new N(this.f28362j.f(), this.f28363k, this.f28354b);
    }

    public S w() {
        return new S(this.f28362j.e(), this.f28353a);
    }

    public T x() {
        return new T(this.f28362j.f(), this.f28353a);
    }

    public d0 y(X x10) {
        return new W(this.f28363k, this.f28356d, x10);
    }

    public Y z(d0 d0Var) {
        return new Y(this.f28364l, this.f28367o, this.f28363k, this.f28356d, d0Var);
    }
}
