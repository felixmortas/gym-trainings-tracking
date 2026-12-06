package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g0 f13300f = new g0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f13302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f13303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13305e;

    private g0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i10) {
        int[] iArr = this.f13302b;
        if (i10 > iArr.length) {
            int i11 = this.f13301a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f13302b = Arrays.copyOf(iArr, i10);
            this.f13303c = Arrays.copyOf(this.f13303c, i10);
        }
    }

    public static g0 c() {
        return f13300f;
    }

    private static int f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    static g0 j(g0 g0Var, g0 g0Var2) {
        int i10 = g0Var.f13301a + g0Var2.f13301a;
        int[] iArrCopyOf = Arrays.copyOf(g0Var.f13302b, i10);
        System.arraycopy(g0Var2.f13302b, 0, iArrCopyOf, g0Var.f13301a, g0Var2.f13301a);
        Object[] objArrCopyOf = Arrays.copyOf(g0Var.f13303c, i10);
        System.arraycopy(g0Var2.f13303c, 0, objArrCopyOf, g0Var.f13301a, g0Var2.f13301a);
        return new g0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static g0 k() {
        return new g0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i10, Object obj, m0 m0Var) {
        int iA = l0.a(i10);
        int iB = l0.b(i10);
        if (iB == 0) {
            m0Var.A(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            m0Var.x(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            m0Var.j(iA, (AbstractC1152f) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(C1167v.e());
            }
            m0Var.c(iA, ((Integer) obj).intValue());
        } else if (m0Var.y() == m0.a.ASCENDING) {
            m0Var.D(iA);
            ((g0) obj).r(m0Var);
            m0Var.I(iA);
        } else {
            m0Var.I(iA);
            ((g0) obj).r(m0Var);
            m0Var.D(iA);
        }
    }

    void a() {
        if (!this.f13305e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iR;
        int i10 = this.f13304d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f13301a; i12++) {
            int i13 = this.f13302b[i12];
            int iA = l0.a(i13);
            int iB = l0.b(i13);
            if (iB == 0) {
                iR = AbstractC1155i.R(iA, ((Long) this.f13303c[i12]).longValue());
            } else if (iB == 1) {
                iR = AbstractC1155i.n(iA, ((Long) this.f13303c[i12]).longValue());
            } else if (iB == 2) {
                iR = AbstractC1155i.f(iA, (AbstractC1152f) this.f13303c[i12]);
            } else if (iB == 3) {
                iR = (AbstractC1155i.O(iA) * 2) + ((g0) this.f13303c[i12]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(C1167v.e());
                }
                iR = AbstractC1155i.l(iA, ((Integer) this.f13303c[i12]).intValue());
            }
            i11 += iR;
        }
        this.f13304d = i11;
        return i11;
    }

    public int e() {
        int i10 = this.f13304d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f13301a; i11++) {
            iD += AbstractC1155i.D(l0.a(this.f13302b[i11]), (AbstractC1152f) this.f13303c[i11]);
        }
        this.f13304d = iD;
        return iD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        int i10 = this.f13301a;
        return i10 == g0Var.f13301a && o(this.f13302b, g0Var.f13302b, i10) && l(this.f13303c, g0Var.f13303c, this.f13301a);
    }

    public void h() {
        this.f13305e = false;
    }

    public int hashCode() {
        int i10 = this.f13301a;
        return ((((527 + i10) * 31) + f(this.f13302b, i10)) * 31) + g(this.f13303c, this.f13301a);
    }

    g0 i(g0 g0Var) {
        if (g0Var.equals(c())) {
            return this;
        }
        a();
        int i10 = this.f13301a + g0Var.f13301a;
        b(i10);
        System.arraycopy(g0Var.f13302b, 0, this.f13302b, this.f13301a, g0Var.f13301a);
        System.arraycopy(g0Var.f13303c, 0, this.f13303c, this.f13301a, g0Var.f13301a);
        this.f13301a = i10;
        return this;
    }

    final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f13301a; i11++) {
            L.d(sb2, i10, String.valueOf(l0.a(this.f13302b[i11])), this.f13303c[i11]);
        }
    }

    void n(int i10, Object obj) {
        a();
        b(this.f13301a + 1);
        int[] iArr = this.f13302b;
        int i11 = this.f13301a;
        iArr[i11] = i10;
        this.f13303c[i11] = obj;
        this.f13301a = i11 + 1;
    }

    void p(m0 m0Var) {
        if (m0Var.y() == m0.a.DESCENDING) {
            for (int i10 = this.f13301a - 1; i10 >= 0; i10--) {
                m0Var.b(l0.a(this.f13302b[i10]), this.f13303c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f13301a; i11++) {
            m0Var.b(l0.a(this.f13302b[i11]), this.f13303c[i11]);
        }
    }

    public void r(m0 m0Var) {
        if (this.f13301a == 0) {
            return;
        }
        if (m0Var.y() == m0.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f13301a; i10++) {
                q(this.f13302b[i10], this.f13303c[i10], m0Var);
            }
            return;
        }
        for (int i11 = this.f13301a - 1; i11 >= 0; i11--) {
            q(this.f13302b[i11], this.f13303c[i11], m0Var);
        }
    }

    private g0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f13304d = -1;
        this.f13301a = i10;
        this.f13302b = iArr;
        this.f13303c = objArr;
        this.f13305e = z10;
    }
}
