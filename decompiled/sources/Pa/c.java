package Pa;

import Ma.n;
import Ma.o;
import Ma.p;
import Ma.w;
import Oa.A;
import Oa.AbstractC0832a;
import Oa.u;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;

/* JADX INFO: loaded from: classes2.dex */
final class c extends o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f5857m = p095ga.m.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f5858n = p095ga.k.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f5861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f5862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f5863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final A[] f5864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p095ga.l f5866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f5867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f5868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f5869l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5870a;

        static {
            int[] iArr = new int[p067ea.h.values().length];
            f5870a = iArr;
            try {
                iArr[p067ea.h.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5870a[p067ea.h.TRACE2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5870a[p067ea.h.TRACE3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5870a[p067ea.h.TRACE4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5870a[p067ea.h.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5870a[p067ea.h.DEBUG2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5870a[p067ea.h.DEBUG3.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5870a[p067ea.h.DEBUG4.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5870a[p067ea.h.INFO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5870a[p067ea.h.INFO2.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5870a[p067ea.h.INFO3.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5870a[p067ea.h.INFO4.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5870a[p067ea.h.WARN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5870a[p067ea.h.WARN2.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5870a[p067ea.h.WARN3.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f5870a[p067ea.h.WARN4.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f5870a[p067ea.h.ERROR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f5870a[p067ea.h.ERROR2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f5870a[p067ea.h.ERROR3.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f5870a[p067ea.h.ERROR4.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f5870a[p067ea.h.FATAL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f5870a[p067ea.h.FATAL2.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f5870a[p067ea.h.FATAL3.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f5870a[p067ea.h.FATAL4.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f5870a[p067ea.h.UNDEFINED_SEVERITY_NUMBER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    private c(long j10, long j11, p pVar, byte[] bArr, o oVar, A[] aArr, int i10, p095ga.l lVar, String str, String str2, byte[] bArr2) {
        super(e(j10, j11, pVar, bArr, oVar, aArr, i10, lVar, str, str2, bArr2));
        this.f5859b = j10;
        this.f5860c = j11;
        this.f5867j = str;
        this.f5868k = str2;
        this.f5866i = lVar;
        this.f5861d = pVar;
        this.f5862e = bArr;
        this.f5863f = oVar;
        this.f5864g = aArr;
        this.f5865h = i10;
        this.f5869l = bArr2;
    }

    private static int e(long j10, long j11, p pVar, byte[] bArr, o oVar, A[] aArr, int i10, p095ga.l lVar, String str, String str2, byte[] bArr2) {
        int i11 = n.i(Va.a.f8764a, j10) + n.i(Va.a.f8765b, j11) + n.g(Va.a.f8766c, pVar) + n.f(Va.a.f8767d, bArr);
        if (oVar != null) {
            i11 += n.k(Va.a.f8768e, oVar);
        }
        return i11 + n.m(Va.a.f8769f, aArr) + n.p(Va.a.f8770g, i10) + n.e(Va.a.f8771h, lVar.b()) + n.o(Va.a.f8772i, str) + n.n(Va.a.f8773j, str2) + n.f(Va.a.f8774k, bArr2);
    }

    static c f(p040cb.a aVar) {
        A[] aArrD = u.g(aVar) ? u.d(aVar) : A.h(aVar.getAttributes());
        int iE = u.g(aVar) ? u.e(aVar) : aVar.getAttributes().size();
        o oVarA = aVar.b() == null ? null : AbstractC0832a.a(aVar.b());
        p095ga.i spanContext = aVar.getSpanContext();
        return new c(aVar.e(), aVar.c(), g(aVar.a()), n.q(aVar.i()), oVarA, aArrD, aVar.d() - iE, spanContext.d(), spanContext.g().equals(f5857m) ? null : spanContext.g(), spanContext.f().equals(f5858n) ? null : spanContext.f(), n.q(aVar.g()));
    }

    static p g(p067ea.h hVar) {
        switch (a.f5870a[hVar.ordinal()]) {
            case 1:
                return Va.d.f8782b;
            case 2:
                return Va.d.f8783c;
            case 3:
                return Va.d.f8784d;
            case 4:
                return Va.d.f8785e;
            case 5:
                return Va.d.f8786f;
            case 6:
                return Va.d.f8787g;
            case 7:
                return Va.d.f8788h;
            case 8:
                return Va.d.f8789i;
            case Spacing.BLOCK /* 9 */:
                return Va.d.f8790j;
            case Spacing.BLOCK_END /* 10 */:
                return Va.d.f8791k;
            case Spacing.BLOCK_START /* 11 */:
                return Va.d.f8792l;
            case 12:
                return Va.d.f8793m;
            case 13:
                return Va.d.f8794n;
            case 14:
                return Va.d.f8795o;
            case SentryLockReason.ANY /* 15 */:
                return Va.d.f8796p;
            case 16:
                return Va.d.f8797q;
            case 17:
                return Va.d.f8798r;
            case 18:
                return Va.d.f8799s;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Va.d.f8800t;
            case 20:
                return Va.d.f8801u;
            case 21:
                return Va.d.f8802v;
            case 22:
                return Va.d.f8803w;
            case 23:
                return Va.d.f8804x;
            case 24:
                return Va.d.f8805y;
            case 25:
                return Va.d.f8781a;
            default:
                return Va.d.f8781a;
        }
    }

    @Override // Ma.AbstractC0818f
    protected void d(w wVar) {
        wVar.k(Va.a.f8764a, this.f5859b);
        wVar.k(Va.a.f8765b, this.f5860c);
        wVar.i(Va.a.f8766c, this.f5861d);
        wVar.i0(Va.a.f8767d, this.f5862e);
        o oVar = this.f5863f;
        if (oVar != null) {
            wVar.o(Va.a.f8768e, oVar);
        }
        wVar.X(Va.a.f8769f, this.f5864g);
        wVar.N0(Va.a.f8770g, this.f5865h);
        wVar.d(Va.a.f8771h, this.f5866i.b());
        wVar.q0(Va.a.f8772i, this.f5867j);
        wVar.d0(Va.a.f8773j, this.f5868k);
        wVar.i0(Va.a.f8774k, this.f5869l);
    }
}
