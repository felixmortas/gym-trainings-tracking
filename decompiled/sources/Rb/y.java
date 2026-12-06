package Rb;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y extends x {
    public static String V0(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(Ob.k.g(i10, str.length()));
            kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static String W0(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (i10 >= 0) {
            return a1(str, Ob.k.d(str.length() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char X0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char Y0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(w.T(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char Z0(CharSequence charSequence) {
        kotlin.jvm.internal.q.g(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static String a1(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, Ob.k.g(i10, str.length()));
            kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static String b1(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        if (i10 >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - Ob.k.g(i10, length));
            kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
