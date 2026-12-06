package p191o0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f33191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f33194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33195e;

    public s() {
        this(16);
    }

    public void a() {
        this.f33191a = 0;
        this.f33192b = -1;
        this.f33193c = 0;
    }

    public long b() {
        if (this.f33193c != 0) {
            return this.f33194d[this.f33191a];
        }
        throw new NoSuchElementException();
    }

    public boolean c() {
        return this.f33193c == 0;
    }

    public long d() {
        int i10 = this.f33193c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f33194d;
        int i11 = this.f33191a;
        long j10 = jArr[i11];
        this.f33191a = this.f33195e & (i11 + 1);
        this.f33193c = i10 - 1;
        return j10;
    }

    public s(int i10) {
        AbstractC2240a.a(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f33191a = 0;
        this.f33192b = -1;
        this.f33193c = 0;
        long[] jArr = new long[i10];
        this.f33194d = jArr;
        this.f33195e = jArr.length - 1;
    }
}
