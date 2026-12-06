package p152l0;

import com.google.common.collect.AbstractC1768x;
import java.util.Arrays;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O f31230b = new O(AbstractC1768x.w());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f31231c = N.I0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1768x f31232a;

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f31233f = N.I0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f31234g = N.I0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f31235h = N.I0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f31236i = N.I0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final L f31238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f31239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f31240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f31241e;

        public a(L l10, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = l10.f31122a;
            this.f31237a = i10;
            boolean z11 = false;
            AbstractC2240a.a(i10 == iArr.length && i10 == zArr.length);
            this.f31238b = l10;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f31239c = z11;
            this.f31240d = (int[]) iArr.clone();
            this.f31241e = (boolean[]) zArr.clone();
        }

        public L a() {
            return this.f31238b;
        }

        public C2212t b(int i10) {
            return this.f31238b.a(i10);
        }

        public int c(int i10) {
            return this.f31240d[i10];
        }

        public int d() {
            return this.f31238b.f31124c;
        }

        public boolean e() {
            return this.f31239c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f31239c == aVar.f31239c && this.f31238b.equals(aVar.f31238b) && Arrays.equals(this.f31240d, aVar.f31240d) && Arrays.equals(this.f31241e, aVar.f31241e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return com.google.common.primitives.a.a(this.f31241e, true);
        }

        public boolean g(boolean z10) {
            for (int i10 = 0; i10 < this.f31240d.length; i10++) {
                if (j(i10, z10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean h(int i10) {
            return this.f31241e[i10];
        }

        public int hashCode() {
            return (((((this.f31238b.hashCode() * 31) + (this.f31239c ? 1 : 0)) * 31) + Arrays.hashCode(this.f31240d)) * 31) + Arrays.hashCode(this.f31241e);
        }

        public boolean i(int i10) {
            return j(i10, false);
        }

        public boolean j(int i10, boolean z10) {
            int i11 = this.f31240d[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }
    }

    public O(List list) {
        this.f31232a = AbstractC1768x.r(list);
    }

    public AbstractC1768x a() {
        return this.f31232a;
    }

    public boolean b() {
        return this.f31232a.isEmpty();
    }

    public boolean c(int i10) {
        for (int i11 = 0; i11 < this.f31232a.size(); i11++) {
            a aVar = (a) this.f31232a.get(i11);
            if (aVar.f() && aVar.d() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i10) {
        return e(i10, false);
    }

    public boolean e(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f31232a.size(); i11++) {
            if (((a) this.f31232a.get(i11)).d() == i10 && ((a) this.f31232a.get(i11)).g(z10)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O.class != obj.getClass()) {
            return false;
        }
        return this.f31232a.equals(((O) obj).f31232a);
    }

    public int hashCode() {
        return this.f31232a.hashCode();
    }
}
