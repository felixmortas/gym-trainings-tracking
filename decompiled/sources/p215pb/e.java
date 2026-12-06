package p215pb;

import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.C;
import p096gb.InterfaceC2019b;
import p096gb.s;
import p137jb.b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements InterfaceC2019b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2019b f34566a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C f34567b = new C(Logger.getLogger(e.class.getName()));

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34568a;

        static {
            int[] iArr = new int[s.values().length];
            f34568a = iArr;
            try {
                iArr[s.COUNTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34568a[s.UP_DOWN_COUNTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34568a[s.OBSERVABLE_COUNTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34568a[s.OBSERVABLE_UP_DOWN_COUNTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34568a[s.HISTOGRAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34568a[s.OBSERVABLE_GAUGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34568a[s.GAUGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private e() {
    }

    public static InterfaceC2019b h() {
        return f34566a;
    }

    private static InterfaceC2019b i(p163lb.e eVar, boolean z10) {
        switch (a.f34568a[eVar.f().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return k.h();
            case 5:
                return (!z10 || eVar.b().c() == null) ? g.i() : g.h(eVar.b().c());
            case 6:
            case 7:
                return h.h();
            default:
                f34567b.c(Level.WARNING, "Unable to find default aggregation for instrument: " + eVar);
                return f.h();
        }
    }

    @Override // p137jb.b
    public boolean b(p163lb.e eVar) {
        return ((b) i(eVar, false)).b(eVar);
    }

    public String toString() {
        return "DefaultAggregation";
    }
}
