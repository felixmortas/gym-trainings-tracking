package Rb;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class D {
    public static final byte a(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.x xVarB = b(str);
        if (xVarB != null) {
            return xVarB.g();
        }
        u.k(str);
        throw new C2330h();
    }

    public static final p293vb.x b(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return c(str, 10);
    }

    public static final p293vb.x c(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.z zVarF = f(str, i10);
        if (zVarF == null) {
            return null;
        }
        int iG = zVarF.g();
        if (Integer.compare(iG ^ androidx.customview.widget.a.INVALID_ID, p293vb.z.b(SetSpanOperation.SPAN_MAX_PRIORITY) ^ androidx.customview.widget.a.INVALID_ID) > 0) {
            return null;
        }
        return p293vb.x.a(p293vb.x.b((byte) iG));
    }

    public static final int d(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.z zVarE = e(str);
        if (zVarE != null) {
            return zVarE.g();
        }
        u.k(str);
        throw new C2330h();
    }

    public static final p293vb.z e(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return f(str, 10);
    }

    public static final p293vb.z f(String str, int i10) {
        int i11;
        kotlin.jvm.internal.q.g(str, "<this>");
        AbstractC0865b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.q.i(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iB = p293vb.z.b(i10);
        int iA = 119304647;
        while (i11 < length) {
            int iB2 = AbstractC0865b.b(str.charAt(i11), i10);
            if (iB2 < 0) {
                return null;
            }
            if (Integer.compare(i12 ^ androidx.customview.widget.a.INVALID_ID, iA ^ androidx.customview.widget.a.INVALID_ID) > 0) {
                if (iA == 119304647) {
                    iA = C.a(-1, iB);
                    if (Integer.compare(i12 ^ androidx.customview.widget.a.INVALID_ID, iA ^ androidx.customview.widget.a.INVALID_ID) > 0) {
                    }
                }
                return null;
            }
            int iB3 = p293vb.z.b(i12 * iB);
            int iB4 = p293vb.z.b(p293vb.z.b(iB2) + iB3);
            if (Integer.compare(iB4 ^ androidx.customview.widget.a.INVALID_ID, iB3 ^ androidx.customview.widget.a.INVALID_ID) < 0) {
                return null;
            }
            i11++;
            i12 = iB4;
        }
        return p293vb.z.a(i12);
    }

    public static final long g(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.B bH = h(str);
        if (bH != null) {
            return bH.g();
        }
        u.k(str);
        throw new C2330h();
    }

    public static final p293vb.B h(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return i(str, 10);
    }

    public static final p293vb.B i(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        AbstractC0865b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (kotlin.jvm.internal.q.i(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jB = p293vb.B.b(i10);
        long j10 = 0;
        long jA = 512409557603043100L;
        while (i11 < length) {
            int iB = AbstractC0865b.b(str.charAt(i11), i10);
            if (iB < 0) {
                return null;
            }
            if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = A.a(-1L, jB);
                    if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jB2 = p293vb.B.b(j10 * jB);
            long jB3 = p293vb.B.b(p293vb.B.b(((long) p293vb.z.b(iB)) & 4294967295L) + jB2);
            if (Long.compare(jB3 ^ Long.MIN_VALUE, jB2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            j10 = jB3;
        }
        return p293vb.B.a(j10);
    }

    public static final short j(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.E eK = k(str);
        if (eK != null) {
            return eK.g();
        }
        u.k(str);
        throw new C2330h();
    }

    public static final p293vb.E k(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return l(str, 10);
    }

    public static final p293vb.E l(String str, int i10) {
        kotlin.jvm.internal.q.g(str, "<this>");
        p293vb.z zVarF = f(str, i10);
        if (zVarF == null) {
            return null;
        }
        int iG = zVarF.g();
        if (Integer.compare(iG ^ androidx.customview.widget.a.INVALID_ID, p293vb.z.b(65535) ^ androidx.customview.widget.a.INVALID_ID) > 0) {
            return null;
        }
        return p293vb.E.a(p293vb.E.b((short) iG));
    }
}
