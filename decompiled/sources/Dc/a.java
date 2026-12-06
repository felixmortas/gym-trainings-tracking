package Dc;

import Cc.AbstractC0711b;
import Cc.C0714e;
import Cc.K;
import Cc.S;
import Cc.b0;
import java.io.EOFException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f1626a = b0.a("0123456789abcdef");

    public static final C0714e.a a(C0714e c0714e, C0714e.a unsafeCursor) {
        q.g(c0714e, "<this>");
        q.g(unsafeCursor, "unsafeCursor");
        C0714e.a aVarG = AbstractC0711b.g(unsafeCursor);
        if (aVarG.f1443a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarG.f1443a = c0714e;
        aVarG.f1444b = true;
        return aVarG;
    }

    public static final byte[] b() {
        return f1626a;
    }

    public static final boolean c(S segment, int i10, byte[] bytes, int i11, int i12) {
        q.g(segment, "segment");
        q.g(bytes, "bytes");
        int i13 = segment.f1400c;
        byte[] bArr = segment.f1398a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.f1403f;
                q.d(segment);
                byte[] bArr2 = segment.f1398a;
                bArr = bArr2;
                i10 = segment.f1399b;
                i13 = segment.f1400c;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String d(C0714e c0714e, long j10) throws EOFException {
        q.g(c0714e, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c0714e.X(j11) == 13) {
                String strS0 = c0714e.s0(j11);
                c0714e.skip(2L);
                return strS0;
            }
        }
        String strS1 = c0714e.s0(j10);
        c0714e.skip(1L);
        return strS1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int e(C0714e c0714e, K options, boolean z10) {
        int i10;
        int i11;
        S s10;
        int i12;
        int i13;
        q.g(c0714e, "<this>");
        q.g(options, "options");
        S s11 = c0714e.f1441a;
        if (s11 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = s11.f1398a;
        int i14 = s11.f1399b;
        int i15 = s11.f1400c;
        int[] iArrG = options.g();
        S s12 = s11;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrG[i17];
            int i20 = i17 + 2;
            int i21 = iArrG[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (s12 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrG[i20]) {
                        i11 = iArrG[i20 + i19];
                        if (i10 == i15) {
                            s12 = s12.f1403f;
                            q.d(s12);
                            i10 = s12.f1399b;
                            bArr = s12.f1398a;
                            i15 = s12.f1400c;
                            if (s12 == s11) {
                                s12 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrG[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        q.d(s12);
                        S s13 = s12.f1403f;
                        q.d(s13);
                        i13 = s13.f1399b;
                        byte[] bArr2 = s13.f1398a;
                        i12 = s13.f1400c;
                        if (s13 != s11) {
                            s10 = s13;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            s10 = null;
                        }
                    } else {
                        s10 = s12;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrG[i26];
                        i10 = i13;
                        i15 = i12;
                        s12 = s10;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    s12 = s10;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int f(C0714e c0714e, K k10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(c0714e, k10, z10);
    }
}
