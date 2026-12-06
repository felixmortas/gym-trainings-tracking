package p215pb;

import java.util.List;
import p096gb.InterfaceC2019b;
import p096gb.s;
import p137jb.b;
import p137jb.d;
import p163lb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements InterfaceC2019b, b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC2019b f34570c = new g(d.f30557a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double[] f34572b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34573a;

        static {
            int[] iArr = new int[s.values().length];
            f34573a = iArr;
            try {
                iArr[s.COUNTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34573a[s.HISTOGRAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private g(List list) {
        this.f34571a = list;
        this.f34572b = d.b(list);
    }

    public static InterfaceC2019b h(List list) {
        return new g(list);
    }

    public static InterfaceC2019b i() {
        return f34570c;
    }

    @Override // p137jb.b
    public boolean b(e eVar) {
        int i10 = a.f34573a[eVar.f().ordinal()];
        return i10 == 1 || i10 == 2;
    }

    public String toString() {
        return "ExplicitBucketHistogramAggregation(" + this.f34571a.toString() + ")";
    }
}
