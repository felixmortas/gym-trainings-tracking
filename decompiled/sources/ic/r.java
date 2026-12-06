package ic;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f29755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29756b;

    public r(double[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29755a = bufferWithData;
        this.f29756b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        double[] dArr = this.f29755a;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, Ob.k.d(i10, dArr.length * 2));
            kotlin.jvm.internal.q.f(dArrCopyOf, "copyOf(...)");
            this.f29755a = dArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29756b;
    }

    public final void e(double d10) {
        e0.c(this, 0, 1, null);
        double[] dArr = this.f29755a;
        int iD = d();
        this.f29756b = iD + 1;
        dArr[iD] = d10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public double[] a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f29755a, d());
        kotlin.jvm.internal.q.f(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }
}
