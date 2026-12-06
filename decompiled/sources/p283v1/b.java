package p283v1;

import android.text.TextUtils;
import com.google.common.collect.B;
import com.google.common.collect.C;
import com.google.common.collect.Y;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f36346d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final B f36347e = B.x("auto", "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final B f36348f = B.y("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final B f36349g = B.x("filled", "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final B f36350h = B.y("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36353c;

    private b(int i10, int i11, int i12) {
        this.f36351a = i10;
        this.f36352b = i11;
        this.f36353c = i12;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        String strE = K6.b.e(str.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(B.r(TextUtils.split(strE, f36346d)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    private static b b(B b10) {
        byte b11;
        int i10;
        int i11;
        String str;
        int iHashCode;
        String str2 = (String) C.c(Y.e(f36350h, b10), "outside");
        int iHashCode2 = str2.hashCode();
        int i12 = 2;
        byte b12 = 0;
        int i13 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b11 = 0;
                } else {
                    b11 = -1;
                }
            } else if (str2.equals("outside")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
        } else if (str2.equals("before")) {
            b11 = 2;
        } else {
            b11 = -1;
        }
        if (b11 != 0) {
            i10 = b11 != 1 ? 1 : -2;
        } else {
            i10 = 2;
        }
        Y.e eVarE = Y.e(f36347e, b10);
        if (!eVarE.isEmpty()) {
            String str3 = (String) eVarE.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i13 = 0;
            }
            return new b(i13, 0, i10);
        }
        Y.e eVarE2 = Y.e(f36349g, b10);
        Y.e eVarE3 = Y.e(f36348f, b10);
        if (eVarE2.isEmpty() && eVarE3.isEmpty()) {
            return new b(-1, 0, i10);
        }
        String str4 = (String) C.c(eVarE2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals("open")) {
                i11 = 2;
            }
            str = (String) C.c(eVarE3, "circle");
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b12 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b12 = 1;
                } else {
                    b12 = -1;
                }
            } else if (str.equals("circle")) {
                b12 = 2;
            } else {
                b12 = -1;
            }
            if (b12 != 0) {
                if (b12 != 1) {
                    i12 = 1;
                } else {
                    i12 = 3;
                }
            }
            return new b(i12, i11, i10);
        }
        str4.equals("filled");
        i11 = 1;
        str = (String) C.c(eVarE3, "circle");
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b12 = -1;
                } else {
                    b12 = -1;
                }
            } else if (str.equals("sesame")) {
                b12 = 1;
            } else {
                b12 = -1;
            }
        } else if (str.equals("circle")) {
            b12 = 2;
        } else {
            b12 = -1;
        }
        if (b12 != 0) {
            if (b12 != 1) {
                i12 = 1;
            } else {
                i12 = 3;
            }
        }
        return new b(i12, i11, i10);
    }
}
