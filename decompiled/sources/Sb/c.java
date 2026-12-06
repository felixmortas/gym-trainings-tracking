package Sb;

import Ob.g;
import Ob.k;
import Rb.m;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import p306wb.I;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j10, int i10) {
        return a.i((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j10) {
        return a.i((j10 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? j(k.k(j10, -4611686018427387903L, 4611686018427387903L)) : l(n(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j10) {
        return a.i(j10 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j10) {
        return (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? j(o(j10)) : l(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j10) {
        return j10 * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long o(long j10) {
        return j10 / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(String str, boolean z10) {
        boolean z11;
        int i10;
        char cCharAt;
        char cCharAt2;
        int i11;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        a.C0152a c0152a = a.f7295b;
        long jB = c0152a.b();
        char cCharAt3 = str.charAt(0);
        int length2 = (cCharAt3 == '+' || cCharAt3 == '-') ? 1 : 0;
        boolean z12 = length2 > 0;
        boolean z13 = z12 && m.E0(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c10 = ':';
        char c11 = '0';
        String str2 = "null cannot be cast to non-null type java.lang.String";
        if (str.charAt(length2) == 'P') {
            int i12 = length2 + 1;
            if (i12 == length) {
                throw new IllegalArgumentException();
            }
            boolean z14 = false;
            d dVar = null;
            while (i12 < length) {
                if (str.charAt(i12) != 'T') {
                    int i13 = i12;
                    while (true) {
                        if (i13 >= str.length()) {
                            i11 = length;
                            break;
                        }
                        char cCharAt4 = str.charAt(i13);
                        if (c11 > cCharAt4 || cCharAt4 >= c10) {
                            i11 = length;
                            if (!m.M("+-.", cCharAt4, false, 2, null)) {
                                break;
                            }
                        } else {
                            i11 = length;
                        }
                        i13++;
                        length = i11;
                        c11 = '0';
                        c10 = ':';
                    }
                    q.e(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i12, i13);
                    q.f(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i12 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    i12 = length3 + 1;
                    d dVarD = f.d(cCharAt5, z14);
                    if (dVar != null && dVar.compareTo(dVarD) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iY = m.Y(strSubstring, com.amazon.a.a.o.c.a.b.f17916a, 0, false, 6, null);
                    if (dVarD != d.SECONDS || iY <= 0) {
                        jB = a.F(jB, t(q(strSubstring), dVarD));
                    } else {
                        q.e(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iY);
                        q.f(strSubstring2, "substring(...)");
                        long jF = a.F(jB, t(q(strSubstring2), dVarD));
                        q.e(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iY);
                        q.f(strSubstring3, "substring(...)");
                        jB = a.F(jF, r(Double.parseDouble(strSubstring3), dVarD));
                    }
                    dVar = dVarD;
                    length = i11;
                    c11 = '0';
                    c10 = ':';
                } else {
                    if (z14 || (i12 = i12 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z14 = true;
                }
            }
        } else {
            if (z10) {
                throw new IllegalArgumentException();
            }
            int iMax = Math.max(length - length2, 8);
            char c12 = '0';
            if (m.z(str, length2, "Infinity", 0, iMax, true)) {
                jB = c0152a.a();
            } else {
                boolean z15 = !z12;
                if (z12 && str.charAt(length2) == '(' && m.Y0(str) == ')') {
                    length2++;
                    int i14 = length - 1;
                    if (length2 == i14) {
                        throw new IllegalArgumentException("No components");
                    }
                    i10 = i14;
                    z11 = true;
                } else {
                    z11 = z15;
                    i10 = length;
                }
                boolean z16 = false;
                d dVarE = null;
                while (length2 < i10) {
                    if (z16 && z11) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i15 = length2;
                    while (i15 < str.length() && ((c12 <= (cCharAt2 = str.charAt(i15)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i15++;
                    }
                    q.e(str, str2);
                    String strSubstring4 = str.substring(length2, i15);
                    q.f(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i16 = length4;
                    while (i16 < str.length() && 'a' <= (cCharAt = str.charAt(i16)) && cCharAt < '{') {
                        i16++;
                    }
                    q.e(str, str2);
                    String strSubstring5 = str.substring(length4, i16);
                    q.f(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    dVarE = f.e(strSubstring5);
                    if (dVarE != null && dVarE.compareTo(dVarE) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iY2 = m.Y(strSubstring4, com.amazon.a.a.o.c.a.b.f17916a, 0, false, 6, null);
                    if (iY2 > 0) {
                        q.e(strSubstring4, str2);
                        String strSubstring6 = strSubstring4.substring(0, iY2);
                        q.f(strSubstring6, "substring(...)");
                        String str3 = str2;
                        long jF2 = a.F(jB, t(Long.parseLong(strSubstring6), dVarE));
                        q.e(strSubstring4, str3);
                        String strSubstring7 = strSubstring4.substring(iY2);
                        q.f(strSubstring7, "substring(...)");
                        boolean z17 = z11;
                        jB = a.F(jF2, r(Double.parseDouble(strSubstring7), dVarE));
                        if (length2 < i10) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                        z11 = z17;
                        str2 = str3;
                    } else {
                        jB = a.F(jB, t(Long.parseLong(strSubstring4), dVarE));
                        z11 = z11;
                    }
                    z16 = true;
                    c12 = '0';
                }
            }
        }
        return z13 ? a.K(jB) : jB;
    }

    private static final long q(String str) {
        int length = str.length();
        int i10 = (length <= 0 || !m.M("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i10 > 16) {
            Iterable gVar = new g(i10, m.T(str));
            if (!(gVar instanceof Collection) || !((Collection) gVar).isEmpty()) {
                Iterator it = gVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        char cCharAt = str.charAt(((I) it).b());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return m.I(str, "+", false, 2, null) ? Long.parseLong(m.V0(str, 1)) : Long.parseLong(str);
    }

    public static final long r(double d10, d unit) {
        q.g(unit, "unit");
        double dA = e.a(d10, unit, d.NANOSECONDS);
        if (Double.isNaN(dA)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jE = Lb.a.e(dA);
        return (-4611686018426999999L > jE || jE >= 4611686018427000000L) ? k(Lb.a.e(e.a(d10, unit, d.MILLISECONDS))) : l(jE);
    }

    public static final long s(int i10, d unit) {
        q.g(unit, "unit");
        return unit.compareTo(d.SECONDS) <= 0 ? l(e.c(i10, unit, d.NANOSECONDS)) : t(i10, unit);
    }

    public static final long t(long j10, d unit) {
        q.g(unit, "unit");
        d dVar = d.NANOSECONDS;
        long jC = e.c(4611686018426999999L, dVar, unit);
        return ((-jC) > j10 || j10 > jC) ? j(k.k(e.b(j10, unit, d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : l(e.c(j10, unit, dVar));
    }
}
