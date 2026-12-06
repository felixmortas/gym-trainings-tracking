package p191o0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f33100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f33101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f33103d;

    public G() {
        this(10);
    }

    private void b(long j10, Object obj) {
        int i10 = this.f33102c;
        int i11 = this.f33103d;
        Object[] objArr = this.f33101b;
        int length = (i10 + i11) % objArr.length;
        this.f33100a[length] = j10;
        objArr[length] = obj;
        this.f33103d = i11 + 1;
    }

    private void d(long j10) {
        int i10 = this.f33103d;
        if (i10 > 0) {
            if (j10 <= this.f33100a[((this.f33102c + i10) - 1) % this.f33101b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f33101b.length;
        if (this.f33103d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArrF = f(i10);
        int i11 = this.f33102c;
        int i12 = length - i11;
        System.arraycopy(this.f33100a, i11, jArr, 0, i12);
        System.arraycopy(this.f33101b, this.f33102c, objArrF, 0, i12);
        int i13 = this.f33102c;
        if (i13 > 0) {
            System.arraycopy(this.f33100a, 0, jArr, i12, i13);
            System.arraycopy(this.f33101b, 0, objArrF, i12, this.f33102c);
        }
        this.f33100a = jArr;
        this.f33101b = objArrF;
        this.f33102c = 0;
    }

    private static Object[] f(int i10) {
        return new Object[i10];
    }

    private Object h(long j10, boolean z10) {
        Object objK = null;
        long j11 = Long.MAX_VALUE;
        while (this.f33103d > 0) {
            long j12 = j10 - this.f33100a[this.f33102c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            objK = k();
            j11 = j12;
        }
        return objK;
    }

    private Object k() {
        AbstractC2240a.g(this.f33103d > 0);
        Object[] objArr = this.f33101b;
        int i10 = this.f33102c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f33102c = (i10 + 1) % objArr.length;
        this.f33103d--;
        return obj;
    }

    public synchronized void a(long j10, Object obj) {
        d(j10);
        e();
        b(j10, obj);
    }

    public synchronized void c() {
        this.f33102c = 0;
        this.f33103d = 0;
        Arrays.fill(this.f33101b, (Object) null);
    }

    public synchronized Object g(long j10) {
        return h(j10, false);
    }

    public synchronized Object i() {
        return this.f33103d == 0 ? null : k();
    }

    public synchronized Object j(long j10) {
        return h(j10, true);
    }

    public synchronized int l() {
        return this.f33103d;
    }

    public G(int i10) {
        this.f33100a = new long[i10];
        this.f33101b = f(i10);
    }
}
