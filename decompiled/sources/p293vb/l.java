package p293vb;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36876a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36876a = iArr;
        }
    }

    public static Lazy a(Function0 initializer) {
        q.g(initializer, "initializer");
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new u(initializer, defaultConstructorMarker, 2, defaultConstructorMarker);
    }

    public static Lazy b(n mode, Function0 initializer) {
        q.g(mode, "mode");
        q.g(initializer, "initializer");
        int i10 = a.f36876a[mode.ordinal()];
        int i11 = 2;
        if (i10 == 1) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new u(initializer, defaultConstructorMarker, i11, defaultConstructorMarker);
        }
        if (i10 == 2) {
            return new t(initializer);
        }
        if (i10 == 3) {
            return new I(initializer);
        }
        throw new o();
    }
}
