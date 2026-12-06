package J0;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p152l0.InterfaceC2204k;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.b f3879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p191o0.B f3881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f3882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f3883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f3884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f3885g;

    private static final class a implements O0.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O0.a f3888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f3889d;

        public a(long j10, int i10) {
            d(j10, i10);
        }

        @Override // O0.b.a
        public O0.a a() {
            return (O0.a) AbstractC2240a.e(this.f3888c);
        }

        public a b() {
            this.f3888c = null;
            a aVar = this.f3889d;
            this.f3889d = null;
            return aVar;
        }

        public void c(O0.a aVar, a aVar2) {
            this.f3888c = aVar;
            this.f3889d = aVar2;
        }

        public void d(long j10, int i10) {
            AbstractC2240a.g(this.f3888c == null);
            this.f3886a = j10;
            this.f3887b = j10 + ((long) i10);
        }

        public int e(long j10) {
            return ((int) (j10 - this.f3886a)) + this.f3888c.f5217b;
        }

        @Override // O0.b.a
        public O0.b.a next() {
            a aVar = this.f3889d;
            if (aVar == null || aVar.f3888c == null) {
                return null;
            }
            return aVar;
        }
    }

    public Y(O0.b bVar) {
        this.f3879a = bVar;
        int iE = bVar.e();
        this.f3880b = iE;
        this.f3881c = new p191o0.B(32);
        a aVar = new a(0L, iE);
        this.f3882d = aVar;
        this.f3883e = aVar;
        this.f3884f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f3888c == null) {
            return;
        }
        this.f3879a.d(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j10) {
        while (j10 >= aVar.f3887b) {
            aVar = aVar.f3889d;
        }
        return aVar;
    }

    private void g(int i10) {
        long j10 = this.f3885g + ((long) i10);
        this.f3885g = j10;
        a aVar = this.f3884f;
        if (j10 == aVar.f3887b) {
            this.f3884f = aVar.f3889d;
        }
    }

    private int h(int i10) {
        a aVar = this.f3884f;
        if (aVar.f3888c == null) {
            aVar.c(this.f3879a.a(), new a(this.f3884f.f3887b, this.f3880b));
        }
        return Math.min(i10, (int) (this.f3884f.f3887b - this.f3885g));
    }

    private static a i(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarD = d(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarD.f3887b - j10));
            byteBuffer.put(aVarD.f3888c.f5216a, aVarD.e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f3887b) {
                aVarD = aVarD.f3889d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j10, byte[] bArr, int i10) {
        a aVarD = d(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarD.f3887b - j10));
            System.arraycopy(aVarD.f3888c.f5216a, aVarD.e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarD.f3887b) {
                aVarD = aVarD.f3889d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, p269u0.f fVar, a0.b bVar, p191o0.B b10) {
        long j10 = bVar.f3931b;
        int iN = 1;
        b10.Q(1);
        a aVarJ = j(aVar, j10, b10.e(), 1);
        long j11 = j10 + 1;
        byte b11 = b10.e()[0];
        boolean z10 = (b11 & 128) != 0;
        int i10 = b11 & 127;
        p269u0.c cVar = fVar.f36088c;
        byte[] bArr = cVar.f36075a;
        if (bArr == null) {
            cVar.f36075a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j11, cVar.f36075a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            b10.Q(2);
            aVarJ2 = j(aVarJ2, j12, b10.e(), 2);
            j12 += 2;
            iN = b10.N();
        }
        int i11 = iN;
        int[] iArr = cVar.f36078d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f36079e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            b10.Q(i12);
            aVarJ2 = j(aVarJ2, j12, b10.e(), i12);
            j12 += (long) i12;
            b10.U(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = b10.N();
                iArr4[i13] = b10.L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f3930a - ((int) (j12 - bVar.f3931b));
        }
        S0.O.a aVar2 = (S0.O.a) p191o0.N.i(bVar.f3932c);
        cVar.c(i11, iArr2, iArr4, aVar2.f6619b, cVar.f36075a, aVar2.f6618a, aVar2.f6620c, aVar2.f6621d);
        long j13 = bVar.f3931b;
        int i14 = (int) (j12 - j13);
        bVar.f3931b = j13 + ((long) i14);
        bVar.f3930a -= i14;
        return aVarJ2;
    }

    private static a l(a aVar, p269u0.f fVar, a0.b bVar, p191o0.B b10) {
        if (fVar.t()) {
            aVar = k(aVar, fVar, bVar, b10);
        }
        if (!fVar.i()) {
            fVar.r(bVar.f3930a);
            return i(aVar, bVar.f3931b, fVar.f36089d, bVar.f3930a);
        }
        b10.Q(4);
        a aVarJ = j(aVar, bVar.f3931b, b10.e(), 4);
        int iL = b10.L();
        bVar.f3931b += 4;
        bVar.f3930a -= 4;
        fVar.r(iL);
        a aVarI = i(aVarJ, bVar.f3931b, fVar.f36089d, iL);
        bVar.f3931b += (long) iL;
        int i10 = bVar.f3930a - iL;
        bVar.f3930a = i10;
        fVar.w(i10);
        return i(aVarI, bVar.f3931b, fVar.f36092g, bVar.f3930a);
    }

    public void b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f3882d;
            if (j10 < aVar.f3887b) {
                break;
            }
            this.f3879a.c(aVar.f3888c);
            this.f3882d = this.f3882d.b();
        }
        if (this.f3883e.f3886a < aVar.f3886a) {
            this.f3883e = aVar;
        }
    }

    public void c(long j10) {
        AbstractC2240a.a(j10 <= this.f3885g);
        this.f3885g = j10;
        if (j10 != 0) {
            a aVar = this.f3882d;
            if (j10 != aVar.f3886a) {
                while (this.f3885g > aVar.f3887b) {
                    aVar = aVar.f3889d;
                }
                a aVar2 = (a) AbstractC2240a.e(aVar.f3889d);
                a(aVar2);
                a aVar3 = new a(aVar.f3887b, this.f3880b);
                aVar.f3889d = aVar3;
                if (this.f3885g == aVar.f3887b) {
                    aVar = aVar3;
                }
                this.f3884f = aVar;
                if (this.f3883e == aVar2) {
                    this.f3883e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f3882d);
        a aVar4 = new a(this.f3885g, this.f3880b);
        this.f3882d = aVar4;
        this.f3883e = aVar4;
        this.f3884f = aVar4;
    }

    public long e() {
        return this.f3885g;
    }

    public void f(p269u0.f fVar, a0.b bVar) {
        l(this.f3883e, fVar, bVar, this.f3881c);
    }

    public void m(p269u0.f fVar, a0.b bVar) {
        this.f3883e = l(this.f3883e, fVar, bVar, this.f3881c);
    }

    public void n() {
        a(this.f3882d);
        this.f3882d.d(0L, this.f3880b);
        a aVar = this.f3882d;
        this.f3883e = aVar;
        this.f3884f = aVar;
        this.f3885g = 0L;
        this.f3879a.b();
    }

    public void o() {
        this.f3883e = this.f3882d;
    }

    public int p(InterfaceC2204k interfaceC2204k, int i10, boolean z10) throws EOFException {
        int iH = h(i10);
        a aVar = this.f3884f;
        int i11 = interfaceC2204k.read(aVar.f3888c.f5216a, aVar.e(this.f3885g), iH);
        if (i11 != -1) {
            g(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(p191o0.B b10, int i10) {
        while (i10 > 0) {
            int iH = h(i10);
            a aVar = this.f3884f;
            b10.l(aVar.f3888c.f5216a, aVar.e(this.f3885g), iH);
            i10 -= iH;
            g(iH);
        }
    }
}
