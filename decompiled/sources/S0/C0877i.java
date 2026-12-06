package S0;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p152l0.InterfaceC2204k;

/* JADX INFO: renamed from: S0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0877i implements InterfaceC0885q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2204k f6723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6725d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6728g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f6726e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f6722a = new byte[4096];

    static {
        p152l0.y.a("media3.extractor");
    }

    public C0877i(InterfaceC2204k interfaceC2204k, long j10, long j11) {
        this.f6723b = interfaceC2204k;
        this.f6725d = j10;
        this.f6724c = j11;
    }

    private void o(int i10) {
        if (i10 != -1) {
            this.f6725d += (long) i10;
        }
    }

    private void p(int i10) {
        int i11 = this.f6727f + i10;
        byte[] bArr = this.f6726e;
        if (i11 > bArr.length) {
            this.f6726e = Arrays.copyOf(this.f6726e, p191o0.N.p(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int q(byte[] bArr, int i10, int i11) {
        int i12 = this.f6728g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f6726e, 0, bArr, i10, iMin);
        u(iMin);
        return iMin;
    }

    private int r(byte[] bArr, int i10, int i11, int i12, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f6723b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int s(int i10) {
        int iMin = Math.min(this.f6728g, i10);
        u(iMin);
        return iMin;
    }

    private void u(int i10) {
        int i11 = this.f6728g - i10;
        this.f6728g = i11;
        this.f6727f = 0;
        byte[] bArr = this.f6726e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f6726e = bArr2;
    }

    @Override // S0.InterfaceC0885q
    public int b(int i10) throws EOFException, InterruptedIOException {
        int iS = s(i10);
        if (iS == 0) {
            byte[] bArr = this.f6722a;
            iS = r(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        o(iS);
        return iS;
    }

    @Override // S0.InterfaceC0885q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        if (!k(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f6726e, this.f6727f - i11, bArr, i10, i11);
        return true;
    }

    @Override // S0.InterfaceC0885q
    public void e() {
        this.f6727f = 0;
    }

    @Override // S0.InterfaceC0885q
    public boolean f(byte[] bArr, int i10, int i11, boolean z10) throws EOFException, InterruptedIOException {
        int iQ = q(bArr, i10, i11);
        while (iQ < i11 && iQ != -1) {
            iQ = r(bArr, i10, i11, iQ, z10);
        }
        o(iQ);
        return iQ != -1;
    }

    @Override // S0.InterfaceC0885q
    public long g() {
        return this.f6725d + ((long) this.f6727f);
    }

    @Override // S0.InterfaceC0885q
    public long getLength() {
        return this.f6724c;
    }

    @Override // S0.InterfaceC0885q
    public long getPosition() {
        return this.f6725d;
    }

    @Override // S0.InterfaceC0885q
    public void h(int i10) throws EOFException, InterruptedIOException {
        k(i10, false);
    }

    @Override // S0.InterfaceC0885q
    public int i(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        C0877i c0877i;
        int iMin;
        p(i11);
        int i12 = this.f6728g;
        int i13 = this.f6727f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c0877i = this;
            iMin = c0877i.r(this.f6726e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c0877i.f6728g += iMin;
        } else {
            c0877i = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c0877i.f6726e, c0877i.f6727f, bArr, i10, iMin);
        c0877i.f6727f += iMin;
        return iMin;
    }

    @Override // S0.InterfaceC0885q
    public void j(int i10) throws EOFException, InterruptedIOException {
        t(i10, false);
    }

    @Override // S0.InterfaceC0885q
    public boolean k(int i10, boolean z10) throws EOFException, InterruptedIOException {
        p(i10);
        int iR = this.f6728g - this.f6727f;
        while (iR < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iR = r(this.f6726e, this.f6727f, i11, iR, z11);
            if (iR == -1) {
                return false;
            }
            this.f6728g = this.f6727f + iR;
            i10 = i11;
            z10 = z11;
        }
        this.f6727f += i10;
        return true;
    }

    @Override // S0.InterfaceC0885q
    public void n(byte[] bArr, int i10, int i11) {
        c(bArr, i10, i11, false);
    }

    @Override // S0.InterfaceC0885q, p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int iQ = q(bArr, i10, i11);
        if (iQ == 0) {
            iQ = r(bArr, i10, i11, 0, true);
        }
        o(iQ);
        return iQ;
    }

    @Override // S0.InterfaceC0885q
    public void readFully(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        f(bArr, i10, i11, false);
    }

    public boolean t(int i10, boolean z10) throws EOFException, InterruptedIOException {
        int iS = s(i10);
        while (iS < i10 && iS != -1) {
            iS = r(this.f6722a, -iS, Math.min(i10, this.f6722a.length + iS), iS, z10);
        }
        o(iS);
        return iS != -1;
    }
}
