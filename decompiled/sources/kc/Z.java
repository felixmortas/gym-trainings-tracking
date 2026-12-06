package kc;

import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public final class Z extends AbstractC2154a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f30939e;

    public Z(String source) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f30939e = source;
    }

    @Override // kc.AbstractC2154a
    public String E(String keyToMatch, boolean z10) {
        kotlin.jvm.internal.q.g(keyToMatch, "keyToMatch");
        int i10 = this.f30940a;
        try {
            if (j() == 6 && kotlin.jvm.internal.q.b(G(z10), keyToMatch)) {
                t();
                if (j() == 5) {
                    return G(z10);
                }
            }
            return null;
        } finally {
            this.f30940a = i10;
            t();
        }
    }

    @Override // kc.AbstractC2154a
    public int H(int i10) {
        if (i10 < C().length()) {
            return i10;
        }
        return -1;
    }

    @Override // kc.AbstractC2154a
    public int J() {
        char cCharAt;
        int i10 = this.f30940a;
        if (i10 == -1) {
            return i10;
        }
        while (i10 < C().length() && ((cCharAt = C().charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.f30940a = i10;
        return i10;
    }

    @Override // kc.AbstractC2154a
    public boolean M() {
        int iJ = J();
        if (iJ == C().length() || iJ == -1 || C().charAt(iJ) != ',') {
            return false;
        }
        this.f30940a++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kc.AbstractC2154a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public String C() {
        return this.f30939e;
    }

    @Override // kc.AbstractC2154a
    public boolean e() {
        int i10 = this.f30940a;
        if (i10 == -1) {
            return false;
        }
        while (i10 < C().length()) {
            char cCharAt = C().charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f30940a = i10;
                return D(cCharAt);
            }
            i10++;
        }
        this.f30940a = i10;
        return false;
    }

    @Override // kc.AbstractC2154a
    public String i() {
        l('\"');
        int i10 = this.f30940a;
        int iY = Rb.m.Y(C(), '\"', i10, false, 4, null);
        if (iY == -1) {
            q();
            y((byte) 1, false);
            throw new C2330h();
        }
        for (int i11 = i10; i11 < iY; i11++) {
            if (C().charAt(i11) == '\\') {
                return p(C(), this.f30940a, i11);
            }
        }
        this.f30940a = iY + 1;
        String strSubstring = C().substring(i10, iY);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // kc.AbstractC2154a
    public byte j() {
        byte bA;
        String strC = C();
        do {
            int i10 = this.f30940a;
            if (i10 == -1 || i10 >= strC.length()) {
                return (byte) 10;
            }
            int i11 = this.f30940a;
            this.f30940a = i11 + 1;
            bA = AbstractC2155b.a(strC.charAt(i11));
        } while (bA == 3);
        return bA;
    }

    @Override // kc.AbstractC2154a
    public void l(char c10) {
        if (this.f30940a == -1) {
            P(c10);
        }
        String strC = C();
        while (this.f30940a < strC.length()) {
            int i10 = this.f30940a;
            this.f30940a = i10 + 1;
            char cCharAt = strC.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c10) {
                    return;
                } else {
                    P(c10);
                }
            }
        }
        this.f30940a = -1;
        P(c10);
    }
}
