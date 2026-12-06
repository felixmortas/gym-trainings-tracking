package ic;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f29788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29789b;

    public /* synthetic */ x0(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // ic.e0
    public /* bridge */ /* synthetic */ Object a() {
        return p293vb.C.b(f());
    }

    @Override // ic.e0
    public void b(int i10) {
        if (p293vb.C.n(this.f29788a) < i10) {
            long[] jArr = this.f29788a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, Ob.k.d(i10, p293vb.C.n(jArr) * 2));
            kotlin.jvm.internal.q.f(jArrCopyOf, "copyOf(...)");
            this.f29788a = p293vb.C.e(jArrCopyOf);
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29789b;
    }

    public final void e(long j10) {
        e0.c(this, 0, 1, null);
        long[] jArr = this.f29788a;
        int iD = d();
        this.f29789b = iD + 1;
        p293vb.C.t(jArr, iD, j10);
    }

    public long[] f() {
        long[] jArrCopyOf = Arrays.copyOf(this.f29788a, d());
        kotlin.jvm.internal.q.f(jArrCopyOf, "copyOf(...)");
        return p293vb.C.e(jArrCopyOf);
    }

    private x0(long[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29788a = bufferWithData;
        this.f29789b = p293vb.C.n(bufferWithData);
        b(10);
    }
}
