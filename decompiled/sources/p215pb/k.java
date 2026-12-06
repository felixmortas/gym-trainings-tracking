package p215pb;

import p096gb.InterfaceC2019b;
import p096gb.s;
import p096gb.t;
import p137jb.b;
import p163lb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements InterfaceC2019b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f34576a = new k();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f34578b;

        static {
            int[] iArr = new int[s.values().length];
            f34578b = iArr;
            try {
                iArr[s.COUNTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34578b[s.OBSERVABLE_COUNTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34578b[s.UP_DOWN_COUNTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34578b[s.OBSERVABLE_UP_DOWN_COUNTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34578b[s.HISTOGRAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[t.values().length];
            f34577a = iArr2;
            try {
                iArr2[t.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34577a[t.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private k() {
    }

    public static InterfaceC2019b h() {
        return f34576a;
    }

    @Override // p137jb.b
    public boolean b(e eVar) {
        int i10 = a.f34578b[eVar.f().ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5;
    }

    public String toString() {
        return "SumAggregation";
    }
}
