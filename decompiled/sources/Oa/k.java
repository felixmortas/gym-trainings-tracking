package Oa;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Ma.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f5545a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f5546b = new byte[0];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5547a;

        static {
            int[] iArr = new int[X9.f.values().length];
            f5547a = iArr;
            try {
                iArr[X9.f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5547a[X9.f.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5547a[X9.f.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5547a[X9.f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5547a[X9.f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5547a[X9.f.LONG_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5547a[X9.f.BOOLEAN_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5547a[X9.f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static class b implements Ma.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f5548a = new b();

        private b() {
        }

        @Override // Ma.x
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int b(X9.e eVar, Object obj, Ma.k kVar) {
            X9.f type = eVar.getType();
            switch (a.f5547a[type.ordinal()]) {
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
                    return Ma.C.m(Ua.a.f8517e, type, (List) obj, j.f5543a, kVar);
                default:
                    throw new IllegalArgumentException("Unsupported attribute type.");
            }
        }

        @Override // Ma.x
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(Ma.w wVar, X9.e eVar, Object obj, Ma.k kVar) {
            X9.f type = eVar.getType();
            switch (a.f5547a[type.ordinal()]) {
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
                    wVar.M(Ua.a.f8517e, type, (List) obj, j.f5543a, kVar);
                    return;
                default:
                    throw new IllegalArgumentException("Unsupported attribute type.");
            }
        }
    }

    private k() {
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(X9.e eVar, Object obj, Ma.k kVar) {
        int iF;
        if (eVar.getKey().isEmpty()) {
            iF = 0;
        } else {
            if (!(eVar instanceof p053da.l)) {
                return Ma.C.q(Ua.d.f8525a, eVar.getKey(), kVar);
            }
            iF = Ma.n.f(Ua.d.f8525a, ((p053da.l) eVar).k());
        }
        return iF + Ma.C.m(Ua.d.f8526b, eVar, obj, b.f5548a, kVar);
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, X9.e eVar, Object obj, Ma.k kVar) {
        if (eVar.getKey().isEmpty()) {
            wVar.i0(Ua.d.f8525a, f5546b);
        } else if (eVar instanceof p053da.l) {
            wVar.i0(Ua.d.f8525a, ((p053da.l) eVar).k());
        } else {
            wVar.j0(Ua.d.f8525a, eVar.getKey(), kVar);
        }
        wVar.M(Ua.d.f8526b, eVar, obj, b.f5548a, kVar);
    }
}
