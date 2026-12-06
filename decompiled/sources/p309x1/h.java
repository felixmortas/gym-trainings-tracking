package p309x1;

import com.revenuecat.purchases.common.Constants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p152l0.C;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f38092a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(B b10) {
        String strS;
        while (true) {
            String strS2 = b10.s();
            if (strS2 == null) {
                return null;
            }
            if (f38092a.matcher(strS2).matches()) {
                do {
                    strS = b10.s();
                    if (strS == null) {
                        break;
                    }
                } while (!strS.isEmpty());
            } else {
                Matcher matcher = e.f38066a.matcher(strS2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(B b10) {
        String strS = b10.s();
        return strS != null && strS.startsWith("WEBVTT");
    }

    public static float c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrS1 = N.s1(str, "\\.");
        long j10 = 0;
        for (String str2 : N.r1(strArrS1[0], Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrS1.length == 2) {
            j11 += Long.parseLong(strArrS1[1]);
        }
        return j11 * 1000;
    }

    public static void e(B b10) throws C {
        int iF = b10.f();
        if (b(b10)) {
            return;
        }
        b10.U(iF);
        throw C.a("Expected WEBVTT. Got " + b10.s(), null);
    }
}
