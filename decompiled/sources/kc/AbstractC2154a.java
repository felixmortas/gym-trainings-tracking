package kc;

import java.util.ArrayList;
import p293vb.C2330h;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: kc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2154a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30940a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f30942c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f30941b = new H();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StringBuilder f30943d = new StringBuilder();

    private final int B(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        x(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new C2330h();
    }

    private final String L() {
        String str = this.f30942c;
        kotlin.jvm.internal.q.d(str);
        this.f30942c = null;
        return str;
    }

    public static /* synthetic */ boolean O(AbstractC2154a abstractC2154a, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return abstractC2154a.N(z10);
    }

    private final boolean Q() {
        return C().charAt(this.f30940a - 1) != '\"';
    }

    private final int a(int i10) {
        int iH = H(i10);
        if (iH == -1) {
            x(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new C2330h();
        }
        int i11 = iH + 1;
        char cCharAt = C().charAt(iH);
        if (cCharAt == 'u') {
            return c(C(), i11);
        }
        char cB = AbstractC2155b.b(cCharAt);
        if (cB != 0) {
            this.f30943d.append(cB);
            return i11;
        }
        x(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    private final int b(int i10, int i11) {
        d(i10, i11);
        return a(i11 + 1);
    }

    private final int c(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f30943d.append((char) ((B(charSequence, i10) << 12) + (B(charSequence, i10 + 1) << 8) + (B(charSequence, i10 + 2) << 4) + B(charSequence, i10 + 3)));
            return i11;
        }
        this.f30940a = i10;
        u();
        if (this.f30940a + 4 < charSequence.length()) {
            return c(charSequence, this.f30940a);
        }
        x(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new C2330h();
    }

    private final boolean f(int i10) {
        int iH = H(i10);
        if (iH >= C().length() || iH == -1) {
            x(this, "EOF", 0, null, 6, null);
            throw new C2330h();
        }
        int i11 = iH + 1;
        int iCharAt = C().charAt(iH) | ' ';
        if (iCharAt == 102) {
            h("alse", i11);
            return false;
        }
        if (iCharAt == 116) {
            h("rue", i11);
            return true;
        }
        x(this, "Expected valid boolean literal prefix, but had '" + q() + '\'', 0, null, 6, null);
        throw new C2330h();
    }

    private final void h(String str, int i10) {
        if (C().length() - i10 < str.length()) {
            x(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new C2330h();
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (C().charAt(i10 + i11) | ' ')) {
                x(this, "Expected valid boolean literal prefix, but had '" + q() + '\'', 0, null, 6, null);
                throw new C2330h();
            }
        }
        this.f30940a = i10 + str.length();
    }

    private static final double n(long j10, boolean z10) {
        if (!z10) {
            return Math.pow(10.0d, -j10);
        }
        if (z10) {
            return Math.pow(10.0d, j10);
        }
        throw new p293vb.o();
    }

    private final String s(int i10, int i11) {
        d(i10, i11);
        String string = this.f30943d.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        this.f30943d.setLength(0);
        return string;
    }

    public static /* synthetic */ Void x(AbstractC2154a abstractC2154a, String str, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i11 & 2) != 0) {
            i10 = abstractC2154a.f30940a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return abstractC2154a.w(str, i10, str2);
    }

    public static /* synthetic */ Void z(AbstractC2154a abstractC2154a, byte b10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return abstractC2154a.y(b10, z10);
    }

    public final void A(String key) {
        kotlin.jvm.internal.q.g(key, "key");
        w("Encountered an unknown key '" + key + '\'', Rb.m.f0(K(0, this.f30940a), key, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new C2330h();
    }

    protected abstract CharSequence C();

    protected final boolean D(char c10) {
        return !(c10 == '}' || c10 == ']' || c10 == ':' || c10 == ',');
    }

    public abstract String E(String str, boolean z10);

    public final byte F() {
        CharSequence charSequenceC = C();
        int i10 = this.f30940a;
        while (true) {
            int iH = H(i10);
            if (iH == -1) {
                this.f30940a = iH;
                return (byte) 10;
            }
            char cCharAt = charSequenceC.charAt(iH);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f30940a = iH;
                return AbstractC2155b.a(cCharAt);
            }
            i10 = iH + 1;
        }
    }

    public final String G(boolean z10) {
        String strO;
        byte bF = F();
        if (z10) {
            if (bF != 1 && bF != 0) {
                return null;
            }
            strO = q();
        } else {
            if (bF != 1) {
                return null;
            }
            strO = o();
        }
        this.f30942c = strO;
        return strO;
    }

    public abstract int H(int i10);

    public final void I(boolean z10) {
        ArrayList arrayList = new ArrayList();
        byte bF = F();
        if (bF != 8 && bF != 6) {
            q();
            return;
        }
        while (true) {
            byte bF2 = F();
            if (bF2 != 1) {
                if (bF2 == 8 || bF2 == 6) {
                    arrayList.add(Byte.valueOf(bF2));
                } else if (bF2 == 9) {
                    if (((Number) AbstractC2399p.m0(arrayList)).byteValue() != 8) {
                        throw F.f(this.f30940a, "found ] instead of } at path: " + this.f30941b, C());
                    }
                    AbstractC2399p.G(arrayList);
                } else if (bF2 == 7) {
                    if (((Number) AbstractC2399p.m0(arrayList)).byteValue() != 6) {
                        throw F.f(this.f30940a, "found } instead of ] at path: " + this.f30941b, C());
                    }
                    AbstractC2399p.G(arrayList);
                } else if (bF2 == 10) {
                    x(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new C2330h();
                }
                j();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z10) {
                q();
            } else {
                i();
            }
        }
    }

    public abstract int J();

    public String K(int i10, int i11) {
        return C().subSequence(i10, i11).toString();
    }

    public abstract boolean M();

    public final boolean N(boolean z10) {
        int iH = H(J());
        int length = C().length() - iH;
        if (length < 4 || iH == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != C().charAt(iH + i10)) {
                return false;
            }
        }
        if (length > 4 && AbstractC2155b.a(C().charAt(iH + 4)) == 0) {
            return false;
        }
        if (!z10) {
            return true;
        }
        this.f30940a = iH + 4;
        return true;
    }

    protected final void P(char c10) {
        int i10 = this.f30940a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f30940a = i10 - 1;
                String strQ = q();
                this.f30940a = i10;
                if (kotlin.jvm.internal.q.b(strQ, "null")) {
                    w("Expected string literal but 'null' literal was found", this.f30940a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new C2330h();
                }
            } catch (Throwable th) {
                this.f30940a = i10;
                throw th;
            }
        }
        z(this, AbstractC2155b.a(c10), false, 2, null);
        throw new C2330h();
    }

    protected void d(int i10, int i11) {
        this.f30943d.append(C(), i10, i11);
    }

    public abstract boolean e();

    public final boolean g() {
        boolean z10;
        int iJ = J();
        if (iJ == C().length()) {
            x(this, "EOF", 0, null, 6, null);
            throw new C2330h();
        }
        if (C().charAt(iJ) == '\"') {
            iJ++;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zF = f(iJ);
        if (!z10) {
            return zF;
        }
        if (this.f30940a == C().length()) {
            x(this, "EOF", 0, null, 6, null);
            throw new C2330h();
        }
        if (C().charAt(this.f30940a) == '\"') {
            this.f30940a++;
            return zF;
        }
        x(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new C2330h();
    }

    public abstract String i();

    public abstract byte j();

    public final byte k(byte b10) {
        byte bJ = j();
        if (bJ == b10) {
            return bJ;
        }
        z(this, b10, false, 2, null);
        throw new C2330h();
    }

    public abstract void l(char c10);

    public final long m() {
        boolean z10;
        boolean z11;
        int iH = H(J());
        if (iH >= C().length() || iH == -1) {
            x(this, "EOF", 0, null, 6, null);
            throw new C2330h();
        }
        if (C().charAt(iH) == '\"') {
            iH++;
            if (iH == C().length()) {
                x(this, "EOF", 0, null, 6, null);
                throw new C2330h();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iH;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        loop0: while (true) {
            z11 = false;
            while (true) {
                if (i10 == C().length()) {
                    break loop0;
                }
                char cCharAt = C().charAt(i10);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z12) {
                    if (i10 == iH) {
                        x(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new C2330h();
                    }
                    i10++;
                    z12 = true;
                } else if (cCharAt != '-' || !z12) {
                    if (cCharAt != '+' || !z12) {
                        if (cCharAt != '-') {
                            if (AbstractC2155b.a(cCharAt) != 0) {
                                break loop0;
                            }
                            i10++;
                            int i11 = cCharAt - '0';
                            if (i11 < 0 || i11 >= 10) {
                                x(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new C2330h();
                            }
                            if (z12) {
                                j11 = (j11 * ((long) 10)) + ((long) i11);
                            } else {
                                j10 = (j10 * ((long) 10)) - ((long) i11);
                                if (j10 > 0) {
                                    x(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new C2330h();
                                }
                            }
                        } else {
                            if (i10 != iH) {
                                x(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new C2330h();
                            }
                            i10++;
                            z13 = true;
                        }
                    } else {
                        if (i10 == iH) {
                            x(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new C2330h();
                        }
                        i10++;
                    }
                }
                z11 = true;
            }
            if (i10 == iH) {
                x(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new C2330h();
            }
            i10++;
        }
        boolean z14 = i10 != iH;
        if (iH == i10 || (z13 && iH == i10 - 1)) {
            x(this, "Expected numeric literal", 0, null, 6, null);
            throw new C2330h();
        }
        if (z10) {
            if (!z14) {
                x(this, "EOF", 0, null, 6, null);
                throw new C2330h();
            }
            if (C().charAt(i10) != '\"') {
                x(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new C2330h();
            }
            i10++;
        }
        this.f30940a = i10;
        if (z12) {
            double dN = j10 * n(j11, z11);
            if (dN > 9.223372036854776E18d || dN < -9.223372036854776E18d) {
                x(this, "Numeric value overflow", 0, null, 6, null);
                throw new C2330h();
            }
            if (Math.floor(dN) != dN) {
                x(this, "Can't convert " + dN + " to Long", 0, null, 6, null);
                throw new C2330h();
            }
            j10 = (long) dN;
        }
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        x(this, "Numeric value overflow", 0, null, 6, null);
        throw new C2330h();
    }

    public final String o() {
        return this.f30942c != null ? L() : i();
    }

    protected final String p(CharSequence source, int i10, int i11) {
        kotlin.jvm.internal.q.g(source, "source");
        char cCharAt = source.charAt(i11);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iH = H(b(i10, i11));
                if (iH == -1) {
                    x(this, "Unexpected EOF", iH, null, 4, null);
                    throw new C2330h();
                }
                z10 = true;
                i10 = iH;
                i11 = i10;
            } else {
                i11++;
                if (i11 >= source.length()) {
                    d(i10, i11);
                    int iH2 = H(i11);
                    if (iH2 == -1) {
                        x(this, "Unexpected EOF", iH2, null, 4, null);
                        throw new C2330h();
                    }
                    i10 = iH2;
                    i11 = i10;
                    z10 = true;
                } else {
                    continue;
                }
            }
            cCharAt = source.charAt(i11);
        }
        String strK = !z10 ? K(i10, i11) : s(i10, i11);
        this.f30940a = i11 + 1;
        return strK;
    }

    public final String q() {
        if (this.f30942c != null) {
            return L();
        }
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            x(this, "EOF", iJ, null, 4, null);
            throw new C2330h();
        }
        byte bA = AbstractC2155b.a(C().charAt(iJ));
        if (bA == 1) {
            return o();
        }
        if (bA != 0) {
            x(this, "Expected beginning of the string, but got " + C().charAt(iJ), 0, null, 6, null);
            throw new C2330h();
        }
        boolean z10 = false;
        while (AbstractC2155b.a(C().charAt(iJ)) == 0) {
            iJ++;
            if (iJ >= C().length()) {
                d(this.f30940a, iJ);
                int iH = H(iJ);
                if (iH == -1) {
                    this.f30940a = iJ;
                    return s(0, 0);
                }
                iJ = iH;
                z10 = true;
            }
        }
        String strK = !z10 ? K(this.f30940a, iJ) : s(this.f30940a, iJ);
        this.f30940a = iJ;
        return strK;
    }

    public final String r() {
        String strQ = q();
        if (!kotlin.jvm.internal.q.b(strQ, "null") || !Q()) {
            return strQ;
        }
        x(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new C2330h();
    }

    public final void t() {
        this.f30942c = null;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.f30940a + ')';
    }

    public final void v() {
        if (j() == 10) {
            return;
        }
        x(this, "Expected EOF after parsing, but had " + C().charAt(this.f30940a - 1) + " instead", 0, null, 6, null);
        throw new C2330h();
    }

    public final Void w(String message, int i10, String hint) {
        String str;
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw F.f(i10, message + " at path: " + this.f30941b.a() + str, C());
    }

    public final Void y(byte b10, boolean z10) {
        String strC = AbstractC2155b.c(b10);
        int i10 = z10 ? this.f30940a - 1 : this.f30940a;
        x(this, "Expected " + strC + ", but had '" + ((this.f30940a == C().length() || i10 < 0) ? "EOF" : String.valueOf(C().charAt(i10))) + "' instead", i10, null, 4, null);
        throw new C2330h();
    }

    public void u() {
    }
}
