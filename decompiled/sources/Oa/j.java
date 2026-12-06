package Oa;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class j implements Ma.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f5543a = new j();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5544a;

        static {
            int[] iArr = new int[X9.f.values().length];
            f5544a = iArr;
            try {
                iArr[X9.f.STRING_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5544a[X9.f.LONG_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5544a[X9.f.BOOLEAN_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5544a[X9.f.DOUBLE_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private j() {
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(X9.f fVar, List list, Ma.k kVar) {
        int i10 = a.f5544a[fVar.ordinal()];
        if (i10 == 1) {
            return Ma.C.o(Ua.b.f8520a, list, E.f5536a, kVar);
        }
        if (i10 == 2) {
            return Ma.C.o(Ua.b.f8520a, list, x.f5579a, kVar);
        }
        if (i10 == 3) {
            return Ma.C.o(Ua.b.f8520a, list, m.f5550a, kVar);
        }
        if (i10 == 4) {
            return Ma.C.o(Ua.b.f8520a, list, q.f5554a, kVar);
        }
        throw new IllegalArgumentException("Unsupported attribute type.");
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Ma.w wVar, X9.f fVar, List list, Ma.k kVar) {
        int i10 = a.f5544a[fVar.ordinal()];
        if (i10 == 1) {
            wVar.a0(Ua.b.f8520a, list, E.f5536a, kVar);
            return;
        }
        if (i10 == 2) {
            wVar.a0(Ua.b.f8520a, list, x.f5579a, kVar);
        } else if (i10 == 3) {
            wVar.a0(Ua.b.f8520a, list, m.f5550a, kVar);
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException("Unsupported attribute type.");
            }
            wVar.a0(Ua.b.f8520a, list, q.f5554a, kVar);
        }
    }
}
