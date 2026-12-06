package p308x0;

import java.nio.ByteBuffer;
import p165m0.b;
import p165m0.d;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class a0 extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f37943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f37944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f37945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f37947m = N.f33114f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f37948n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f37949o;

    @Override // p165m0.d, p165m0.b
    public ByteBuffer a() {
        int i10;
        if (super.c() && (i10 = this.f37948n) > 0) {
            l(i10).put(this.f37947m, 0, this.f37948n).flip();
            this.f37948n = 0;
        }
        return super.a();
    }

    @Override // p165m0.d, p165m0.b
    public boolean c() {
        return super.c() && this.f37948n == 0;
    }

    @Override // p165m0.b
    public void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f37946l);
        this.f37949o += (long) (iMin / this.f31968b.f31966d);
        this.f37946l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f37946l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f37948n + i11) - this.f37947m.length;
        ByteBuffer byteBufferL = l(length);
        int iP = N.p(length, 0, this.f37948n);
        byteBufferL.put(this.f37947m, 0, iP);
        int iP2 = N.p(length - iP, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iP2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iP2;
        int i13 = this.f37948n - iP;
        this.f37948n = i13;
        byte[] bArr = this.f37947m;
        System.arraycopy(bArr, iP, bArr, 0, i13);
        byteBuffer.get(this.f37947m, this.f37948n, i12);
        this.f37948n += i12;
        byteBufferL.flip();
    }

    @Override // p165m0.d
    public b.a h(b.a aVar) throws b.C0583b {
        if (aVar.f31965c != 2) {
            throw new b.C0583b(aVar);
        }
        this.f37945k = true;
        return (this.f37943i == 0 && this.f37944j == 0) ? b.a.f31962e : aVar;
    }

    @Override // p165m0.d
    protected void i() {
        if (this.f37945k) {
            this.f37945k = false;
            int i10 = this.f37944j;
            int i11 = this.f31968b.f31966d;
            this.f37947m = new byte[i10 * i11];
            this.f37946l = this.f37943i * i11;
        }
        this.f37948n = 0;
    }

    @Override // p165m0.d
    protected void j() {
        if (this.f37945k) {
            int i10 = this.f37948n;
            if (i10 > 0) {
                this.f37949o += (long) (i10 / this.f31968b.f31966d);
            }
            this.f37948n = 0;
        }
    }

    @Override // p165m0.d
    protected void k() {
        this.f37947m = N.f33114f;
    }

    public long m() {
        return this.f37949o;
    }

    public void n() {
        this.f37949o = 0L;
    }

    public void o(int i10, int i11) {
        this.f37943i = i10;
        this.f37944j = i11;
    }
}
