package p308x0;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.nio.ByteBuffer;
import p165m0.b;
import p165m0.d;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f37928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f37929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f37930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f37931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f37932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f37933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f37934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f37935p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f37937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f37938s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f37939t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f37940u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f37941v;

    public Y() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private void A(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        AbstractC2240a.a(this.f37940u >= i10);
        if (i11 == 2) {
            int i12 = this.f37939t;
            int i13 = this.f37940u;
            int i14 = i12 + i13;
            byte[] bArr = this.f37938s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f37941v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f37941v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f37941v, 0, i15);
                    System.arraycopy(this.f37938s, 0, this.f37941v, i15, length);
                }
            }
        } else {
            int i16 = this.f37939t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f37938s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f37941v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f37941v, 0, length2);
                System.arraycopy(this.f37938s, 0, this.f37941v, length2, i10 - length2);
            }
        }
        AbstractC2240a.b(i10 % this.f37933n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        AbstractC2240a.g(this.f37939t < this.f37938s.length);
        y(this.f37941v, i10, i11);
    }

    private void B(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f37938s.length));
        int iS = s(byteBuffer);
        if (iS == byteBuffer.position()) {
            this.f37935p = 1;
        } else {
            byteBuffer.limit(Math.min(iS, byteBuffer.capacity()));
            x(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void C(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & SetSpanOperation.SPAN_MAX_PRIORITY);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void E(ByteBuffer byteBuffer) {
        int length;
        int i10;
        AbstractC2240a.g(this.f37939t < this.f37938s.length);
        int iLimit = byteBuffer.limit();
        int iT = t(byteBuffer);
        int iPosition = iT - byteBuffer.position();
        int i11 = this.f37939t;
        int i12 = this.f37940u;
        int i13 = i11 + i12;
        byte[] bArr = this.f37938s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iT < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f37938s, i10, iMin);
        int i14 = this.f37940u + iMin;
        this.f37940u = i14;
        AbstractC2240a.g(i14 <= this.f37938s.length);
        boolean z11 = z10 && iPosition < length;
        z(z11);
        if (z11) {
            this.f37935p = 0;
            this.f37937r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int F(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    private int m(float f10) {
        return n((int) f10);
    }

    private int n(int i10) {
        int i11 = this.f37933n;
        return (i10 / i11) * i11;
    }

    private int o(int i10, int i11) {
        int i12 = this.f37930k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    private int p(int i10, int i11) {
        return (((this.f37930k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    private int q(int i10) {
        int iR = ((r(this.f37932m) - this.f37937r) * this.f37933n) - (this.f37938s.length / 2);
        AbstractC2240a.g(iR >= 0);
        return m(Math.min((i10 * this.f37928i) + 0.5f, iR));
    }

    private int r(long j10) {
        return (int) ((j10 * ((long) this.f31968b.f31963a)) / 1000000);
    }

    private int s(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (v(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f37933n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    private int t(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (v(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f37933n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private boolean v(byte b10, byte b11) {
        return Math.abs(F(b10, b11)) > this.f37929j;
    }

    private void w(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            C(bArr, i12, (F(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? p(i12, i10 - 1) : i11 == 2 ? o(i12, i10 - 1) : this.f37930k)) / 100);
        }
    }

    private void x(ByteBuffer byteBuffer) {
        l(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void y(byte[] bArr, int i10, int i11) {
        AbstractC2240a.b(i10 % this.f37933n == 0, "byteOutput size is not aligned to frame size " + i10);
        w(bArr, i10, i11);
        l(i10).put(bArr, 0, i10).flip();
    }

    private void z(boolean z10) {
        int length;
        int iQ;
        int i10 = this.f37940u;
        byte[] bArr = this.f37938s;
        if (i10 == bArr.length || z10) {
            if (this.f37937r == 0) {
                if (z10) {
                    A(i10, 3);
                    length = i10;
                } else {
                    AbstractC2240a.g(i10 >= bArr.length / 2);
                    length = this.f37938s.length / 2;
                    A(length, 0);
                }
                iQ = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iQ2 = q(length2) + (this.f37938s.length / 2);
                A(iQ2, 2);
                iQ = iQ2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iQ = q(length);
                A(iQ, 1);
            }
            AbstractC2240a.h(length % this.f37933n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            AbstractC2240a.g(i10 >= iQ);
            this.f37940u -= length;
            int i11 = this.f37939t + length;
            this.f37939t = i11;
            this.f37939t = i11 % this.f37938s.length;
            int i12 = this.f37937r;
            int i13 = this.f37933n;
            this.f37937r = i12 + (iQ / i13);
            this.f37936q += (long) ((length - iQ) / i13);
        }
    }

    public void D(boolean z10) {
        this.f37934o = z10;
    }

    @Override // p165m0.d, p165m0.b
    public boolean b() {
        return super.b() && this.f37934o;
    }

    @Override // p165m0.b
    public void e(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !g()) {
            int i10 = this.f37935p;
            if (i10 == 0) {
                B(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                E(byteBuffer);
            }
        }
    }

    @Override // p165m0.d
    protected b.a h(b.a aVar) throws b.C0583b {
        if (aVar.f31965c == 2) {
            return aVar.f31963a == -1 ? b.a.f31962e : aVar;
        }
        throw new b.C0583b(aVar);
    }

    @Override // p165m0.d
    public void i() {
        if (b()) {
            this.f37933n = this.f31968b.f31964b * 2;
            int iN = n(r(this.f37931l) / 2) * 2;
            if (this.f37938s.length != iN) {
                this.f37938s = new byte[iN];
                this.f37941v = new byte[iN];
            }
        }
        this.f37935p = 0;
        this.f37936q = 0L;
        this.f37937r = 0;
        this.f37939t = 0;
        this.f37940u = 0;
    }

    @Override // p165m0.d
    public void j() {
        if (this.f37940u > 0) {
            z(true);
            this.f37937r = 0;
        }
    }

    @Override // p165m0.d
    public void k() {
        this.f37934o = false;
        byte[] bArr = N.f33114f;
        this.f37938s = bArr;
        this.f37941v = bArr;
    }

    public long u() {
        return this.f37936q;
    }

    public Y(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f37937r = 0;
        this.f37939t = 0;
        this.f37940u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        AbstractC2240a.a(z10);
        this.f37931l = j10;
        this.f37928i = f10;
        this.f37932m = j11;
        this.f37930k = i10;
        this.f37929j = s10;
        byte[] bArr = N.f33114f;
        this.f37938s = bArr;
        this.f37941v = bArr;
    }
}
