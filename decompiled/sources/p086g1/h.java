package p086g1;

import K6.d;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p016b1.c;
import p152l0.A;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f28274b = new a() { // from class: g1.g
        @Override // g1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return h.c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f28275a;

    public interface a {
        boolean a(int i10, int i11, int i12, int i13, int i14);
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f28276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f28277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f28278c;

        public b(int i10, boolean z10, int i11) {
            this.f28276a = i10;
            this.f28277b = z10;
            this.f28278c = i11;
        }
    }

    public h() {
        this(null);
    }

    private static int A(B b10, int i10) {
        byte[] bArrE = b10.e();
        int iF = b10.f();
        int i11 = iF;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iF + i10) {
                return i10;
            }
            if ((bArrE[i11] & 255) == 255 && bArrE[i12] == 0) {
                System.arraycopy(bArrE, i11 + 2, bArrE, i12, (i10 - (i11 - iF)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean B(B b10, int i10, int i11, boolean z10) {
        int iK;
        long jK;
        int iN;
        int i12;
        int iF = b10.f();
        while (true) {
            try {
                boolean z11 = true;
                if (b10.a() < i11) {
                    b10.U(iF);
                    return true;
                }
                if (i10 >= 3) {
                    iK = b10.q();
                    jK = b10.J();
                    iN = b10.N();
                } else {
                    iK = b10.K();
                    jK = b10.K();
                    iN = 0;
                }
                if (iK == 0 && jK == 0 && iN == 0) {
                    b10.U(iF);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jK) != 0) {
                        b10.U(iF);
                        return false;
                    }
                    jK = (((jK >> 24) & 255) << 21) | (jK & 255) | (((jK >> 8) & 255) << 7) | (((jK >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iN & 64) != 0 ? 1 : 0;
                    if ((iN & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iN & 32) != 0 ? 1 : 0;
                    if ((iN & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jK < i12) {
                    b10.U(iF);
                    return false;
                }
                if (b10.a() < jK) {
                    b10.U(iF);
                    return false;
                }
                b10.V((int) jK);
            } catch (Throwable th) {
                b10.U(iF);
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? N.f33114f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static p086g1.a f(B b10, int i10, int i11) {
        int iZ;
        String str;
        int iH = b10.H();
        Charset charsetW = w(iH);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        b10.l(bArr, 0, i12);
        if (i11 == 2) {
            str = "image/" + K6.b.e(new String(bArr, 0, 3, d.f4283b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = K6.b.e(new String(bArr, 0, iZ, d.f4283b));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i13 = bArr[iZ + 1] & 255;
        int i14 = iZ + 2;
        int iY = y(bArr, i14, iH);
        return new p086g1.a(str, new String(bArr, i14, iY - i14, charsetW), i13, d(bArr, iY + v(iH), i12));
    }

    private static p086g1.b g(B b10, int i10, String str) {
        byte[] bArr = new byte[i10];
        b10.l(bArr, 0, i10);
        return new p086g1.b(str, bArr);
    }

    private static c h(B b10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iF = b10.f();
        int iZ = z(b10.e(), iF);
        String str = new String(b10.e(), iF, iZ - iF, d.f4283b);
        b10.U(iZ + 1);
        int iQ = b10.q();
        int iQ2 = b10.q();
        long J10 = b10.J();
        if (J10 == 4294967295L) {
            J10 = -1;
        }
        long J11 = b10.J();
        long j10 = J11 == 4294967295L ? -1L : J11;
        ArrayList arrayList = new ArrayList();
        int i13 = iF + i10;
        while (b10.f() < i13) {
            i iVarK = k(i11, b10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iQ, iQ2, J10, j10, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(B b10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iF = b10.f();
        int iZ = z(b10.e(), iF);
        String str = new String(b10.e(), iF, iZ - iF, d.f4283b);
        b10.U(iZ + 1);
        int iH = b10.H();
        boolean z11 = (iH & 2) != 0;
        boolean z12 = (iH & 1) != 0;
        int iH2 = b10.H();
        String[] strArr = new String[iH2];
        for (int i13 = 0; i13 < iH2; i13++) {
            int iF2 = b10.f();
            int iZ2 = z(b10.e(), iF2);
            strArr[i13] = new String(b10.e(), iF2, iZ2 - iF2, d.f4283b);
            b10.U(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iF + i10;
        while (b10.f() < i14) {
            i iVarK = k(i11, b10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(B b10, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iH = b10.H();
        Charset charsetW = w(iH);
        byte[] bArr = new byte[3];
        b10.l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        b10.l(bArr2, 0, i11);
        int iY = y(bArr2, 0, iH);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iH);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iH), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [g1.i] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [o0.B] */
    /* JADX WARN: Type inference failed for: r1v11, types: [o0.B] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [o0.B] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static i k(int i10, B b10, boolean z10, int i11, a aVar) throws Throwable {
        int iL;
        ?? r10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ?? r11;
        Throwable th;
        ?? r12;
        int i12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        A.b bVarG;
        int i13 = i10;
        B b11 = b10;
        int iH = b11.H();
        int iH2 = b11.H();
        int iH3 = b11.H();
        boolean z15 = false;
        int iH4 = i13 >= 3 ? b11.H() : 0;
        if (i13 == 4) {
            iL = b11.L();
            if (!z10) {
                iL = (((iL >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY) << 21) | (iL & SetSpanOperation.SPAN_MAX_PRIORITY) | (((iL >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY) << 7) | (((iL >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY) << 14);
            }
        } else {
            iL = i13 == 3 ? b11.L() : b11.K();
        }
        int iA = iL;
        int iN = i13 >= 3 ? b11.N() : 0;
        if (iH == 0 && iH2 == 0 && iH3 == 0 && iH4 == 0 && iA == 0 && iN == 0) {
            b11.U(b11.g());
            return null;
        }
        int iF = b11.f() + iA;
        if (iF > b11.g()) {
            q.h("Id3Decoder", "Frame size exceeds remaining tag data");
            b11.U(b11.g());
            return null;
        }
        if (aVar != null) {
            boolean zA = aVar.a(i13, iH, iH2, iH3, iH4);
            i13 = i13;
            r10 = iH;
            iA = iH2;
            if (!zA) {
                b11.U(iF);
                return null;
            }
        } else {
            iA = iH2;
            r10 = iH;
        }
        if (i13 == 3) {
            z11 = (iN & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
            z13 = (iN & 64) != 0;
            z12 = (iN & 32) != 0;
            z14 = false;
            z15 = z11;
        } else if (i13 == 4) {
            boolean z16 = (iN & 64) != 0;
            boolean z17 = (iN & 8) != 0;
            boolean z18 = (iN & 4) != 0;
            z14 = (iN & 2) != 0;
            z15 = (iN & 1) != 0;
            z12 = z16;
            z11 = z15;
            z15 = z17;
            z13 = z18;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (z15 || z13) {
            q.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            b11.U(iF);
            return null;
        }
        if (z12) {
            iA--;
            b11.V(1);
        }
        if (z11) {
            iA -= 4;
            b11.V(4);
        }
        if (z14) {
            iA = A(b11, iA);
        }
        try {
            try {
                if (r10 == 84 && iA == 88 && iH3 == 88 && (i13 == 2 || iH4 == 88)) {
                    bVarG = s(b11, iA);
                } else if (r10 == 84) {
                    bVarG = q(b11, iA, x(i13, r10, iA, iH3, iH4));
                } else if (r10 == 87 && iA == 88 && iH3 == 88 && (i13 == 2 || iH4 == 88)) {
                    bVarG = u(b11, iA);
                } else if (r10 == 87) {
                    bVarG = t(b11, iA, x(i13, r10, iA, iH3, iH4));
                } else {
                    if (r10 != 80 || iA != 82 || iH3 != 73 || iH4 != 86) {
                        if (r10 == 71 && iA == 69 && iH3 == 79 && (iH4 == 66 || i13 == 2)) {
                            bVarG = l(b11, iA);
                        } else {
                            th = null;
                            try {
                                if (i13 != 2 ? r10 == 65 && iA == 80 && iH3 == 73 && iH4 == 67 : r10 == 80 && iA == 73 && iH3 == 67) {
                                    bVarG = f(b11, iA, i13);
                                } else {
                                    if (r10 != 67 || iA != 79 || iH3 != 77 || (iH4 != 77 && i13 != 2)) {
                                        if (r10 == 67 && iA == 72 && iH3 == 65 && iH4 == 80) {
                                            r10 = r10;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i12 = iH3;
                                            try {
                                                bVarG = h(b11, iA, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = b10;
                                            } catch (Exception e10) {
                                                e = e10;
                                                i13 = i10;
                                                r14 = b10;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e11) {
                                                e = e11;
                                                i13 = i10;
                                                r14 = b10;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r12 = b10;
                                                r12.U(iF);
                                                throw th;
                                            }
                                        } else {
                                            r10 = r10;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i12 = iH3;
                                            try {
                                                if (r10 == 67 && iA == 84 && i12 == 79 && iH4 == 67) {
                                                    i13 = i10;
                                                    B b12 = b10;
                                                    bVarG = i(b12, iA, i13, z10, i11, aVar);
                                                    r10 = b12;
                                                } else {
                                                    i13 = i10;
                                                    B b13 = b10;
                                                    if (r10 == 77 && iA == 76 && i12 == 76 && iH4 == 84) {
                                                        bVarG = n(b13, iA);
                                                        r10 = b13;
                                                    } else {
                                                        bVarG = g(b13, iA, x(i13, r10, iA, i12, iH4));
                                                        r10 = b13;
                                                    }
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e13) {
                                                e = e13;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r12 = r10;
                                                r12.U(iF);
                                                throw th;
                                            }
                                        }
                                        if (r15 == 0) {
                                            q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                                        }
                                        return r15;
                                    }
                                    bVarG = j(b11, iA);
                                }
                                r10 = b11;
                                iA = iA;
                                r10 = r10;
                                i12 = iH3;
                            } catch (Exception e14) {
                                e = e14;
                                r11 = r10;
                                iA = iA;
                                i12 = iH3;
                                r14 = b11;
                                r13 = r11;
                                r14.U(iF);
                                r15 = th;
                                r16 = r13;
                                if (r15 == 0) {
                                    q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                                }
                                return r15;
                            } catch (OutOfMemoryError e15) {
                                e = e15;
                                r11 = r10;
                                iA = iA;
                                i12 = iH3;
                                r14 = b11;
                                r13 = r11;
                                r14.U(iF);
                                r15 = th;
                                r16 = r13;
                                if (r15 == 0) {
                                    q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                                }
                                return r15;
                            }
                        }
                        r10.U(iF);
                        r15 = bVarG;
                        e = th;
                        r16 = r10;
                        if (r15 == 0) {
                            q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                        }
                        return r15;
                    }
                    bVarG = o(b11, iA);
                }
                r10 = b11;
                iA = iA;
                th = null;
                r10 = r10;
                i12 = iH3;
                r10.U(iF);
                r15 = bVarG;
                e = th;
                r16 = r10;
            } catch (Throwable th4) {
                th = th4;
                r12 = b11;
            }
        } catch (Exception e16) {
            e = e16;
            r11 = r10;
            iA = iA;
            th = null;
            i12 = iH3;
            r14 = b11;
            r13 = r11;
            r14.U(iF);
            r15 = th;
            r16 = r13;
            if (r15 == 0) {
                q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
            }
            return r15;
        } catch (OutOfMemoryError e17) {
            e = e17;
            r11 = r10;
            iA = iA;
            th = null;
            i12 = iH3;
            r14 = b11;
            r13 = r11;
            r14.U(iF);
            r15 = th;
            r16 = r13;
            if (r15 == 0) {
                q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
            }
            return r15;
        }
        if (r15 == 0) {
            q.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
        }
        return r15;
    }

    private static f l(B b10, int i10) {
        int iH = b10.H();
        Charset charsetW = w(iH);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        b10.l(bArr, 0, i11);
        int iZ = z(bArr, 0);
        String strT = p152l0.B.t(new String(bArr, 0, iZ, d.f4283b));
        int i12 = iZ + 1;
        int iY = y(bArr, i12, iH);
        String strP = p(bArr, i12, iY, charsetW);
        int iV = iY + v(iH);
        int iY2 = y(bArr, iV, iH);
        return new f(strT, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iH), i11));
    }

    private static b m(B b10) {
        if (b10.a() < 10) {
            q.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iK = b10.K();
        if (iK != 4801587) {
            q.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iK)));
            return null;
        }
        int iH = b10.H();
        b10.V(1);
        int iH2 = b10.H();
        int iG = b10.G();
        if (iH == 2) {
            if ((iH2 & 64) != 0) {
                q.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iH == 3) {
            if ((iH2 & 64) != 0) {
                int iQ = b10.q();
                b10.V(iQ);
                iG -= iQ + 4;
            }
        } else {
            if (iH != 4) {
                q.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iH);
                return null;
            }
            if ((iH2 & 64) != 0) {
                int iG2 = b10.G();
                b10.V(iG2 - 4);
                iG -= iG2;
            }
            if ((iH2 & 16) != 0) {
                iG -= 10;
            }
        }
        return new b(iH, iH < 4 && (iH2 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0, iG);
    }

    private static l n(B b10, int i10) {
        int iN = b10.N();
        int iK = b10.K();
        int iK2 = b10.K();
        int iH = b10.H();
        int iH2 = b10.H();
        p191o0.A a10 = new p191o0.A();
        a10.m(b10);
        int i11 = ((i10 - 10) * 8) / (iH + iH2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH3 = a10.h(iH);
            int iH4 = a10.h(iH2);
            iArr[i12] = iH3;
            iArr2[i12] = iH4;
        }
        return new l(iN, iK, iK2, iArr, iArr2);
    }

    private static m o(B b10, int i10) {
        byte[] bArr = new byte[i10];
        b10.l(bArr, 0, i10);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, d.f4283b), d(bArr, iZ + 1, i10));
    }

    private static String p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static n q(B b10, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iH = b10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        b10.l(bArr, 0, i11);
        return new n(str, null, r(bArr, iH, 0));
    }

    private static AbstractC1768x r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC1768x.x("");
        }
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        int iY = y(bArr, i11, i10);
        while (i11 < iY) {
            aVarN.a(new String(bArr, i11, iY - i11, w(i10)));
            i11 = v(i10) + iY;
            iY = y(bArr, i11, i10);
        }
        AbstractC1768x abstractC1768xK = aVarN.k();
        return abstractC1768xK.isEmpty() ? AbstractC1768x.x("") : abstractC1768xK;
    }

    private static n s(B b10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = b10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        b10.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        return new n("TXXX", new String(bArr, 0, iY, w(iH)), r(bArr, iH, iY + v(iH)));
    }

    private static o t(B b10, int i10, String str) {
        byte[] bArr = new byte[i10];
        b10.l(bArr, 0, i10);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), d.f4283b));
    }

    private static o u(B b10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = b10.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        b10.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        String str = new String(bArr, 0, iY, w(iH));
        int iV = iY + v(iH);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), d.f4283b));
    }

    private static int v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset w(int i10) {
        if (i10 == 1) {
            return d.f4287f;
        }
        if (i10 != 2) {
            return i10 != 3 ? d.f4283b : d.f4284c;
        }
        return d.f4285d;
    }

    private static String x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int y(byte[] bArr, int i10, int i11) {
        int iZ = z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i10) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // p016b1.c
    protected A b(p016b1.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public A e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        B b10 = new B(bArr, i10);
        b bVarM = m(b10);
        if (bVarM == null) {
            return null;
        }
        int iF = b10.f();
        int i11 = bVarM.f28276a == 2 ? 6 : 10;
        int iA = bVarM.f28278c;
        if (bVarM.f28277b) {
            iA = A(b10, bVarM.f28278c);
        }
        b10.T(iF + iA);
        boolean z10 = false;
        if (!B(b10, bVarM.f28276a, i11, false)) {
            if (bVarM.f28276a != 4 || !B(b10, 4, i11, true)) {
                q.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f28276a);
                return null;
            }
            z10 = true;
        }
        while (b10.a() >= i11) {
            i iVarK = k(bVarM.f28276a, b10, z10, i11, this.f28275a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new A(arrayList);
    }

    public h(a aVar) {
        this.f28275a = aVar;
    }
}
