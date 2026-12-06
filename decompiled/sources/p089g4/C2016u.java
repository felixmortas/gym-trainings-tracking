package p089g4;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.facebook.imagepipeline.producers.D;
import com.facebook.imagepipeline.producers.X;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p061e4.A;
import p061e4.B;
import p061e4.C1984c;
import p061e4.InterfaceC1982a;
import p061e4.k;
import p061e4.l;
import p061e4.o;
import p061e4.p;
import p061e4.t;
import p061e4.x;
import p130j4.f;
import p130j4.h;
import p182n4.C;
import p182n4.E;
import p207p3.d;
import p285v3.n;
import p306wb.U;
import p324y3.e;

/* JADX INFO: renamed from: g4.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2016u implements InterfaceC2017v {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final b f28492L = new b(null);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static c f28493M = new c();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Set f28494A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f28495B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final d f28496C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p130j4.d f28497D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final w f28498E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f28499F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final p117i4.a f28500G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final x f28501H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final x f28502I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final InterfaceC1982a f28503J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Map f28504K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.Config f28505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f28506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x.a f28507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x.a f28508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f28509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f28510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final EnumC2010n f28511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n f28512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f28513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC2012p f28514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t f28515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p130j4.c f28516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p234r4.d f28517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final n f28518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Integer f28519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final n f28520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f28521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p324y3.d f28522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f28523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final X f28524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f28525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p047d4.b f28526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final E f28527w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f f28528x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Set f28529y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set f28530z;

    /* JADX INFO: renamed from: g4.u$a */
    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private d f28531A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private InterfaceC2013q f28532B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private n f28533C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private p130j4.d f28534D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private int f28535E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final w.a f28536F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private boolean f28537G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private p117i4.a f28538H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private x f28539I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private x f28540J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private InterfaceC1982a f28541K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private Map f28542L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bitmap.Config f28543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f28544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x.a f28545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private x.a f28546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private k f28547e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Context f28548f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private EnumC2010n f28549g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private n f28550h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private InterfaceC2012p f28551i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private t f28552j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p130j4.c f28553k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private n f28554l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private p234r4.d f28555m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Integer f28556n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private n f28557o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private d f28558p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private p324y3.d f28559q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f28560r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private X f28561s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private p047d4.b f28562t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private E f28563u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private f f28564v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Set f28565w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Set f28566x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Set f28567y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f28568z;

        public a(Context context) {
            q.g(context, "context");
            this.f28549g = EnumC2010n.AUTO;
            this.f28568z = true;
            this.f28535E = -1;
            this.f28536F = new w.a(this);
            this.f28537G = true;
            this.f28538H = new p117i4.b();
            this.f28548f = context;
        }

        public final p130j4.d A() {
            return this.f28534D;
        }

        public final p234r4.d B() {
            return this.f28555m;
        }

        public final Integer C() {
            return this.f28556n;
        }

        public final d D() {
            return this.f28558p;
        }

        public final Integer E() {
            return this.f28560r;
        }

        public final p324y3.d F() {
            return this.f28559q;
        }

        public final X G() {
            return this.f28561s;
        }

        public final p047d4.b H() {
            return this.f28562t;
        }

        public final E I() {
            return this.f28563u;
        }

        public final f J() {
            return this.f28564v;
        }

        public final Set K() {
            return this.f28566x;
        }

        public final Set L() {
            return this.f28565w;
        }

        public final boolean M() {
            return this.f28568z;
        }

        public final p259t3.d N() {
            return null;
        }

        public final d O() {
            return this.f28531A;
        }

        public final n P() {
            return this.f28557o;
        }

        public final a Q(EnumC2010n downsampleMode) {
            q.g(downsampleMode, "downsampleMode");
            this.f28549g = downsampleMode;
            return this;
        }

        public final a R(p130j4.d dVar) {
            this.f28534D = dVar;
            return this;
        }

        public final a S(X x10) {
            this.f28561s = x10;
            return this;
        }

        public final a T(Set set) {
            this.f28565w = set;
            return this;
        }

        public final C2016u a() {
            return new C2016u(this, null);
        }

        public final Bitmap.Config b() {
            return this.f28543a;
        }

        public final x c() {
            return this.f28539I;
        }

        public final e4.n.b d() {
            return null;
        }

        public final InterfaceC1982a e() {
            return this.f28541K;
        }

        public final n f() {
            return this.f28544b;
        }

        public final x.a g() {
            return this.f28545c;
        }

        public final k h() {
            return this.f28547e;
        }

        public final p220q3.a i() {
            return null;
        }

        public final p117i4.a j() {
            return this.f28538H;
        }

        public final Context k() {
            return this.f28548f;
        }

        public final Set l() {
            return this.f28567y;
        }

        public final boolean m() {
            return this.f28537G;
        }

        public final n n() {
            return this.f28533C;
        }

        public final EnumC2010n o() {
            return this.f28549g;
        }

        public final Map p() {
            return this.f28542L;
        }

        public final n q() {
            return this.f28554l;
        }

        public final x r() {
            return this.f28540J;
        }

        public final n s() {
            return this.f28550h;
        }

        public final x.a t() {
            return this.f28546d;
        }

        public final InterfaceC2012p u() {
            return this.f28551i;
        }

        public final w.a v() {
            return this.f28536F;
        }

        public final InterfaceC2013q w() {
            return this.f28532B;
        }

        public final int x() {
            return this.f28535E;
        }

        public final t y() {
            return this.f28552j;
        }

        public final p130j4.c z() {
            return this.f28553k;
        }
    }

    /* JADX INFO: renamed from: g4.u$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final d e(Context context) {
            d dVarN;
            if (p221q4.b.d()) {
                p221q4.b.a("DiskCacheConfig.getDefaultMainDiskCacheConfig");
                try {
                    dVarN = d.m(context).n();
                    p221q4.b.b();
                } catch (Throwable th) {
                    p221q4.b.b();
                    throw th;
                }
            } else {
                dVarN = d.m(context).n();
            }
            q.f(dVarN, "traceSection(...)");
            return dVarN;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p234r4.d f(a aVar) {
            if (aVar.B() == null || aVar.C() == null) {
                return aVar.B();
            }
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int g(a aVar, w wVar) {
            Integer numE = aVar.E();
            if (numE != null) {
                return numE.intValue();
            }
            if (wVar.n() == 2 && Build.VERSION.SDK_INT >= 27) {
                return 2;
            }
            if (wVar.n() == 1) {
                return 1;
            }
            wVar.n();
            return 0;
        }

        public final c d() {
            return C2016u.f28493M;
        }

        public final a h(Context context) {
            q.g(context, "context");
            return new a(context);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: g4.u$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f28569a;

        public final boolean a() {
            return this.f28569a;
        }
    }

    public /* synthetic */ C2016u(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public static final c J() {
        return f28492L.d();
    }

    public static final a K(Context context) {
        return f28492L.h(context);
    }

    @Override // p089g4.InterfaceC2017v
    public Set A() {
        return this.f28494A;
    }

    @Override // p089g4.InterfaceC2017v
    public t B() {
        return this.f28515k;
    }

    @Override // p089g4.InterfaceC2017v
    public n C() {
        return this.f28520p;
    }

    @Override // p089g4.InterfaceC2017v
    public p324y3.d D() {
        return this.f28522r;
    }

    @Override // p089g4.InterfaceC2017v
    public EnumC2010n E() {
        return this.f28511g;
    }

    @Override // p089g4.InterfaceC2017v
    public p220q3.a F() {
        return null;
    }

    @Override // p089g4.InterfaceC2017v
    public w G() {
        return this.f28498E;
    }

    @Override // p089g4.InterfaceC2017v
    public InterfaceC2012p H() {
        return this.f28514j;
    }

    @Override // p089g4.InterfaceC2017v
    public Set a() {
        return this.f28530z;
    }

    @Override // p089g4.InterfaceC2017v
    public X b() {
        return this.f28524t;
    }

    @Override // p089g4.InterfaceC2017v
    public x c() {
        return this.f28502I;
    }

    @Override // p089g4.InterfaceC2017v
    public d d() {
        return this.f28521q;
    }

    @Override // p089g4.InterfaceC2017v
    public Set e() {
        return this.f28529y;
    }

    @Override // p089g4.InterfaceC2017v
    public x.a f() {
        return this.f28508d;
    }

    @Override // p089g4.InterfaceC2017v
    public x.a g() {
        return this.f28507c;
    }

    @Override // p089g4.InterfaceC2017v
    public Context getContext() {
        return this.f28510f;
    }

    @Override // p089g4.InterfaceC2017v
    public f h() {
        return this.f28528x;
    }

    @Override // p089g4.InterfaceC2017v
    public Map i() {
        return this.f28504K;
    }

    @Override // p089g4.InterfaceC2017v
    public d j() {
        return this.f28496C;
    }

    @Override // p089g4.InterfaceC2017v
    public e4.n.b k() {
        return null;
    }

    @Override // p089g4.InterfaceC2017v
    public p259t3.d l() {
        return null;
    }

    @Override // p089g4.InterfaceC2017v
    public Integer m() {
        return this.f28519o;
    }

    @Override // p089g4.InterfaceC2017v
    public p234r4.d n() {
        return this.f28517m;
    }

    @Override // p089g4.InterfaceC2017v
    public p130j4.d o() {
        return this.f28497D;
    }

    @Override // p089g4.InterfaceC2017v
    public boolean p() {
        return this.f28499F;
    }

    @Override // p089g4.InterfaceC2017v
    public n q() {
        return this.f28506b;
    }

    @Override // p089g4.InterfaceC2017v
    public p130j4.c r() {
        return this.f28516l;
    }

    @Override // p089g4.InterfaceC2017v
    public n s() {
        return this.f28513i;
    }

    @Override // p089g4.InterfaceC2017v
    public E t() {
        return this.f28527w;
    }

    @Override // p089g4.InterfaceC2017v
    public int u() {
        return this.f28523s;
    }

    @Override // p089g4.InterfaceC2017v
    public n v() {
        return this.f28512h;
    }

    @Override // p089g4.InterfaceC2017v
    public p117i4.a w() {
        return this.f28500G;
    }

    @Override // p089g4.InterfaceC2017v
    public InterfaceC1982a x() {
        return this.f28503J;
    }

    @Override // p089g4.InterfaceC2017v
    public k y() {
        return this.f28509e;
    }

    @Override // p089g4.InterfaceC2017v
    public boolean z() {
        return this.f28495B;
    }

    private C2016u(a aVar) {
        X xG;
        if (p221q4.b.d()) {
            p221q4.b.a("ImagePipelineConfig()");
        }
        this.f28498E = aVar.v().a();
        n nVarF = aVar.f();
        if (nVarF == null) {
            Object systemService = aVar.k().getSystemService("activity");
            if (systemService == null) {
                throw new IllegalStateException("Required value was null.");
            }
            q.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            nVarF = new o((ActivityManager) systemService);
        }
        this.f28506b = nVarF;
        x.a aVarG = aVar.g();
        this.f28507c = aVarG == null ? new C1984c() : aVarG;
        x.a aVarT = aVar.t();
        this.f28508d = aVarT == null ? new A() : aVarT;
        aVar.d();
        Bitmap.Config configB = aVar.b();
        this.f28505a = configB == null ? Bitmap.Config.ARGB_8888 : configB;
        k kVarH = aVar.h();
        if (kVarH == null) {
            kVarH = p.f();
            q.f(kVarH, "getInstance(...)");
        }
        this.f28509e = kVarH;
        Context contextK = aVar.k();
        if (contextK == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f28510f = contextK;
        this.f28511g = aVar.o();
        n nVarS = aVar.s();
        this.f28513i = nVarS == null ? new p061e4.q() : nVarS;
        t tVarY = aVar.y();
        if (tVarY == null) {
            tVarY = B.o();
            q.f(tVarY, "getInstance(...)");
        }
        this.f28515k = tVarY;
        this.f28516l = aVar.z();
        n BOOLEAN_FALSE = aVar.q();
        if (BOOLEAN_FALSE == null) {
            BOOLEAN_FALSE = p285v3.o.f36429b;
            q.f(BOOLEAN_FALSE, "BOOLEAN_FALSE");
        }
        this.f28518n = BOOLEAN_FALSE;
        b bVar = f28492L;
        this.f28517m = bVar.f(aVar);
        this.f28519o = aVar.C();
        n BOOLEAN_TRUE = aVar.P();
        if (BOOLEAN_TRUE == null) {
            BOOLEAN_TRUE = p285v3.o.f36428a;
            q.f(BOOLEAN_TRUE, "BOOLEAN_TRUE");
        }
        this.f28520p = BOOLEAN_TRUE;
        d dVarD = aVar.D();
        this.f28521q = dVarD == null ? bVar.e(aVar.k()) : dVarD;
        p324y3.d dVarF = aVar.F();
        if (dVarF == null) {
            dVarF = e.b();
            q.f(dVarF, "getInstance(...)");
        }
        this.f28522r = dVarF;
        this.f28523s = bVar.g(aVar, G());
        int iX = aVar.x() < 0 ? 30000 : aVar.x();
        this.f28525u = iX;
        if (p221q4.b.d()) {
            p221q4.b.a("ImagePipelineConfig->mNetworkFetcher");
            try {
                xG = aVar.G();
                xG = xG == null ? new D(iX) : xG;
                p221q4.b.b();
            } catch (Throwable th) {
                p221q4.b.b();
                throw th;
            }
        } else {
            xG = aVar.G();
            if (xG == null) {
                xG = new D(iX);
            }
        }
        this.f28524t = xG;
        this.f28526v = aVar.H();
        E eI = aVar.I();
        this.f28527w = eI == null ? new E(C.n().m()) : eI;
        f fVarJ = aVar.J();
        this.f28528x = fVarJ == null ? new h() : fVarJ;
        Set setL = aVar.L();
        this.f28529y = setL == null ? U.e() : setL;
        Set setK = aVar.K();
        this.f28530z = setK == null ? U.e() : setK;
        Set setL2 = aVar.l();
        this.f28494A = setL2 == null ? U.e() : setL2;
        this.f28495B = aVar.M();
        d dVarO = aVar.O();
        this.f28496C = dVarO == null ? d() : dVarO;
        this.f28497D = aVar.A();
        int iD = t().d();
        InterfaceC2012p interfaceC2012pU = aVar.u();
        this.f28514j = interfaceC2012pU == null ? new C1998b(iD) : interfaceC2012pU;
        this.f28499F = aVar.m();
        aVar.i();
        this.f28500G = aVar.j();
        this.f28501H = aVar.c();
        InterfaceC1982a interfaceC1982aE = aVar.e();
        this.f28503J = interfaceC1982aE == null ? new l() : interfaceC1982aE;
        this.f28502I = aVar.r();
        aVar.N();
        this.f28504K = aVar.p();
        n nVarN = aVar.n();
        if (nVarN == null) {
            InterfaceC2013q interfaceC2013qW = aVar.w();
            nVarN = new C2007k(interfaceC2013qW == null ? new C2008l(new C2011o()) : interfaceC2013qW, this);
        }
        this.f28512h = nVarN;
        G().y();
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }
}
