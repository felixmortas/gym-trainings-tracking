package ic;

import java.util.Arrays;

/* JADX INFO: renamed from: ic.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2063z extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f29791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29792b;

    public C2063z(float[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29791a = bufferWithData;
        this.f29792b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        float[] fArr = this.f29791a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Ob.k.d(i10, fArr.length * 2));
            kotlin.jvm.internal.q.f(fArrCopyOf, "copyOf(...)");
            this.f29791a = fArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29792b;
    }

    public final void e(float f10) {
        e0.c(this, 0, 1, null);
        float[] fArr = this.f29791a;
        int iD = d();
        this.f29792b = iD + 1;
        fArr[iD] = f10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public float[] a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f29791a, d());
        kotlin.jvm.internal.q.f(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }
}
