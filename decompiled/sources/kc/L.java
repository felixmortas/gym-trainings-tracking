package kc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class L implements InterfaceC2178z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f30884a = C2163j.f30970c.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30885b;

    private final void e(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iG = g(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= a0.a().length || (b10 = a0.a()[cCharAt]) == 0) {
                int i12 = iG + 1;
                this.f30884a[iG] = cCharAt;
                i11 = i12;
            } else if (b10 == 1) {
                String str2 = a0.b()[cCharAt];
                kotlin.jvm.internal.q.d(str2);
                int iG2 = g(iG, str2.length());
                str2.getChars(0, str2.length(), this.f30884a, iG2);
                i11 = iG2 + str2.length();
                this.f30885b = i11;
            } else {
                char[] cArr = this.f30884a;
                cArr[iG] = '\\';
                cArr[iG + 1] = (char) b10;
                i11 = iG + 2;
                this.f30885b = i11;
            }
            i10++;
        }
        int iG3 = g(i11, 1);
        this.f30884a[iG3] = '\"';
        this.f30885b = iG3 + 1;
    }

    private final void f(int i10) {
        g(this.f30885b, i10);
    }

    private final int g(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f30884a;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, Ob.k.d(i12, i10 * 2));
            kotlin.jvm.internal.q.f(cArrCopyOf, "copyOf(...)");
            this.f30884a = cArrCopyOf;
        }
        return i10;
    }

    @Override // kc.InterfaceC2178z
    public void a(char c10) {
        f(1);
        char[] cArr = this.f30884a;
        int i10 = this.f30885b;
        this.f30885b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // kc.InterfaceC2178z
    public void b(String text) {
        kotlin.jvm.internal.q.g(text, "text");
        f(text.length() + 2);
        char[] cArr = this.f30884a;
        int i10 = this.f30885b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < a0.a().length && a0.a()[c10] != 0) {
                e(i13 - i11, i13, text);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f30885b = i12 + 1;
    }

    @Override // kc.InterfaceC2178z
    public void c(long j10) {
        d(String.valueOf(j10));
    }

    @Override // kc.InterfaceC2178z
    public void d(String text) {
        kotlin.jvm.internal.q.g(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        f(length);
        text.getChars(0, text.length(), this.f30884a, this.f30885b);
        this.f30885b += length;
    }

    public void h() {
        C2163j.f30970c.c(this.f30884a);
    }

    public String toString() {
        return new String(this.f30884a, 0, this.f30885b);
    }
}
