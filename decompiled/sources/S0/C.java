package S0;

import java.util.Collections;
import java.util.List;
import p191o0.AbstractC2244e;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f6579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f6581l;

    private C(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, int i18, String str) {
        this.f6570a = list;
        this.f6571b = i10;
        this.f6572c = i11;
        this.f6573d = i12;
        this.f6574e = i13;
        this.f6575f = i14;
        this.f6576g = i15;
        this.f6577h = i16;
        this.f6578i = i17;
        this.f6579j = f10;
        this.f6580k = i18;
        this.f6581l = str;
    }

    public static C a(p191o0.B b10) throws p152l0.C {
        boolean z10;
        try {
            b10.V(21);
            int iH = b10.H() & 3;
            int iH2 = b10.H();
            int iF = b10.f();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                z10 = true;
                if (i11 >= iH2) {
                    break;
                }
                b10.V(1);
                int iN = b10.N();
                for (int i13 = 0; i13 < iN; i13++) {
                    int iN2 = b10.N();
                    i12 += iN2 + 4;
                    b10.V(iN2);
                }
                i11++;
            }
            b10.U(iF);
            byte[] bArr = new byte[i12];
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            float f10 = 1.0f;
            String strC = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < iH2) {
                int iH3 = b10.H() & 63;
                int iN3 = b10.N();
                int i24 = i10;
                while (i24 < iN3) {
                    int iN4 = b10.N();
                    boolean z11 = z10;
                    byte[] bArr2 = p204p0.d.f33534a;
                    int i25 = iH;
                    System.arraycopy(bArr2, i10, bArr, i23, bArr2.length);
                    int length = i23 + bArr2.length;
                    System.arraycopy(b10.e(), b10.f(), bArr, length, iN4);
                    if (iH3 == 33 && i24 == 0) {
                        p0.d.a aVarH = p204p0.d.h(bArr, length, length + iN4);
                        i14 = aVarH.f33548k;
                        i15 = aVarH.f33549l;
                        i16 = aVarH.f33543f + 8;
                        i17 = aVarH.f33544g + 8;
                        int i26 = aVarH.f33552o;
                        int i27 = aVarH.f33553p;
                        int i28 = aVarH.f33554q;
                        float f11 = aVarH.f33550m;
                        int i29 = aVarH.f33551n;
                        strC = AbstractC2244e.c(aVarH.f33538a, aVarH.f33539b, aVarH.f33540c, aVarH.f33541d, aVarH.f33545h, aVarH.f33546i);
                        f10 = f11;
                        i21 = i29;
                        i19 = i27;
                        i20 = i28;
                        i18 = i26;
                    }
                    i23 = length + iN4;
                    b10.V(iN4);
                    i24++;
                    z10 = z11;
                    iH = i25;
                    iH2 = iH2;
                    i10 = 0;
                }
                i22++;
                i10 = 0;
            }
            return new C(i12 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iH + 1, i14, i15, i16, i17, i18, i19, i20, f10, i21, strC);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw p152l0.C.a("Error parsing HEVC config", e10);
        }
    }
}
