package p152l0;

/* JADX INFO: renamed from: l0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2200g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31307b;

    public C2200g(int i10, float f10) {
        this.f31306a = i10;
        this.f31307b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2200g.class == obj.getClass()) {
            C2200g c2200g = (C2200g) obj;
            if (this.f31306a == c2200g.f31306a && Float.compare(c2200g.f31307b, this.f31307b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f31306a) * 31) + Float.floatToIntBits(this.f31307b);
    }
}
