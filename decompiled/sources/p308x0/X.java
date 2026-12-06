package p308x0;

import S0.H;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.primitives.i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import p165m0.b;
import p191o0.AbstractC2240a;
import p191o0.N;
import p269u0.f;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f37923d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f37924e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f37925a = b.f31961a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37927c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37926b = 2;

    private ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = (i11 + SetSpanOperation.SPAN_MAX_PRIORITY) / SetSpanOperation.SPAN_MAX_PRIORITY;
        int length = i12 + 27 + i11;
        if (this.f37926b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f37923d.length;
            length += f37924e.length + length2;
            i10 = length2;
        } else {
            i10 = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.f37926b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(f37923d);
            }
            byteBufferC.put(f37924e);
        }
        int iJ = this.f37927c + H.j(byteBuffer);
        this.f37927c = iJ;
        f(byteBufferC, iJ, this.f37926b, i12, false);
        for (int i13 = 0; i13 < i12; i13++) {
            if (i11 >= 255) {
                byteBufferC.put((byte) -1);
                i11 -= 255;
            } else {
                byteBufferC.put((byte) i11);
                i11 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.f37926b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i10;
            byte[] bArr2 = f37924e;
            byteBufferC.putInt(i10 + bArr2.length + 22, N.x(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, N.x(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.f37926b++;
        return byteBufferC;
    }

    private ByteBuffer c(int i10) {
        if (this.f37925a.capacity() < i10) {
            this.f37925a = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f37925a.clear();
        }
        return this.f37925a;
    }

    private void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(i.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, N.x(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    private void f(ByteBuffer byteBuffer, long j10, int i10, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(i.a(i11));
    }

    public void a(f fVar, List list) {
        AbstractC2240a.e(fVar.f36089d);
        if (fVar.f36089d.limit() - fVar.f36089d.position() == 0) {
            return;
        }
        this.f37925a = b(fVar.f36089d, (this.f37926b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        fVar.g();
        fVar.r(this.f37925a.remaining());
        fVar.f36089d.put(this.f37925a);
        fVar.s();
    }

    public void d() {
        this.f37925a = b.f31961a;
        this.f37927c = 0;
        this.f37926b = 2;
    }
}
