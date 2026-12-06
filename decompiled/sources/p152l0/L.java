package p152l0;

import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f31120f = N.I0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f31121g = N.I0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2212t[] f31125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31126e;

    public L(C2212t... c2212tArr) {
        this("", c2212tArr);
    }

    private static void c(String str, String str2, String str3, int i10) {
        q.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int e(int i10) {
        return i10 | 16384;
    }

    private void f() {
        String strD = d(this.f31125d[0].f31410d);
        int iE = e(this.f31125d[0].f31412f);
        int i10 = 1;
        while (true) {
            C2212t[] c2212tArr = this.f31125d;
            if (i10 >= c2212tArr.length) {
                return;
            }
            if (!strD.equals(d(c2212tArr[i10].f31410d))) {
                C2212t[] c2212tArr2 = this.f31125d;
                c("languages", c2212tArr2[0].f31410d, c2212tArr2[i10].f31410d, i10);
                return;
            } else {
                if (iE != e(this.f31125d[i10].f31412f)) {
                    c("role flags", Integer.toBinaryString(this.f31125d[0].f31412f), Integer.toBinaryString(this.f31125d[i10].f31412f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public C2212t a(int i10) {
        return this.f31125d[i10];
    }

    public int b(C2212t c2212t) {
        int i10 = 0;
        while (true) {
            C2212t[] c2212tArr = this.f31125d;
            if (i10 >= c2212tArr.length) {
                return -1;
            }
            if (c2212t == c2212tArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l10 = (L) obj;
            if (this.f31123b.equals(l10.f31123b) && Arrays.equals(this.f31125d, l10.f31125d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f31126e == 0) {
            this.f31126e = ((527 + this.f31123b.hashCode()) * 31) + Arrays.hashCode(this.f31125d);
        }
        return this.f31126e;
    }

    public L(String str, C2212t... c2212tArr) {
        AbstractC2240a.a(c2212tArr.length > 0);
        this.f31123b = str;
        this.f31125d = c2212tArr;
        this.f31122a = c2212tArr.length;
        int iK = B.k(c2212tArr[0].f31420n);
        this.f31124c = iK == -1 ? B.k(c2212tArr[0].f31419m) : iK;
        f();
    }
}
