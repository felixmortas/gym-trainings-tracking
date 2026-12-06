package p309x1;

import android.text.TextUtils;
import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.common.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2245f;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f38042c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f38043d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38044a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f38045b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f38042c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) AbstractC2240a.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrR1 = N.r1(str, "\\.");
        String str2 = strArrR1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrR1.length > 1) {
            cVar.w((String[]) N.a1(strArrR1, 1, strArrR1.length));
        }
    }

    private static boolean b(B b10) {
        int iF = b10.f();
        int iG = b10.g();
        byte[] bArrE = b10.e();
        if (iF + 2 > iG) {
            return false;
        }
        int i10 = iF + 1;
        if (bArrE[iF] != 47) {
            return false;
        }
        int i11 = iF + 2;
        if (bArrE[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iG) {
                b10.V(iG - b10.f());
                return true;
            }
            if (((char) bArrE[i11]) == '*' && ((char) bArrE[i12]) == '/') {
                i11 += 2;
                iG = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(B b10) {
        char cK = k(b10, b10.f());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        b10.V(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f38043d.matcher(K6.b.e(str));
        if (!matcher.matches()) {
            q.h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) AbstractC2240a.e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                cVar.t(3);
                break;
            case "em":
                cVar.t(2);
                break;
            case "px":
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.s(Float.parseFloat((String) AbstractC2240a.e(matcher.group(1))));
    }

    private static String f(B b10, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iF = b10.f();
        int iG = b10.g();
        while (iF < iG && !z10) {
            char c10 = (char) b10.e()[iF];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iF++;
                sb2.append(c10);
            }
        }
        b10.V(iF - b10.f());
        return sb2.toString();
    }

    static String g(B b10, StringBuilder sb2) {
        n(b10);
        if (b10.a() == 0) {
            return null;
        }
        String strF = f(b10, sb2);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) b10.H());
    }

    private static String h(B b10, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iF = b10.f();
            String strG = g(b10, sb2);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                b10.U(iF);
                z10 = true;
            } else {
                sb3.append(strG);
            }
        }
        return sb3.toString();
    }

    private static String i(B b10, StringBuilder sb2) {
        n(b10);
        if (b10.a() < 5 || !"::cue".equals(b10.E(5))) {
            return null;
        }
        int iF = b10.f();
        String strG = g(b10, sb2);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            b10.U(iF);
            return "";
        }
        String strL = "(".equals(strG) ? l(b10) : null;
        if (")".equals(g(b10, sb2))) {
            return strL;
        }
        return null;
    }

    private static void j(B b10, c cVar, StringBuilder sb2) {
        n(b10);
        String strF = f(b10, sb2);
        if (!"".equals(strF) && Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR.equals(g(b10, sb2))) {
            n(b10);
            String strH = h(b10, sb2);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iF = b10.f();
            String strG = g(b10, sb2);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    b10.U(iF);
                }
            }
            if (ViewProps.COLOR.equals(strF)) {
                cVar.q(AbstractC2245f.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(AbstractC2245f.b(strH));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    cVar.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        cVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z10 = false;
                }
                cVar.p(z10);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    cVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                cVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, cVar);
            }
        }
    }

    private static char k(B b10, int i10) {
        return (char) b10.e()[i10];
    }

    private static String l(B b10) {
        int iF = b10.f();
        int iG = b10.g();
        boolean z10 = false;
        while (iF < iG && !z10) {
            int i10 = iF + 1;
            z10 = ((char) b10.e()[iF]) == ')';
            iF = i10;
        }
        return b10.E((iF - 1) - b10.f()).trim();
    }

    static void m(B b10) {
        while (!TextUtils.isEmpty(b10.s())) {
        }
    }

    static void n(B b10) {
        while (true) {
            for (boolean z10 = true; b10.a() > 0 && z10; z10 = false) {
                if (!c(b10) && !b(b10)) {
                }
            }
            return;
        }
    }

    public List d(B b10) {
        this.f38045b.setLength(0);
        int iF = b10.f();
        m(b10);
        this.f38044a.S(b10.e(), b10.f());
        this.f38044a.U(iF);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f38044a, this.f38045b);
            if (strI == null || !"{".equals(g(this.f38044a, this.f38045b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iF2 = this.f38044a.f();
                String strG = g(this.f38044a, this.f38045b);
                boolean z11 = strG == null || "}".equals(strG);
                if (!z11) {
                    this.f38044a.U(iF2);
                    j(this.f38044a, cVar, this.f38045b);
                }
                str = strG;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}
