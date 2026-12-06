package p215pb;

import p096gb.InterfaceC2019b;
import p096gb.s;
import p137jb.b;
import p163lb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements InterfaceC2019b, b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC2019b f34562c = new d(160, 20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34564b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34565a;

        static {
            int[] iArr = new int[s.values().length];
            f34565a = iArr;
            try {
                iArr[s.COUNTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34565a[s.HISTOGRAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private d(int i10, int i11) {
        this.f34563a = i10;
        this.f34564b = i11;
    }

    public static InterfaceC2019b h() {
        return f34562c;
    }

    @Override // p137jb.b
    public boolean b(e eVar) {
        int i10 = a.f34565a[eVar.f().ordinal()];
        return i10 == 1 || i10 == 2;
    }

    public String toString() {
        return "Base2ExponentialHistogramAggregation{maxBuckets=" + this.f34563a + ",maxScale=" + this.f34564b + "}";
    }
}
