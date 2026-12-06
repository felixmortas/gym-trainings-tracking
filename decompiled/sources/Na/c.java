package Na;

import X9.g;
import X9.h;
import com.facebook.react.uimanager.Spacing;
import java.util.function.Supplier;
import p012ab.A;
import p012ab.B;
import p081fa.k;
import p081fa.r;
import p081fa.t;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Na.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final X9.e f5180i = X9.e.b("type");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final X9.e f5181j = X9.e.d(com.amazon.device.simplesignin.a.a.a.f18389s);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Supplier f5182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f5185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f5186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f5187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile k f5188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile k f5189h;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5191b;

        static {
            int[] iArr = new int[A.values().length];
            f5191b = iArr;
            try {
                iArr[A.SPAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5191b[A.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5191b[A.METRIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5191b[A.PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[B.a.values().length];
            f5190a = iArr2;
            try {
                iArr2[B.a.f10334c.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5190a[B.a.f10335d.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5190a[B.a.f10336e.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5190a[B.a.f10343l.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5190a[B.a.f10344m.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5190a[B.a.f10337f.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5190a[B.a.f10338g.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5190a[B.a.f10339h.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5190a[B.a.f10340i.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5190a[B.a.f10341j.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5190a[B.a.f10342k.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f5190a[B.a.f10345n.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    private class b extends Na.b.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5192b;

        /* synthetic */ b(c cVar, int i10, a aVar) {
            this(i10);
        }

        @Override // Na.b.a
        protected void a(String str, g gVar) {
            if (str != null) {
                c.this.e(this.f5192b);
            } else {
                c.this.g(this.f5192b);
            }
        }

        private b(int i10) {
            this.f5192b = i10;
            c.this.f(i10);
        }
    }

    c(Supplier supplier, B.a aVar) {
        this.f5182a = supplier;
        this.f5183b = i(aVar);
        this.f5184c = j(aVar);
        g gVarA = g.a().b(f5180i, k(aVar.b())).a();
        this.f5185d = gVarA;
        h hVarC = gVarA.c();
        X9.e eVar = f5181j;
        this.f5186e = hVarC.b(eVar, Boolean.TRUE).a();
        this.f5187f = gVarA.c().b(eVar, Boolean.FALSE).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(long j10) {
        h().a(j10, this.f5187f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(long j10) {
        n().a(j10, this.f5185d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j10) {
        h().a(j10, this.f5186e);
    }

    private k h() {
        k kVar = this.f5189h;
        if (kVar != null && !e.o(kVar)) {
            return kVar;
        }
        k kVarA = m().b(this.f5183b + ".exporter.exported").a();
        this.f5189h = kVarA;
        return kVarA;
    }

    private static String i(B.a aVar) {
        switch (a.f5190a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
                return "otlp";
            case 4:
            case 5:
                return "zipkin";
            case 12:
                throw new IllegalArgumentException("Profiles are not supported");
            default:
                throw new IllegalArgumentException("Not a supported exporter type: " + aVar);
        }
    }

    private static String j(B.a aVar) {
        switch (a.f5190a[aVar.ordinal()]) {
            case 1:
            case 6:
            case Spacing.BLOCK /* 9 */:
                return "grpc";
            case 2:
            case 4:
            case 7:
            case Spacing.BLOCK_END /* 10 */:
                return "http";
            case 3:
            case 5:
            case 8:
            case Spacing.BLOCK_START /* 11 */:
                return "http-json";
            case 12:
                throw new IllegalArgumentException("Profiles are not supported");
            default:
                throw new IllegalArgumentException("Not a supported exporter type: " + aVar);
        }
    }

    private static String k(A a10) {
        int i10 = a.f5191b[a10.ordinal()];
        if (i10 == 1) {
            return "span";
        }
        if (i10 == 2) {
            return "log";
        }
        if (i10 == 3) {
            return "metric";
        }
        if (i10 == 4) {
            throw new IllegalArgumentException("Profiles are not supported");
        }
        throw new IllegalArgumentException("Unhandled signal type: " + a10);
    }

    public static boolean l(B.a aVar) {
        switch (a.f5190a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
                return true;
            default:
                return false;
        }
    }

    private r m() {
        t tVarA = (t) this.f5182a.get();
        if (tVarA == null) {
            tVarA = t.a();
        }
        return tVarA.b("io.opentelemetry.exporters." + this.f5183b + "-" + this.f5184c);
    }

    private k n() {
        k kVar = this.f5188g;
        if (kVar != null && !e.o(kVar)) {
            return kVar;
        }
        k kVarA = m().b(this.f5183b + ".exporter.seen").a();
        this.f5188g = kVarA;
        return kVarA;
    }

    @Override // Na.b
    public Na.b.a a(int i10) {
        return new b(this, i10, null);
    }
}
