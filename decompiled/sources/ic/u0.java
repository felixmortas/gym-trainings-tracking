package ic;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f29767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29768b;

    public /* synthetic */ u0(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    @Override // ic.e0
    public /* bridge */ /* synthetic */ Object a() {
        return p293vb.A.b(f());
    }

    @Override // ic.e0
    public void b(int i10) {
        if (p293vb.A.n(this.f29767a) < i10) {
            int[] iArr = this.f29767a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, Ob.k.d(i10, p293vb.A.n(iArr) * 2));
            kotlin.jvm.internal.q.f(iArrCopyOf, "copyOf(...)");
            this.f29767a = p293vb.A.e(iArrCopyOf);
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29768b;
    }

    public final void e(int i10) {
        e0.c(this, 0, 1, null);
        int[] iArr = this.f29767a;
        int iD = d();
        this.f29768b = iD + 1;
        p293vb.A.t(iArr, iD, i10);
    }

    public int[] f() {
        int[] iArrCopyOf = Arrays.copyOf(this.f29767a, d());
        kotlin.jvm.internal.q.f(iArrCopyOf, "copyOf(...)");
        return p293vb.A.e(iArrCopyOf);
    }

    private u0(int[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29767a = bufferWithData;
        this.f29768b = p293vb.A.n(bufferWithData);
        b(10);
    }
}
