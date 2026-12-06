package N0;

import java.util.List;
import p152l0.C2212t;
import p152l0.K;
import p152l0.L;

/* JADX INFO: loaded from: classes.dex */
public interface x extends A {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final L f5117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5119c;

        public a(L l10, int... iArr) {
            this(l10, iArr, 0);
        }

        public a(L l10, int[] iArr, int i10) {
            if (iArr.length == 0) {
                p191o0.q.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f5117a = l10;
            this.f5118b = iArr;
            this.f5119c = i10;
        }
    }

    public interface b {
        x[] a(a[] aVarArr, O0.d dVar, J0.D.b bVar, K k10);
    }

    default long a() {
        return -2147483647L;
    }

    boolean b(int i10, long j10);

    int d();

    void disable();

    void e(long j10, long j11, long j12, List list, L0.n[] nVarArr);

    void enable();

    boolean h(int i10, long j10);

    void i(float f10);

    Object j();

    int o(long j10, List list);

    int p();

    C2212t q();

    int r();

    default boolean s(long j10, L0.e eVar, List list) {
        return false;
    }

    default void k() {
    }

    default void t() {
    }

    default void n(boolean z10) {
    }
}
