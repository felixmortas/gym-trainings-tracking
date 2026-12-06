package Rb;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Comparator;
import kotlin.jvm.internal.N;
import p306wb.AbstractC2386c;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v extends u {
    public static String A(CharSequence charSequence, int i10) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + com.amazon.a.a.o.c.a.b.f17916a).toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append(charSequence);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.d(string);
        return string;
    }

    public static final String B(String str, char c10, char c11, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            kotlin.jvm.internal.q.f(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (AbstractC0866c.e(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static final String C(String str, String oldValue, String newValue, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(oldValue, "oldValue");
        kotlin.jvm.internal.q.g(newValue, "newValue");
        int i10 = 0;
        int iV = w.V(str, oldValue, 0, z10);
        if (iV < 0) {
            return str;
        }
        int length = oldValue.length();
        int iD = Ob.k.d(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iV);
            sb2.append(newValue);
            i10 = iV + length;
            if (iV >= str.length()) {
                break;
            }
            iV = w.V(str, oldValue, iV + iD, z10);
        } while (iV > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String D(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return B(str, c10, c11, z10);
    }

    public static /* synthetic */ String E(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return C(str, str2, str3, z10);
    }

    public static boolean F(String str, String prefix, int i10, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix, i10) : z(str, i10, prefix, 0, prefix.length(), z10);
    }

    public static boolean G(String str, String prefix, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : z(str, 0, prefix, 0, prefix.length(), z10);
    }

    public static /* synthetic */ boolean H(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return F(str, str2, i10, z10);
    }

    public static /* synthetic */ boolean I(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return G(str, str2, z10);
    }

    public static String p(char[] cArr) {
        kotlin.jvm.internal.q.g(cArr, "<this>");
        return new String(cArr);
    }

    public static String q(char[] cArr, int i10, int i11) {
        kotlin.jvm.internal.q.g(cArr, "<this>");
        AbstractC2386c.f37500a.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static String r(byte[] bArr) {
        kotlin.jvm.internal.q.g(bArr, "<this>");
        return new String(bArr, C0867d.f6524b);
    }

    public static final String s(byte[] bArr, int i10, int i11, boolean z10) {
        kotlin.jvm.internal.q.g(bArr, "<this>");
        AbstractC2386c.f37500a.a(i10, i11, bArr.length);
        if (!z10) {
            return new String(bArr, i10, i11 - i10, C0867d.f6524b);
        }
        CharsetDecoder charsetDecoderNewDecoder = C0867d.f6524b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String t(byte[] bArr, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return s(bArr, i10, i11, z10);
    }

    public static byte[] u(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        byte[] bytes = str.getBytes(C0867d.f6524b);
        kotlin.jvm.internal.q.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static boolean v(String str, String suffix, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : z(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return v(str, str2, z10);
    }

    public static boolean x(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator y(N n10) {
        kotlin.jvm.internal.q.g(n10, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.q.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    public static boolean z(String str, int i10, String other, int i11, int i12, boolean z10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }
}
