package Oa;

import Ma.AbstractC0818f;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends Ma.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f5522d = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final A[] f5523e = new A[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0818f f5525c;

    class a implements BiConsumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5526a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ A[] f5527b;

        a(A[] aArr) {
            this.f5527b = aArr;
        }

        @Override // java.util.function.BiConsumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(X9.e eVar, Object obj) {
            A[] aArr = this.f5527b;
            int i10 = this.f5526a;
            this.f5526a = i10 + 1;
            aArr[i10] = A.g(eVar, obj);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5528a;

        static {
            int[] iArr = new int[X9.f.values().length];
            f5528a = iArr;
            try {
                iArr[X9.f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5528a[X9.f.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5528a[X9.f.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5528a[X9.f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5528a[X9.f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5528a[X9.f.LONG_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5528a[X9.f.BOOLEAN_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5528a[X9.f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    A(byte[] bArr, AbstractC0818f abstractC0818f) {
        super(f(bArr, abstractC0818f));
        this.f5524b = bArr;
        this.f5525c = abstractC0818f;
    }

    private static int f(byte[] bArr, AbstractC0818f abstractC0818f) {
        return Ma.n.f(Ua.d.f8525a, bArr) + Ma.n.k(Ua.d.f8526b, abstractC0818f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A g(X9.e eVar, Object obj) {
        byte[] bArrK;
        if (eVar.getKey().isEmpty()) {
            bArrK = f5522d;
        } else {
            bArrK = eVar instanceof p053da.l ? ((p053da.l) eVar).k() : eVar.getKey().getBytes(StandardCharsets.UTF_8);
        }
        switch (b.f5528a[eVar.getType().ordinal()]) {
            case 1:
                return new A(bArrK, D.f((String) obj));
            case 2:
                return new A(bArrK, w.f(((Long) obj).longValue()));
            case 3:
                return new A(bArrK, l.f(((Boolean) obj).booleanValue()));
            case 4:
                return new A(bArrK, p.f(((Double) obj).doubleValue()));
            case 5:
                return new A(bArrK, h.k((List) obj));
            case 6:
                return new A(bArrK, h.i((List) obj));
            case 7:
                return new A(bArrK, h.g((List) obj));
            case 8:
                return new A(bArrK, h.h((List) obj));
            default:
                throw new IllegalArgumentException("Unsupported attribute type.");
        }
    }

    public static A[] h(X9.g gVar) {
        if (gVar.isEmpty()) {
            return f5523e;
        }
        A[] aArr = new A[gVar.size()];
        gVar.forEach(new a(aArr));
        return aArr;
    }

    public static A i(X9.j jVar) {
        return new A(jVar.getKey().getBytes(StandardCharsets.UTF_8), AbstractC0832a.a(jVar.getValue()));
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.i0(Ua.d.f8525a, this.f5524b);
        wVar.o(Ua.d.f8526b, this.f5525c);
    }
}
