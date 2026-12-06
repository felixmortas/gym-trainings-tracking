package S0;

import java.util.ArrayList;
import java.util.List;
import p191o0.AbstractC2244e;

/* JADX INFO: renamed from: S0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0872d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f6684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f6685l;

    private C0872d(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f6674a = list;
        this.f6675b = i10;
        this.f6676c = i11;
        this.f6677d = i12;
        this.f6678e = i13;
        this.f6679f = i14;
        this.f6680g = i15;
        this.f6681h = i16;
        this.f6682i = i17;
        this.f6683j = i18;
        this.f6684k = f10;
        this.f6685l = str;
    }

    private static byte[] a(p191o0.B b10) {
        int iN = b10.N();
        int iF = b10.f();
        b10.V(iN);
        return AbstractC2244e.d(b10.e(), iF, iN);
    }

    public static C0872d b(p191o0.B b10) throws p152l0.C {
        String strA;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            b10.V(4);
            int iH = (b10.H() & 3) + 1;
            if (iH == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iH2 = b10.H() & 31;
            for (int i18 = 0; i18 < iH2; i18++) {
                arrayList.add(a(b10));
            }
            int iH3 = b10.H();
            for (int i19 = 0; i19 < iH3; i19++) {
                arrayList.add(a(b10));
            }
            if (iH2 > 0) {
                p0.d.c cVarL = p204p0.d.l((byte[]) arrayList.get(0), iH, ((byte[]) arrayList.get(0)).length);
                int i20 = cVarL.f33563f;
                int i21 = cVarL.f33564g;
                int i22 = cVarL.f33566i + 8;
                int i23 = cVarL.f33567j + 8;
                int i24 = cVarL.f33574q;
                int i25 = cVarL.f33575r;
                int i26 = cVarL.f33576s;
                int i27 = cVarL.f33577t;
                float f11 = cVarL.f33565h;
                strA = AbstractC2244e.a(cVarL.f33558a, cVarL.f33559b, cVarL.f33560c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strA = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C0872d(arrayList, iH, i10, i11, i12, i13, i16, i17, i14, i15, f10, strA);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw p152l0.C.a("Error parsing AVC config", e10);
        }
    }
}
