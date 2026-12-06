package p152l0;

import android.util.SparseBooleanArray;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: l0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2211s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f31358a;

    /* JADX INFO: renamed from: l0.s$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f31359a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f31360b;

        public b a(int i10) {
            AbstractC2240a.g(!this.f31360b);
            this.f31359a.append(i10, true);
            return this;
        }

        public b b(C2211s c2211s) {
            for (int i10 = 0; i10 < c2211s.d(); i10++) {
                a(c2211s.c(i10));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
            return this;
        }

        public b d(int i10, boolean z10) {
            return z10 ? a(i10) : this;
        }

        public C2211s e() {
            AbstractC2240a.g(!this.f31360b);
            this.f31360b = true;
            return new C2211s(this.f31359a);
        }
    }

    public boolean a(int i10) {
        return this.f31358a.get(i10);
    }

    public boolean b(int... iArr) {
        for (int i10 : iArr) {
            if (a(i10)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i10) {
        AbstractC2240a.c(i10, 0, d());
        return this.f31358a.keyAt(i10);
    }

    public int d() {
        return this.f31358a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211s)) {
            return false;
        }
        C2211s c2211s = (C2211s) obj;
        if (N.f33109a >= 24) {
            return this.f31358a.equals(c2211s.f31358a);
        }
        if (d() != c2211s.d()) {
            return false;
        }
        for (int i10 = 0; i10 < d(); i10++) {
            if (c(i10) != c2211s.c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (N.f33109a >= 24) {
            return this.f31358a.hashCode();
        }
        int iD = d();
        for (int i10 = 0; i10 < d(); i10++) {
            iD = (iD * 31) + c(i10);
        }
        return iD;
    }

    private C2211s(SparseBooleanArray sparseBooleanArray) {
        this.f31358a = sparseBooleanArray;
    }
}
