package ic;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class A0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f29651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29652b;

    public /* synthetic */ A0(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    @Override // ic.e0
    public /* bridge */ /* synthetic */ Object a() {
        return p293vb.F.b(f());
    }

    @Override // ic.e0
    public void b(int i10) {
        if (p293vb.F.n(this.f29651a) < i10) {
            short[] sArr = this.f29651a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, Ob.k.d(i10, p293vb.F.n(sArr) * 2));
            kotlin.jvm.internal.q.f(sArrCopyOf, "copyOf(...)");
            this.f29651a = p293vb.F.e(sArrCopyOf);
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29652b;
    }

    public final void e(short s10) {
        e0.c(this, 0, 1, null);
        short[] sArr = this.f29651a;
        int iD = d();
        this.f29652b = iD + 1;
        p293vb.F.t(sArr, iD, s10);
    }

    public short[] f() {
        short[] sArrCopyOf = Arrays.copyOf(this.f29651a, d());
        kotlin.jvm.internal.q.f(sArrCopyOf, "copyOf(...)");
        return p293vb.F.e(sArrCopyOf);
    }

    private A0(short[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29651a = bufferWithData;
        this.f29652b = p293vb.F.n(bufferWithData);
        b(10);
    }
}
