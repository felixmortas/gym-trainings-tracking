package Rb;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w extends v {

    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ char[] f6561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6562b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z10) {
            super(2);
            this.f6561a = cArr;
            this.f6562b = z10;
        }

        public final p293vb.q a(CharSequence $receiver, int i10) {
            kotlin.jvm.internal.q.g($receiver, "$this$$receiver");
            int iA0 = w.a0($receiver, this.f6561a, i10, this.f6562b);
            if (iA0 < 0) {
                return null;
            }
            return p293vb.w.a(Integer.valueOf(iA0), 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f6563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6564b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, boolean z10) {
            super(2);
            this.f6563a = list;
            this.f6564b = z10;
        }

        public final p293vb.q a(CharSequence $receiver, int i10) {
            kotlin.jvm.internal.q.g($receiver, "$this$$receiver");
            p293vb.q qVarS = w.S($receiver, this.f6563a, i10, this.f6564b, false);
            if (qVarS != null) {
                return p293vb.w.a(qVarS.c(), Integer.valueOf(((String) qVarS.d()).length()));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f6565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f6565a = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Ob.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            return w.G0(this.f6565a, it);
        }
    }

    public static final Qb.g A0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(delimiters, "delimiters");
        return Qb.j.r(o0(charSequence, delimiters, 0, z10, i10, 2, null), new c(charSequence));
    }

    public static /* synthetic */ Qb.g B0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return A0(charSequence, strArr, z10, i10);
    }

    public static final boolean C0(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC0866c.e(charSequence.charAt(0), c10, z10);
    }

    public static final boolean D0(CharSequence charSequence, CharSequence prefix, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? v.I((String) charSequence, (String) prefix, false, 2, null) : p0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    public static /* synthetic */ boolean E0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return C0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean F0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return D0(charSequence, charSequence2, z10);
    }

    public static final String G0(CharSequence charSequence, Ob.g range) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(range, "range");
        return charSequence.subSequence(range.b().intValue(), range.c().intValue() + 1).toString();
    }

    public static String H0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iY = Y(str, c10, 0, false, 6, null);
        if (iY == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iY + 1, str.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String I0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(delimiter, "delimiter");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iZ = Z(str, delimiter, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iZ + delimiter.length(), str.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String J0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return H0(str, c10, str2);
    }

    public static final boolean K(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return Y(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static /* synthetic */ String K0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return I0(str, str2, str3);
    }

    public static boolean L(CharSequence charSequence, CharSequence other, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(other, "other");
        if (other instanceof String) {
            return Z(charSequence, (String) other, 0, z10, 2, null) >= 0;
        }
        return X(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    public static String L0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iE0 = e0(str, c10, 0, false, 6, null);
        if (iE0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iE0 + 1, str.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ boolean M(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return K(charSequence, c10, z10);
    }

    public static /* synthetic */ String M0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return L0(str, c10, str2);
    }

    public static /* synthetic */ boolean N(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return L(charSequence, charSequence2, z10);
    }

    public static final String N0(String str, char c10, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iY = Y(str, c10, 0, false, 6, null);
        if (iY == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iY);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean O(CharSequence charSequence, char c10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC0866c.e(charSequence.charAt(T(charSequence)), c10, z10);
    }

    public static final String O0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(delimiter, "delimiter");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iZ = Z(str, delimiter, 0, false, 6, null);
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iZ);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean P(CharSequence charSequence, CharSequence suffix, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? v.w((String) charSequence, (String) suffix, false, 2, null) : p0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    public static /* synthetic */ String P0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return N0(str, c10, str2);
    }

    public static /* synthetic */ boolean Q(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return O(charSequence, c10, z10);
    }

    public static /* synthetic */ String Q0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return O0(str, str2, str3);
    }

    public static /* synthetic */ boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return P(charSequence, charSequence2, z10);
    }

    public static final String R0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(delimiter, "delimiter");
        kotlin.jvm.internal.q.g(missingDelimiterValue, "missingDelimiterValue");
        int iF0 = f0(str, delimiter, 0, false, 6, null);
        if (iF0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iF0);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p293vb.q S(CharSequence charSequence, Collection collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) AbstractC2399p.t0(collection);
            int iZ = !z11 ? Z(charSequence, str, i10, false, 4, null) : f0(charSequence, str, i10, false, 4, null);
            if (iZ < 0) {
                return null;
            }
            return p293vb.w.a(Integer.valueOf(iZ), str);
        }
        CharSequence charSequence3 = charSequence;
        Ob.e gVar = !z11 ? new Ob.g(Ob.k.d(i10, 0), charSequence3.length()) : Ob.k.m(Ob.k.g(i10, T(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iE = gVar.e();
            int iF = gVar.f();
            int iG = gVar.g();
            if ((iG > 0 && iE <= iF) || (iG < 0 && iF <= iE)) {
                int i11 = iE;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (v.z(str2, 0, (String) charSequence3, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return p293vb.w.a(Integer.valueOf(i11), str3);
                    }
                    if (i11 != iF) {
                        i11 += iG;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iE2 = gVar.e();
            int iF2 = gVar.f();
            int iG2 = gVar.g();
            if ((iG2 > 0 && iE2 <= iF2) || (iG2 < 0 && iF2 <= iE2)) {
                int i12 = iE2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (p0(str4, 0, charSequence2, i12, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return p293vb.w.a(Integer.valueOf(i12), str5);
                    }
                    if (i12 != iF2) {
                        i12 += iG2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return R0(str, str2, str3);
    }

    public static int T(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static Boolean T0(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (kotlin.jvm.internal.q.b(str, com.amazon.a.a.o.b.af)) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.q.b(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final int U(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? a0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static CharSequence U0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zC = AbstractC0865b.c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final int V(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? X(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    private static final int W(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        Ob.e gVar = !z11 ? new Ob.g(Ob.k.d(i10, 0), Ob.k.g(i11, charSequence.length())) : Ob.k.m(Ob.k.g(i10, T(charSequence)), Ob.k.d(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iE = gVar.e();
            int iF = gVar.f();
            int iG = gVar.g();
            if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
                return -1;
            }
            int i12 = iE;
            while (true) {
                boolean z12 = z10;
                if (v.z((String) charSequence2, 0, (String) charSequence, i12, charSequence2.length(), z12)) {
                    return i12;
                }
                if (i12 == iF) {
                    return -1;
                }
                i12 += iG;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iE2 = gVar.e();
            int iF2 = gVar.f();
            int iG2 = gVar.g();
            if ((iG2 <= 0 || iE2 > iF2) && (iG2 >= 0 || iF2 > iE2)) {
                return -1;
            }
            int i13 = iE2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (p0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iF2) {
                    return -1;
                }
                i13 += iG2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int X(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return W(charSequence, charSequence2, i10, i11, z10, z11);
    }

    public static /* synthetic */ int Y(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return U(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return V(charSequence, str, i10, z10);
    }

    public static final int a0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC2392i.b0(chars), i10);
        }
        int iD = Ob.k.d(i10, 0);
        int iT = T(charSequence);
        if (iD > iT) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iD);
            for (char c10 : chars) {
                if (AbstractC0866c.e(c10, cCharAt, z10)) {
                    return iD;
                }
            }
            if (iD == iT) {
                return -1;
            }
            iD++;
        }
    }

    public static boolean b0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!AbstractC0865b.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int c0(CharSequence charSequence, char c10, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? g0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int d0(CharSequence charSequence, String string, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? W(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    public static /* synthetic */ int e0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = T(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return c0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = T(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return d0(charSequence, str, i10, z10);
    }

    public static final int g0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC2392i.b0(chars), i10);
        }
        for (int iG = Ob.k.g(i10, T(charSequence)); -1 < iG; iG--) {
            char cCharAt = charSequence.charAt(iG);
            for (char c10 : chars) {
                if (AbstractC0866c.e(c10, cCharAt, z10)) {
                    return iG;
                }
            }
        }
        return -1;
    }

    public static final Qb.g h0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return B0(charSequence, new String[]{"\r\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r"}, false, 0, 6, null);
    }

    public static final List i0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        return Qb.j.v(h0(charSequence));
    }

    public static final CharSequence j0(CharSequence charSequence, int i10, char c10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String k0(String str, int i10, char c10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return j0(str, i10, c10).toString();
    }

    private static final Qb.g l0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        u0(i11);
        return new C0868e(charSequence, i10, i11, new a(cArr, z10));
    }

    private static final Qb.g m0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        u0(i11);
        return new C0868e(charSequence, i10, i11, new b(AbstractC2392i.d(strArr), z10));
    }

    static /* synthetic */ Qb.g n0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return l0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ Qb.g o0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m0(charSequence, strArr, i10, z10, i11);
    }

    public static final boolean p0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!AbstractC0866c.e(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String q0(String str, CharSequence prefix) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        if (!F0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String r0(String str, CharSequence suffix) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        if (!R(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String s0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(delimiter, "delimiter");
        return t0(str, delimiter, delimiter);
    }

    public static final String t0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !F0(str, prefix, false, 2, null) || !R(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void u0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List v0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return x0(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableG = Qb.j.g(n0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(iterableG, 10));
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            arrayList.add(G0(charSequence, (Ob.g) it.next()));
        }
        return arrayList;
    }

    public static final List w0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        kotlin.jvm.internal.q.g(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return x0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableG = Qb.j.g(o0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(iterableG, 10));
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            arrayList.add(G0(charSequence, (Ob.g) it.next()));
        }
        return arrayList;
    }

    private static final List x0(CharSequence charSequence, String str, boolean z10, int i10) {
        u0(i10);
        int length = 0;
        int iV = V(charSequence, str, 0, z10);
        if (iV == -1 || i10 == 1) {
            return AbstractC2399p.e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? Ob.k.g(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iV).toString());
            length = str.length() + iV;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iV = V(charSequence, str, length, z10);
        } while (iV != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List y0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return v0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List z0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return w0(charSequence, strArr, z10, i10);
    }
}
