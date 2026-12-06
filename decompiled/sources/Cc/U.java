package Cc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public final class U extends C0717h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient byte[][] f1410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int[] f1411g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(byte[][] segments, int[] directory) {
        super(C0717h.f1453e.k());
        kotlin.jvm.internal.q.g(segments, "segments");
        kotlin.jvm.internal.q.g(directory, "directory");
        this.f1410f = segments;
        this.f1411g = directory;
    }

    private final C0717h R() {
        return new C0717h(M());
    }

    private final Object writeReplace() {
        C0717h c0717hR = R();
        kotlin.jvm.internal.q.e(c0717hR, "null cannot be cast to non-null type java.lang.Object");
        return c0717hR;
    }

    @Override // Cc.C0717h
    public boolean B(int i10, C0717h other, int i11, int i12) {
        kotlin.jvm.internal.q.g(other, "other");
        if (i10 < 0 || i10 > H() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = Dc.e.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : P()[iB - 1];
            int i15 = P()[iB] - i14;
            int i16 = P()[Q().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.C(i11, Q()[iB], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // Cc.C0717h
    public boolean C(int i10, byte[] other, int i11, int i12) {
        kotlin.jvm.internal.q.g(other, "other");
        if (i10 < 0 || i10 > H() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = Dc.e.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : P()[iB - 1];
            int i15 = P()[iB] - i14;
            int i16 = P()[Q().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!AbstractC0711b.a(Q()[iB], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // Cc.C0717h
    public C0717h J(int i10, int i11) {
        int iE = AbstractC0711b.e(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i10 + " < 0").toString());
        }
        if (iE > H()) {
            throw new IllegalArgumentException(("endIndex=" + iE + " > length(" + H() + ')').toString());
        }
        int i12 = iE - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iE + " < beginIndex=" + i10).toString());
        }
        if (i10 == 0 && iE == H()) {
            return this;
        }
        if (i10 == iE) {
            return C0717h.f1453e;
        }
        int iB = Dc.e.b(this, i10);
        int iB2 = Dc.e.b(this, iE - 1);
        byte[][] bArr = (byte[][]) AbstractC2392i.m(Q(), iB, iB2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iB <= iB2) {
            int i13 = iB;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(P()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = P()[Q().length + i13];
                if (i13 == iB2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iB != 0 ? P()[iB - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new U(bArr, iArr);
    }

    @Override // Cc.C0717h
    public C0717h L() {
        return R().L();
    }

    @Override // Cc.C0717h
    public byte[] M() {
        byte[] bArr = new byte[H()];
        int length = Q().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = P()[length + i10];
            int i14 = P()[i10];
            int i15 = i14 - i11;
            AbstractC2392i.e(Q()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // Cc.C0717h
    public void O(C0714e buffer, int i10, int i11) {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        int i12 = i10 + i11;
        int iB = Dc.e.b(this, i10);
        while (i10 < i12) {
            int i13 = iB == 0 ? 0 : P()[iB - 1];
            int i14 = P()[iB] - i13;
            int i15 = P()[Q().length + iB];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            S s10 = new S(Q()[iB], i16, i16 + iMin, true, false);
            S s11 = buffer.f1441a;
            if (s11 == null) {
                s10.f1404g = s10;
                s10.f1403f = s10;
                buffer.f1441a = s10;
            } else {
                kotlin.jvm.internal.q.d(s11);
                S s12 = s11.f1404g;
                kotlin.jvm.internal.q.d(s12);
                s12.c(s10);
            }
            i10 += iMin;
            iB++;
        }
        buffer.R0(buffer.W0() + ((long) i11));
    }

    public final int[] P() {
        return this.f1411g;
    }

    public final byte[][] Q() {
        return this.f1410f;
    }

    @Override // Cc.C0717h
    public String a() {
        return R().a();
    }

    @Override // Cc.C0717h
    public void c(int i10, byte[] target, int i11, int i12) {
        kotlin.jvm.internal.q.g(target, "target");
        long j10 = i12;
        AbstractC0711b.b(H(), i10, j10);
        AbstractC0711b.b(target.length, i11, j10);
        int i13 = i12 + i10;
        int iB = Dc.e.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : P()[iB - 1];
            int i15 = P()[iB] - i14;
            int i16 = P()[Q().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = i16 + (i10 - i14);
            AbstractC2392i.e(Q()[iB], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
    }

    @Override // Cc.C0717h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0717h) {
            C0717h c0717h = (C0717h) obj;
            if (c0717h.H() == H() && B(0, c0717h, 0, H())) {
                return true;
            }
        }
        return false;
    }

    @Override // Cc.C0717h
    public C0717h f(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.q.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = Q().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = P()[length + i10];
            int i13 = P()[i10];
            messageDigest.update(Q()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.q.d(bArrDigest);
        return new C0717h(bArrDigest);
    }

    @Override // Cc.C0717h
    public int hashCode() {
        int iL = l();
        if (iL != 0) {
            return iL;
        }
        int length = Q().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = P()[length + i10];
            int i14 = P()[i10];
            byte[] bArr = Q()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        D(i11);
        return i11;
    }

    @Override // Cc.C0717h
    public int m() {
        return P()[Q().length - 1];
    }

    @Override // Cc.C0717h
    public String p() {
        return R().p();
    }

    @Override // Cc.C0717h
    public int r(byte[] other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        return R().r(other, i10);
    }

    @Override // Cc.C0717h
    public byte[] t() {
        return M();
    }

    @Override // Cc.C0717h
    public String toString() {
        return R().toString();
    }

    @Override // Cc.C0717h
    public byte u(int i10) {
        AbstractC0711b.b(P()[Q().length - 1], i10, 1L);
        int iB = Dc.e.b(this, i10);
        return Q()[iB][(i10 - (iB == 0 ? 0 : P()[iB - 1])) + P()[Q().length + iB]];
    }

    @Override // Cc.C0717h
    public int x(byte[] other, int i10) {
        kotlin.jvm.internal.q.g(other, "other");
        return R().x(other, i10);
    }
}
