package C1;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: C1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0709e implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1201a;

    public C0709e(Resources resources) {
        this.f1201a = (Resources) AbstractC2240a.e(resources);
    }

    private String b(C2212t c2212t) {
        int i10 = c2212t.f31396B;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.f1201a.getString(B.f1111q);
        }
        if (i10 == 2) {
            return this.f1201a.getString(B.f1120z);
        }
        if (i10 == 6 || i10 == 7) {
            return this.f1201a.getString(B.f1091B);
        }
        return i10 != 8 ? this.f1201a.getString(B.f1090A) : this.f1201a.getString(B.f1092C);
    }

    private String c(C2212t c2212t) {
        int i10 = c2212t.f31415i;
        return i10 == -1 ? "" : this.f1201a.getString(B.f1110p, Float.valueOf(i10 / 1000000.0f));
    }

    private String d(C2212t c2212t) {
        return TextUtils.isEmpty(c2212t.f31408b) ? "" : c2212t.f31408b;
    }

    private String e(C2212t c2212t) {
        String strJ = j(f(c2212t), h(c2212t));
        return TextUtils.isEmpty(strJ) ? d(c2212t) : strJ;
    }

    private String f(C2212t c2212t) {
        String str = c2212t.f31410d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = N.f33109a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeZ = N.Z();
        String displayName = localeForLanguageTag.getDisplayName(localeZ);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeZ) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(C2212t c2212t) {
        int i10 = c2212t.f31426t;
        int i11 = c2212t.f31427u;
        return (i10 == -1 || i11 == -1) ? "" : this.f1201a.getString(B.f1112r, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String h(C2212t c2212t) {
        String string = (c2212t.f31412f & 2) != 0 ? this.f1201a.getString(B.f1113s) : "";
        if ((c2212t.f31412f & 4) != 0) {
            string = j(string, this.f1201a.getString(B.f1116v));
        }
        if ((c2212t.f31412f & 8) != 0) {
            string = j(string, this.f1201a.getString(B.f1115u));
        }
        return (c2212t.f31412f & 1088) != 0 ? j(string, this.f1201a.getString(B.f1114t)) : string;
    }

    private static int i(C2212t c2212t) {
        int iK = p152l0.B.k(c2212t.f31420n);
        if (iK != -1) {
            return iK;
        }
        if (p152l0.B.n(c2212t.f31416j) != null) {
            return 2;
        }
        if (p152l0.B.c(c2212t.f31416j) != null) {
            return 1;
        }
        if (c2212t.f31426t == -1 && c2212t.f31427u == -1) {
            return (c2212t.f31396B == -1 && c2212t.f31397C == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f1201a.getString(B.f1109o, string, str);
            }
        }
        return string;
    }

    @Override // C1.E
    public String a(C2212t c2212t) {
        String strJ;
        int i10 = i(c2212t);
        if (i10 == 2) {
            strJ = j(h(c2212t), g(c2212t), c(c2212t));
        } else {
            strJ = i10 == 1 ? j(e(c2212t), b(c2212t), c(c2212t)) : e(c2212t);
        }
        if (strJ.length() != 0) {
            return strJ;
        }
        String str = c2212t.f31410d;
        return (str == null || str.trim().isEmpty()) ? this.f1201a.getString(B.f1093D) : this.f1201a.getString(B.f1094E, str);
    }
}
