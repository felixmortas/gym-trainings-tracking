package p242s;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f35418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35421d;

    public e() {
        this(0, 1, null);
    }

    private final void c() {
        int[] iArr = this.f35418a;
        int length = iArr.length;
        int i10 = this.f35419b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i12];
        AbstractC2392i.f(iArr, iArr2, 0, i10, length);
        AbstractC2392i.f(this.f35418a, iArr2, i11, 0, this.f35419b);
        this.f35418a = iArr2;
        this.f35419b = 0;
        this.f35420c = length;
        this.f35421d = i12 - 1;
    }

    public final void a(int i10) {
        int[] iArr = this.f35418a;
        int i11 = this.f35420c;
        iArr[i11] = i10;
        int i12 = this.f35421d & (i11 + 1);
        this.f35420c = i12;
        if (i12 == this.f35419b) {
            c();
        }
    }

    public final void b() {
        this.f35420c = this.f35419b;
    }

    public final boolean d() {
        return this.f35419b == this.f35420c;
    }

    public final int e() {
        int i10 = this.f35419b;
        if (i10 == this.f35420c) {
            f fVar = f.f35422a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f35418a[i10];
        this.f35419b = (i10 + 1) & this.f35421d;
        return i11;
    }

    public e(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i10 > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f35421d = i10 - 1;
        this.f35418a = new int[i10];
    }

    public /* synthetic */ e(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}
