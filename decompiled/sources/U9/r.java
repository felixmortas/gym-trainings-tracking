package U9;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8509a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f8511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f8512c;

        a(int i10, int i11, float f10) {
            this.f8510a = i10;
            this.f8511b = i11;
            this.f8512c = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f8510a == aVar.f8510a && this.f8511b == aVar.f8511b && Float.compare(aVar.f8512c, this.f8512c) == 0) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f8510a * 31) + this.f8511b) * 31;
            float f10 = this.f8512c;
            return i10 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
        }

        public String toString() {
            return "Size{width=" + this.f8510a + ", height=" + this.f8511b + ", scaleFactor=" + this.f8512c + '}';
        }
    }

    public r(float f10) {
        this.f8509a = f10;
    }

    private int a(float f10) {
        return (int) Math.ceil(f10 / this.f8509a);
    }

    private int c(int i10) {
        int i11 = i10 % 64;
        return i11 == 0 ? i10 : (i10 - i11) + 64;
    }

    boolean b(int i10, int i11) {
        return a((float) i11) == 0 || a((float) i10) == 0;
    }

    a d(int i10, int i11) {
        float f10 = i10;
        int iC = c(a(f10));
        float f11 = f10 / iC;
        return new a(iC, (int) Math.ceil(i11 / f11), f11);
    }
}
