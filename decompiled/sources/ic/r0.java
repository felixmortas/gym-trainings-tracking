package ic;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f29757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29758b;

    public /* synthetic */ r0(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    @Override // ic.e0
    public /* bridge */ /* synthetic */ Object a() {
        return p293vb.y.b(f());
    }

    @Override // ic.e0
    public void b(int i10) {
        if (p293vb.y.n(this.f29757a) < i10) {
            byte[] bArr = this.f29757a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, Ob.k.d(i10, p293vb.y.n(bArr) * 2));
            kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
            this.f29757a = p293vb.y.e(bArrCopyOf);
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29758b;
    }

    public final void e(byte b10) {
        e0.c(this, 0, 1, null);
        byte[] bArr = this.f29757a;
        int iD = d();
        this.f29758b = iD + 1;
        p293vb.y.t(bArr, iD, b10);
    }

    public byte[] f() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f29757a, d());
        kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
        return p293vb.y.e(bArrCopyOf);
    }

    private r0(byte[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29757a = bufferWithData;
        this.f29758b = p293vb.y.n(bufferWithData);
        b(10);
    }
}
