package Oa;

import Ma.AbstractC0816d;
import com.facebook.react.uimanager.Spacing;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Ma.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f5561a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f5562b = new byte[0];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5563a;

        static {
            int[] iArr = new int[Y9.f.values().length];
            f5563a = iArr;
            try {
                iArr[Y9.f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5563a[Y9.f.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5563a[Y9.f.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5563a[Y9.f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5563a[Y9.f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5563a[Y9.f.LONG_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5563a[Y9.f.BOOLEAN_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5563a[Y9.f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5563a[Y9.f.EXTENDED_ATTRIBUTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private static class b implements Ma.y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f5564a = new b();

        private b() {
        }

        @Override // Ma.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(Y9.g gVar, Ma.k kVar) {
            return t.g(Ua.e.f8527a, gVar, kVar);
        }

        @Override // Ma.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void a(Ma.w wVar, Y9.g gVar, Ma.k kVar) throws IOException {
            t.f(wVar, Ua.e.f8527a, gVar, kVar);
        }
    }

    private static class c implements Ma.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f5565a = new c();

        private c() {
        }

        @Override // Ma.x
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(Y9.e eVar, Object obj, Ma.k kVar) {
            switch (a.f5563a[eVar.getType().ordinal()]) {
                case 1:
                    return E.f5536a.b((String) obj, kVar);
                case 2:
                    return x.f5579a.b((Long) obj, kVar);
                case 3:
                    return m.f5550a.b((Boolean) obj, kVar);
                case 4:
                    return q.f5554a.b((Double) obj, kVar);
                case 5:
                case 6:
                case 7:
                case 8:
                    Ma.q qVar = Ua.a.f8517e;
                    X9.e eVarB = eVar.b();
                    Objects.requireNonNull(eVarB);
                    return Ma.C.m(qVar, eVarB.getType(), (List) obj, j.f5543a, kVar);
                case Spacing.BLOCK /* 9 */:
                    return Ma.C.l(Ua.a.f8518f, (Y9.g) obj, b.f5564a, kVar);
                default:
                    throw new IllegalArgumentException("Unsupported attribute type.");
            }
        }

        @Override // Ma.x
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(Ma.w wVar, Y9.e eVar, Object obj, Ma.k kVar) {
            switch (a.f5563a[eVar.getType().ordinal()]) {
                case 1:
                    E.f5536a.a(wVar, (String) obj, kVar);
                    return;
                case 2:
                    x.f5579a.a(wVar, (Long) obj, kVar);
                    return;
                case 3:
                    m.f5550a.a(wVar, (Boolean) obj, kVar);
                    return;
                case 4:
                    q.f5554a.a(wVar, (Double) obj, kVar);
                    return;
                case 5:
                case 6:
                case 7:
                case 8:
                    Ma.q qVar = Ua.a.f8517e;
                    X9.e eVarB = eVar.b();
                    Objects.requireNonNull(eVarB);
                    wVar.M(qVar, eVarB.getType(), (List) obj, j.f5543a, kVar);
                    return;
                case Spacing.BLOCK /* 9 */:
                    wVar.v(Ua.a.f8518f, (Y9.g) obj, b.f5564a, kVar);
                    return;
                default:
                    throw new IllegalArgumentException("Unsupported attribute type.");
            }
        }
    }

    private t() {
    }

    public static /* synthetic */ void c(Ma.k kVar, int[] iArr, Ma.q qVar, Y9.e eVar, Object obj) {
        int iC = kVar.c();
        int iB = f5561a.b(eVar, obj, kVar);
        kVar.s(iC, iB);
        iArr[0] = iArr[0] + qVar.e() + AbstractC0816d.l(iB) + iB;
    }

    public static /* synthetic */ void d(Ma.w wVar, Ma.q qVar, Ma.k kVar, Y9.e eVar, Object obj) {
        try {
            wVar.y1(qVar, kVar.i());
            f5561a.a(wVar, eVar, obj, kVar);
            wVar.o1();
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    public static void f(final Ma.w wVar, final Ma.q qVar, Y9.g gVar, final Ma.k kVar) throws IOException {
        wVar.x1(qVar);
        if (!gVar.isEmpty()) {
            try {
                gVar.forEach(new BiConsumer() { // from class: Oa.s
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        t.d(wVar, qVar, kVar, (Y9.e) obj, obj2);
                    }
                });
            } catch (UncheckedIOException e10) {
                throw e10.getCause();
            }
        }
        wVar.i1();
    }

    public static int g(final Ma.q qVar, Y9.g gVar, final Ma.k kVar) {
        if (gVar.isEmpty()) {
            return 0;
        }
        final int[] iArr = {0};
        gVar.forEach(new BiConsumer() { // from class: Oa.r
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                t.c(kVar, iArr, qVar, (Y9.e) obj, obj2);
            }
        });
        return iArr[0];
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int b(Y9.e eVar, Object obj, Ma.k kVar) {
        int iF;
        if (eVar.getKey().isEmpty()) {
            iF = 0;
        } else {
            if (!(eVar instanceof Z9.a)) {
                return Ma.C.q(Ua.d.f8525a, eVar.getKey(), kVar);
            }
            iF = Ma.n.f(Ua.d.f8525a, ((Z9.a) eVar).e());
        }
        return iF + Ma.C.m(Ua.d.f8526b, eVar, obj, c.f5565a, kVar);
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, Y9.e eVar, Object obj, Ma.k kVar) {
        if (eVar.getKey().isEmpty()) {
            wVar.i0(Ua.d.f8525a, f5562b);
        } else if (eVar instanceof Z9.a) {
            wVar.i0(Ua.d.f8525a, ((Z9.a) eVar).e());
        } else {
            wVar.j0(Ua.d.f8525a, eVar.getKey(), kVar);
        }
        wVar.M(Ua.d.f8526b, eVar, obj, c.f5565a, kVar);
    }
}
