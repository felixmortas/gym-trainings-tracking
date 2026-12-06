package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1153g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile int f13277f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f13278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f13280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C1154h f13281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13282e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    private static final class b extends AbstractC1153g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f13283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f13284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13286j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13287k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13288l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13289m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f13290n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f13291o;

        private void M() {
            int i10 = this.f13285i + this.f13286j;
            this.f13285i = i10;
            int i11 = i10 - this.f13288l;
            int i12 = this.f13291o;
            if (i11 <= i12) {
                this.f13286j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13286j = i13;
            this.f13285i = i10 - i13;
        }

        private void P() throws C1167v {
            if (this.f13285i - this.f13287k >= 10) {
                Q();
            } else {
                R();
            }
        }

        private void Q() throws C1167v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13283g;
                int i11 = this.f13287k;
                this.f13287k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C1167v.f();
        }

        private void R() throws C1167v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (F() >= 0) {
                    return;
                }
            }
            throw C1167v.f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public String A() throws C1167v {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f13285i;
                int i11 = this.f13287k;
                if (iJ <= i10 - i11) {
                    String strE = k0.e(this.f13283g, i11, iJ);
                    this.f13287k += iJ;
                    return strE;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ <= 0) {
                throw C1167v.g();
            }
            throw C1167v.m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int B() throws C1167v {
            if (e()) {
                this.f13289m = 0;
                return 0;
            }
            int iJ = J();
            this.f13289m = iJ;
            if (l0.a(iJ) != 0) {
                return this.f13289m;
            }
            throw C1167v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int C() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long D() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean E(int i10) throws C1167v {
            int iB = l0.b(i10);
            if (iB == 0) {
                P();
                return true;
            }
            if (iB == 1) {
                O(8);
                return true;
            }
            if (iB == 2) {
                O(J());
                return true;
            }
            if (iB == 3) {
                N();
                a(l0.c(l0.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw C1167v.e();
            }
            O(4);
            return true;
        }

        public byte F() throws C1167v {
            int i10 = this.f13287k;
            if (i10 == this.f13285i) {
                throw C1167v.m();
            }
            byte[] bArr = this.f13283g;
            this.f13287k = i10 + 1;
            return bArr[i10];
        }

        public byte[] G(int i10) throws C1167v {
            if (i10 > 0) {
                int i11 = this.f13285i;
                int i12 = this.f13287k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f13287k = i13;
                    return Arrays.copyOfRange(this.f13283g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw C1167v.m();
            }
            if (i10 == 0) {
                return AbstractC1166u.f13489d;
            }
            throw C1167v.g();
        }

        public int H() throws C1167v {
            int i10 = this.f13287k;
            if (this.f13285i - i10 < 4) {
                throw C1167v.m();
            }
            byte[] bArr = this.f13283g;
            this.f13287k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long I() throws C1167v {
            int i10 = this.f13287k;
            if (this.f13285i - i10 < 8) {
                throw C1167v.m();
            }
            byte[] bArr = this.f13283g;
            this.f13287k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int J() {
            int i10;
            int i11 = this.f13287k;
            int i12 = this.f13285i;
            if (i12 != i11) {
                byte[] bArr = this.f13283g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13287k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f13287k = i14;
                    return i10;
                }
            }
            return (int) L();
        }

        public long K() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f13287k;
            int i11 = this.f13285i;
            if (i11 != i10) {
                byte[] bArr = this.f13283g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13287k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f13287k = i13;
                    return j10;
                }
            }
            return L();
        }

        long L() throws C1167v {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bF = F();
                j10 |= ((long) (bF & 127)) << i10;
                if ((bF & 128) == 0) {
                    return j10;
                }
            }
            throw C1167v.f();
        }

        public void N() throws C1167v {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void O(int i10) throws C1167v {
            if (i10 >= 0) {
                int i11 = this.f13285i;
                int i12 = this.f13287k;
                if (i10 <= i11 - i12) {
                    this.f13287k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C1167v.m();
            }
            throw C1167v.g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public void a(int i10) throws C1167v {
            if (this.f13289m != i10) {
                throw C1167v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int d() {
            return this.f13287k - this.f13288l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean e() {
            return this.f13287k == this.f13285i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public void k(int i10) {
            this.f13291o = i10;
            M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int l(int i10) throws C1167v {
            if (i10 < 0) {
                throw C1167v.g();
            }
            int iD = i10 + d();
            if (iD < 0) {
                throw C1167v.h();
            }
            int i11 = this.f13291o;
            if (iD > i11) {
                throw C1167v.m();
            }
            this.f13291o = iD;
            M();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean m() {
            return K() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public AbstractC1152f n() {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f13285i;
                int i11 = this.f13287k;
                if (iJ <= i10 - i11) {
                    AbstractC1152f abstractC1152fB = (this.f13284h && this.f13290n) ? AbstractC1152f.B(this.f13283g, i11, iJ) : AbstractC1152f.h(this.f13283g, i11, iJ);
                    this.f13287k += iJ;
                    return abstractC1152fB;
                }
            }
            return iJ == 0 ? AbstractC1152f.f13267b : AbstractC1152f.A(G(iJ));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public double o() {
            return Double.longBitsToDouble(I());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int p() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int q() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long r() {
            return I();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public float s() {
            return Float.intBitsToFloat(H());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int t() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long u() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int v() {
            return H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long w() {
            return I();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int x() {
            return AbstractC1153g.b(J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long y() {
            return AbstractC1153g.c(K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public String z() throws C1167v {
            int iJ = J();
            if (iJ > 0) {
                int i10 = this.f13285i;
                int i11 = this.f13287k;
                if (iJ <= i10 - i11) {
                    String str = new String(this.f13283g, i11, iJ, AbstractC1166u.f13487b);
                    this.f13287k += iJ;
                    return str;
                }
            }
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw C1167v.g();
            }
            throw C1167v.m();
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f13291o = ViewDefaults.NUMBER_OF_LINES;
            this.f13283g = bArr;
            this.f13285i = i11 + i10;
            this.f13287k = i10;
            this.f13288l = i10;
            this.f13284h = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    private static final class c extends AbstractC1153g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final InputStream f13292g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f13293h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13294i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13295j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13296k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13297l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13298m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f13299n;

        private static int F(InputStream inputStream) throws C1167v {
            try {
                return inputStream.available();
            } catch (C1167v e10) {
                e10.j();
                throw e10;
            }
        }

        private static int G(InputStream inputStream, byte[] bArr, int i10, int i11) throws C1167v {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (C1167v e10) {
                e10.j();
                throw e10;
            }
        }

        private AbstractC1152f H(int i10) throws IOException {
            byte[] bArrK = K(i10);
            if (bArrK != null) {
                return AbstractC1152f.g(bArrK);
            }
            int i11 = this.f13296k;
            int i12 = this.f13294i;
            int length = i12 - i11;
            this.f13298m += i12;
            this.f13296k = 0;
            this.f13294i = 0;
            List<byte[]> listL = L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13293h, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC1152f.A(bArr);
        }

        private byte[] J(int i10, boolean z10) throws IOException {
            byte[] bArrK = K(i10);
            if (bArrK != null) {
                return z10 ? (byte[]) bArrK.clone() : bArrK;
            }
            int i11 = this.f13296k;
            int i12 = this.f13294i;
            int length = i12 - i11;
            this.f13298m += i12;
            this.f13296k = 0;
            this.f13294i = 0;
            List<byte[]> listL = L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13293h, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] K(int i10) throws C1167v {
            if (i10 == 0) {
                return AbstractC1166u.f13489d;
            }
            if (i10 < 0) {
                throw C1167v.g();
            }
            int i11 = this.f13298m;
            int i12 = this.f13296k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f13280c > 0) {
                throw C1167v.l();
            }
            int i14 = this.f13299n;
            if (i13 > i14) {
                V((i14 - i11) - i12);
                throw C1167v.m();
            }
            int i15 = this.f13294i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > F(this.f13292g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13293h, this.f13296k, bArr, 0, i15);
            this.f13298m += this.f13294i;
            this.f13296k = 0;
            this.f13294i = 0;
            while (i15 < i10) {
                int iG = G(this.f13292g, bArr, i15, i10 - i15);
                if (iG == -1) {
                    throw C1167v.m();
                }
                this.f13298m += iG;
                i15 += iG;
            }
            return bArr;
        }

        private List L(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f13292g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C1167v.m();
                    }
                    this.f13298m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void R() {
            int i10 = this.f13294i + this.f13295j;
            this.f13294i = i10;
            int i11 = this.f13298m + i10;
            int i12 = this.f13299n;
            if (i11 <= i12) {
                this.f13295j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13295j = i13;
            this.f13294i = i10 - i13;
        }

        private void S(int i10) throws C1167v {
            if (a0(i10)) {
                return;
            }
            if (i10 <= (this.f13280c - this.f13298m) - this.f13296k) {
                throw C1167v.m();
            }
            throw C1167v.l();
        }

        private static long T(InputStream inputStream, long j10) throws C1167v {
            try {
                return inputStream.skip(j10);
            } catch (C1167v e10) {
                e10.j();
                throw e10;
            }
        }

        private void W(int i10) throws C1167v {
            if (i10 < 0) {
                throw C1167v.g();
            }
            int i11 = this.f13298m;
            int i12 = this.f13296k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f13299n;
            if (i13 > i14) {
                V((i14 - i11) - i12);
                throw C1167v.m();
            }
            this.f13298m = i11 + i12;
            int i15 = this.f13294i - i12;
            this.f13294i = 0;
            this.f13296k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jT = T(this.f13292g, j10);
                    if (jT < 0 || jT > j10) {
                        throw new IllegalStateException(this.f13292g.getClass() + "#skip returned invalid result: " + jT + "\nThe InputStream implementation is buggy.");
                    }
                    if (jT == 0) {
                        break;
                    } else {
                        i15 += (int) jT;
                    }
                } catch (Throwable th) {
                    this.f13298m += i15;
                    R();
                    throw th;
                }
            }
            this.f13298m += i15;
            R();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f13294i;
            int i17 = i16 - this.f13296k;
            this.f13296k = i16;
            S(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f13294i;
                if (i18 <= i19) {
                    this.f13296k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f13296k = i19;
                    S(1);
                }
            }
        }

        private void X() throws C1167v {
            if (this.f13294i - this.f13296k >= 10) {
                Y();
            } else {
                Z();
            }
        }

        private void Y() throws C1167v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13293h;
                int i11 = this.f13296k;
                this.f13296k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C1167v.f();
        }

        private void Z() throws C1167v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (I() >= 0) {
                    return;
                }
            }
            throw C1167v.f();
        }

        private boolean a0(int i10) throws C1167v {
            int i11 = this.f13296k;
            int i12 = i11 + i10;
            int i13 = this.f13294i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f13280c;
            int i15 = this.f13298m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f13299n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f13293h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f13298m += i11;
                this.f13294i -= i11;
                this.f13296k = 0;
            }
            InputStream inputStream = this.f13292g;
            byte[] bArr2 = this.f13293h;
            int i16 = this.f13294i;
            int iG = G(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f13280c - this.f13298m) - i16));
            if (iG == 0 || iG < -1 || iG > this.f13293h.length) {
                throw new IllegalStateException(this.f13292g.getClass() + "#read(byte[]) returned invalid result: " + iG + "\nThe InputStream implementation is buggy.");
            }
            if (iG <= 0) {
                return false;
            }
            this.f13294i += iG;
            R();
            if (this.f13294i >= i10) {
                return true;
            }
            return a0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public String A() throws IOException {
            byte[] bArrJ;
            int iO = O();
            int i10 = this.f13296k;
            int i11 = this.f13294i;
            if (iO <= i11 - i10 && iO > 0) {
                bArrJ = this.f13293h;
                this.f13296k = i10 + iO;
            } else {
                if (iO == 0) {
                    return "";
                }
                i10 = 0;
                if (iO <= i11) {
                    S(iO);
                    bArrJ = this.f13293h;
                    this.f13296k = iO;
                } else {
                    bArrJ = J(iO, false);
                }
            }
            return k0.e(bArrJ, i10, iO);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int B() throws C1167v {
            if (e()) {
                this.f13297l = 0;
                return 0;
            }
            int iO = O();
            this.f13297l = iO;
            if (l0.a(iO) != 0) {
                return this.f13297l;
            }
            throw C1167v.c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int C() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long D() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean E(int i10) throws C1167v {
            int iB = l0.b(i10);
            if (iB == 0) {
                X();
                return true;
            }
            if (iB == 1) {
                V(8);
                return true;
            }
            if (iB == 2) {
                V(O());
                return true;
            }
            if (iB == 3) {
                U();
                a(l0.c(l0.a(i10), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw C1167v.e();
            }
            V(4);
            return true;
        }

        public byte I() throws C1167v {
            if (this.f13296k == this.f13294i) {
                S(1);
            }
            byte[] bArr = this.f13293h;
            int i10 = this.f13296k;
            this.f13296k = i10 + 1;
            return bArr[i10];
        }

        public int M() throws C1167v {
            int i10 = this.f13296k;
            if (this.f13294i - i10 < 4) {
                S(4);
                i10 = this.f13296k;
            }
            byte[] bArr = this.f13293h;
            this.f13296k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public long N() throws C1167v {
            int i10 = this.f13296k;
            if (this.f13294i - i10 < 8) {
                S(8);
                i10 = this.f13296k;
            }
            byte[] bArr = this.f13293h;
            this.f13296k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public int O() {
            int i10;
            int i11 = this.f13296k;
            int i12 = this.f13294i;
            if (i12 != i11) {
                byte[] bArr = this.f13293h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13296k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f13296k = i14;
                    return i10;
                }
            }
            return (int) Q();
        }

        public long P() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f13296k;
            int i11 = this.f13294i;
            if (i11 != i10) {
                byte[] bArr = this.f13293h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13296k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f13296k = i13;
                    return j10;
                }
            }
            return Q();
        }

        long Q() throws C1167v {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bI = I();
                j10 |= ((long) (bI & 127)) << i10;
                if ((bI & 128) == 0) {
                    return j10;
                }
            }
            throw C1167v.f();
        }

        public void U() throws C1167v {
            int iB;
            do {
                iB = B();
                if (iB == 0) {
                    return;
                }
            } while (E(iB));
        }

        public void V(int i10) throws C1167v {
            int i11 = this.f13294i;
            int i12 = this.f13296k;
            if (i10 > i11 - i12 || i10 < 0) {
                W(i10);
            } else {
                this.f13296k = i12 + i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public void a(int i10) throws C1167v {
            if (this.f13297l != i10) {
                throw C1167v.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int d() {
            return this.f13298m + this.f13296k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean e() {
            return this.f13296k == this.f13294i && !a0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public void k(int i10) {
            this.f13299n = i10;
            R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int l(int i10) throws C1167v {
            if (i10 < 0) {
                throw C1167v.g();
            }
            int i11 = i10 + this.f13298m + this.f13296k;
            int i12 = this.f13299n;
            if (i11 > i12) {
                throw C1167v.m();
            }
            this.f13299n = i11;
            R();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public boolean m() {
            return P() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public AbstractC1152f n() {
            int iO = O();
            int i10 = this.f13294i;
            int i11 = this.f13296k;
            if (iO > i10 - i11 || iO <= 0) {
                return iO == 0 ? AbstractC1152f.f13267b : H(iO);
            }
            AbstractC1152f abstractC1152fH = AbstractC1152f.h(this.f13293h, i11, iO);
            this.f13296k += iO;
            return abstractC1152fH;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public double o() {
            return Double.longBitsToDouble(N());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int p() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int q() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long r() {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public float s() {
            return Float.intBitsToFloat(M());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int t() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long u() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int v() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long w() {
            return N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public int x() {
            return AbstractC1153g.b(O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public long y() {
            return AbstractC1153g.c(P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1153g
        public String z() throws C1167v {
            int iO = O();
            if (iO > 0) {
                int i10 = this.f13294i;
                int i11 = this.f13296k;
                if (iO <= i10 - i11) {
                    String str = new String(this.f13293h, i11, iO, AbstractC1166u.f13487b);
                    this.f13296k += iO;
                    return str;
                }
            }
            if (iO == 0) {
                return "";
            }
            if (iO > this.f13294i) {
                return new String(J(iO, false), AbstractC1166u.f13487b);
            }
            S(iO);
            String str2 = new String(this.f13293h, this.f13296k, iO, AbstractC1166u.f13487b);
            this.f13296k += iO;
            return str2;
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f13299n = ViewDefaults.NUMBER_OF_LINES;
            AbstractC1166u.b(inputStream, "input");
            this.f13292g = inputStream;
            this.f13293h = new byte[i10];
            this.f13294i = 0;
            this.f13296k = 0;
            this.f13298m = 0;
        }
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static AbstractC1153g f(InputStream inputStream) {
        return g(inputStream, 4096);
    }

    public static AbstractC1153g g(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? h(AbstractC1166u.f13489d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static AbstractC1153g h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static AbstractC1153g i(byte[] bArr, int i10, int i11) {
        return j(bArr, i10, i11, false);
    }

    static AbstractC1153g j(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.l(i11);
            return bVar;
        } catch (C1167v e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract String A();

    public abstract int B();

    public abstract int C();

    public abstract long D();

    public abstract boolean E(int i10);

    public abstract void a(int i10);

    public abstract int d();

    public abstract boolean e();

    public abstract void k(int i10);

    public abstract int l(int i10);

    public abstract boolean m();

    public abstract AbstractC1152f n();

    public abstract double o();

    public abstract int p();

    public abstract int q();

    public abstract long r();

    public abstract float s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract String z();

    private AbstractC1153g() {
        this.f13279b = f13277f;
        this.f13280c = ViewDefaults.NUMBER_OF_LINES;
        this.f13282e = false;
    }
}
