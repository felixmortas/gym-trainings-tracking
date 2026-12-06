package J0;

import com.google.common.collect.AbstractC1768x;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f4044d = new l0(new p152l0.L[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f4045e = p191o0.N.I0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1768x f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4048c;

    public l0(p152l0.L... lArr) {
        this.f4047b = AbstractC1768x.s(lArr);
        this.f4046a = lArr.length;
        e();
    }

    private void e() {
        int i10 = 0;
        while (i10 < this.f4047b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f4047b.size(); i12++) {
                if (((p152l0.L) this.f4047b.get(i10)).equals(this.f4047b.get(i12))) {
                    p191o0.q.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public p152l0.L b(int i10) {
        return (p152l0.L) this.f4047b.get(i10);
    }

    public AbstractC1768x c() {
        return AbstractC1768x.r(com.google.common.collect.F.k(this.f4047b, new K6.f() { // from class: J0.k0
            @Override // K6.f
            public final Object apply(Object obj) {
                return Integer.valueOf(((p152l0.L) obj).f31124c);
            }
        }));
    }

    public int d(p152l0.L l10) {
        int iIndexOf = this.f4047b.indexOf(l10);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass()) {
            l0 l0Var = (l0) obj;
            if (this.f4046a == l0Var.f4046a && this.f4047b.equals(l0Var.f4047b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f4048c == 0) {
            this.f4048c = this.f4047b.hashCode();
        }
        return this.f4048c;
    }
}
