package N0;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p152l0.C2212t;
import p152l0.L;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: N0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0821c implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final L f4980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f4982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2212t[] f4984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f4985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4986g;

    public AbstractC0821c(L l10, int... iArr) {
        this(l10, iArr, 0);
    }

    public static /* synthetic */ int u(C2212t c2212t, C2212t c2212t2) {
        return c2212t2.f31415i - c2212t.f31415i;
    }

    @Override // N0.x
    public boolean b(int i10, long j10) {
        return this.f4985f[i10] > j10;
    }

    @Override // N0.A
    public final int c(C2212t c2212t) {
        for (int i10 = 0; i10 < this.f4981b; i10++) {
            if (this.f4984e[i10] == c2212t) {
                return i10;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC0821c abstractC0821c = (AbstractC0821c) obj;
            if (this.f4980a.equals(abstractC0821c.f4980a) && Arrays.equals(this.f4982c, abstractC0821c.f4982c)) {
                return true;
            }
        }
        return false;
    }

    @Override // N0.A
    public final C2212t f(int i10) {
        return this.f4984e[i10];
    }

    @Override // N0.A
    public final int g(int i10) {
        return this.f4982c[i10];
    }

    @Override // N0.x
    public boolean h(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zB = b(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f4981b && !zB) {
            zB = (i11 == i10 || b(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zB) {
            return false;
        }
        long[] jArr = this.f4985f;
        jArr[i10] = Math.max(jArr[i10], N.b(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    public int hashCode() {
        if (this.f4986g == 0) {
            this.f4986g = (System.identityHashCode(this.f4980a) * 31) + Arrays.hashCode(this.f4982c);
        }
        return this.f4986g;
    }

    @Override // N0.A
    public final int l(int i10) {
        for (int i11 = 0; i11 < this.f4981b; i11++) {
            if (this.f4982c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // N0.A
    public final int length() {
        return this.f4982c.length;
    }

    @Override // N0.A
    public final L m() {
        return this.f4980a;
    }

    @Override // N0.x
    public int o(long j10, List list) {
        return list.size();
    }

    @Override // N0.x
    public final int p() {
        return this.f4982c[d()];
    }

    @Override // N0.x
    public final C2212t q() {
        return this.f4984e[d()];
    }

    public AbstractC0821c(L l10, int[] iArr, int i10) {
        int i11 = 0;
        AbstractC2240a.g(iArr.length > 0);
        this.f4983d = i10;
        this.f4980a = (L) AbstractC2240a.e(l10);
        int length = iArr.length;
        this.f4981b = length;
        this.f4984e = new C2212t[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.f4984e[i12] = l10.a(iArr[i12]);
        }
        Arrays.sort(this.f4984e, new Comparator() { // from class: N0.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC0821c.u((C2212t) obj, (C2212t) obj2);
            }
        });
        this.f4982c = new int[this.f4981b];
        while (true) {
            int i13 = this.f4981b;
            if (i11 >= i13) {
                this.f4985f = new long[i13];
                return;
            } else {
                this.f4982c[i11] = l10.b(this.f4984e[i11]);
                i11++;
            }
        }
    }

    @Override // N0.x
    public void disable() {
    }

    @Override // N0.x
    public void enable() {
    }

    @Override // N0.x
    public void i(float f10) {
    }
}
