package ic;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class M extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f29670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29671b;

    public M(long[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29670a = bufferWithData;
        this.f29671b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        long[] jArr = this.f29670a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Ob.k.d(i10, jArr.length * 2));
            kotlin.jvm.internal.q.f(jArrCopyOf, "copyOf(...)");
            this.f29670a = jArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29671b;
    }

    public final void e(long j10) {
        e0.c(this, 0, 1, null);
        long[] jArr = this.f29670a;
        int iD = d();
        this.f29671b = iD + 1;
        jArr[iD] = j10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public long[] a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f29670a, d());
        kotlin.jvm.internal.q.f(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}
