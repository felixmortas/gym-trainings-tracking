package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public enum L {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7698a;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[L.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7698a = iArr;
        }
    }

    public final void b(Function2 function2, Object obj, Ab.d dVar) throws Throwable {
        int i10 = a.f7698a[ordinal()];
        if (i10 == 1) {
            Zb.a.d(function2, obj, dVar, null, 4, null);
            return;
        }
        if (i10 == 2) {
            Ab.f.a(function2, obj, dVar);
        } else if (i10 == 3) {
            Zb.b.a(function2, obj, dVar);
        } else if (i10 != 4) {
            throw new p293vb.o();
        }
    }

    public final boolean c() {
        return this == LAZY;
    }
}
