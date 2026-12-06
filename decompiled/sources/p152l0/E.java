package p152l0;

import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f31037d = new E(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f31038e = N.I0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f31039f = N.I0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31042c;

    public E(float f10) {
        this(f10, 1.0f);
    }

    public long a(long j10) {
        return j10 * ((long) this.f31042c);
    }

    public E b(float f10) {
        return new E(f10, this.f31041b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E.class == obj.getClass()) {
            E e10 = (E) obj;
            if (this.f31040a == e10.f31040a && this.f31041b == e10.f31041b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f31040a)) * 31) + Float.floatToRawIntBits(this.f31041b);
    }

    public String toString() {
        return N.H("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f31040a), Float.valueOf(this.f31041b));
    }

    public E(float f10, float f11) {
        AbstractC2240a.a(f10 > 0.0f);
        AbstractC2240a.a(f11 > 0.0f);
        this.f31040a = f10;
        this.f31041b = f11;
        this.f31042c = Math.round(f10 * 1000.0f);
    }
}
