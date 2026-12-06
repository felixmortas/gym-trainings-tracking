package p191o0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f33190b;

    public r() {
        this(32);
    }

    public void a(long j10) {
        int i10 = this.f33189a;
        long[] jArr = this.f33190b;
        if (i10 == jArr.length) {
            this.f33190b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f33190b;
        int i11 = this.f33189a;
        this.f33189a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long b(int i10) {
        if (i10 >= 0 && i10 < this.f33189a) {
            return this.f33190b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f33189a);
    }

    public int c() {
        return this.f33189a;
    }

    public r(int i10) {
        this.f33190b = new long[i10];
    }
}
