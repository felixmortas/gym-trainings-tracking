package p152l0;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final T f31243e = new T(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f31244f = N.I0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f31245g = N.I0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f31246h = N.I0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f31247i = N.I0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f31251d;

    public T(int i10, int i11) {
        this(i10, i11, 0, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T) {
            T t10 = (T) obj;
            if (this.f31248a == t10.f31248a && this.f31249b == t10.f31249b && this.f31250c == t10.f31250c && this.f31251d == t10.f31251d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.f31248a) * 31) + this.f31249b) * 31) + this.f31250c) * 31) + Float.floatToRawIntBits(this.f31251d);
    }

    public T(int i10, int i11, int i12, float f10) {
        this.f31248a = i10;
        this.f31249b = i11;
        this.f31250c = i12;
        this.f31251d = f10;
    }
}
