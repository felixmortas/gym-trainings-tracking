package Oa;

import com.facebook.react.uimanager.Spacing;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f5566a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f5567b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final A[] f5568c = new A[0];

    class a implements BiConsumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5569a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ A[] f5570b;

        a(A[] aArr) {
            this.f5570b = aArr;
        }

        @Override // java.util.function.BiConsumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Y9.e eVar, Object obj) {
            A[] aArr = this.f5570b;
            int i10 = this.f5569a;
            this.f5569a = i10 + 1;
            aArr[i10] = u.b(eVar, obj);
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5571a;

        static {
            int[] iArr = new int[Y9.f.values().length];
            f5571a = iArr;
            try {
                iArr[Y9.f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5571a[Y9.f.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5571a[Y9.f.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5571a[Y9.f.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5571a[Y9.f.STRING_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5571a[Y9.f.LONG_ARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5571a[Y9.f.BOOLEAN_ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5571a[Y9.f.DOUBLE_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5571a[Y9.f.EXTENDED_ATTRIBUTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static A b(Y9.e eVar, Object obj) {
        byte[] bArrE;
        if (eVar.getKey().isEmpty()) {
            bArrE = f5567b;
        } else {
            bArrE = eVar instanceof Z9.a ? ((Z9.a) eVar).e() : eVar.getKey().getBytes(StandardCharsets.UTF_8);
        }
        switch (b.f5571a[eVar.getType().ordinal()]) {
            case 1:
                return new A(bArrE, D.f((String) obj));
            case 2:
                return new A(bArrE, w.f(((Long) obj).longValue()));
            case 3:
                return new A(bArrE, l.f(((Boolean) obj).booleanValue()));
            case 4:
                return new A(bArrE, p.f(((Double) obj).doubleValue()));
            case 5:
                return new A(bArrE, h.k((List) obj));
            case 6:
                return new A(bArrE, h.i((List) obj));
            case 7:
                return new A(bArrE, h.g((List) obj));
            case 8:
                return new A(bArrE, h.h((List) obj));
            case Spacing.BLOCK /* 9 */:
                return new A(bArrE, new y(new y.a(c((Y9.g) obj))));
            default:
                throw new IllegalArgumentException("Unsupported attribute type.");
        }
    }

    private static A[] c(Y9.g gVar) {
        if (gVar.isEmpty()) {
            return f5568c;
        }
        A[] aArr = new A[gVar.size()];
        gVar.forEach(new a(aArr));
        return aArr;
    }

    public static A[] d(p040cb.a aVar) {
        return c(f(aVar));
    }

    public static int e(p040cb.a aVar) {
        return f(aVar).size();
    }

    private static Y9.g f(p040cb.a aVar) {
        if (aVar instanceof p054db.a) {
            return ((p054db.a) aVar).h();
        }
        throw new IllegalArgumentException("logRecordData must be ExtendedLogRecordData");
    }

    public static boolean g(p040cb.a aVar) {
        return f5566a && (aVar instanceof p054db.a);
    }

    public static void h(Ma.w wVar, p040cb.a aVar, Ma.k kVar) {
        t.f(wVar, Va.a.f8769f, f(aVar), kVar);
    }

    public static int i(p040cb.a aVar, Ma.k kVar) {
        return t.g(Va.a.f8769f, f(aVar), kVar);
    }
}
