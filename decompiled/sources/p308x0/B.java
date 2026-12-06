package p308x0;

import java.nio.ByteBuffer;
import p165m0.b;
import p165m0.d;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class B extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f37769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f37770j;

    B() {
    }

    @Override // p165m0.b
    public void e(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC2240a.e(this.f37770j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.f31968b.f31966d) * this.f31969c.f31966d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferL.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f31968b.f31966d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    @Override // p165m0.d
    public b.a h(b.a aVar) throws b.C0583b {
        int[] iArr = this.f37769i;
        if (iArr == null) {
            return b.a.f31962e;
        }
        if (aVar.f31965c != 2) {
            throw new b.C0583b(aVar);
        }
        boolean z10 = aVar.f31964b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f31964b) {
                throw new b.C0583b(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new b.a(aVar.f31963a, iArr.length, 2) : b.a.f31962e;
    }

    @Override // p165m0.d
    protected void i() {
        this.f37770j = this.f37769i;
    }

    @Override // p165m0.d
    protected void k() {
        this.f37770j = null;
        this.f37769i = null;
    }

    public void m(int[] iArr) {
        this.f37769i = iArr;
    }
}
