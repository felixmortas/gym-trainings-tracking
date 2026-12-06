package p296w1;

import K6.d;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import java.nio.charset.Charset;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p191o0.q;
import p205p1.e;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f37427a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f37431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f37432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f37433g;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f37429c = 0;
            this.f37430d = -1;
            this.f37431e = "sans-serif";
            this.f37428b = false;
            this.f37432f = 0.85f;
            this.f37433g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f37429c = bArr[24];
        this.f37430d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f37431e = "Serif".equals(N.J(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f37433g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f37428b = z10;
        if (z10) {
            this.f37432f = N.o(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f37432f = 0.85f;
        }
    }

    private void d(B b10, SpannableStringBuilder spannableStringBuilder) {
        AbstractC2240a.a(b10.a() >= 12);
        int iN = b10.N();
        int iN2 = b10.N();
        b10.V(2);
        int iH = b10.H();
        b10.V(1);
        int iQ = b10.q();
        if (iN2 > spannableStringBuilder.length()) {
            q.h("Tx3gParser", "Truncating styl end (" + iN2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iN2 = spannableStringBuilder.length();
        }
        int i10 = iN2;
        if (iN < i10) {
            f(spannableStringBuilder, iH, this.f37429c, iN, i10, 0);
            e(spannableStringBuilder, iQ, this.f37430d, iN, i10, 0);
            return;
        }
        q.h("Tx3gParser", "Ignoring styl with start (" + iN + ") >= end (" + i10 + ").");
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & SetSpanOperation.SPAN_MAX_PRIORITY) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String h(B b10) {
        AbstractC2240a.a(b10.a() >= 2);
        int iN = b10.N();
        if (iN == 0) {
            return "";
        }
        int iF = b10.f();
        Charset charsetP = b10.P();
        int iF2 = iN - (b10.f() - iF);
        if (charsetP == null) {
            charsetP = d.f4284c;
        }
        return b10.F(iF2, charsetP);
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        this.f37427a.S(bArr, i11 + i10);
        this.f37427a.U(i10);
        String strH = h(this.f37427a);
        if (strH.isEmpty()) {
            interfaceC2247h.accept(new e(AbstractC1768x.w(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strH);
        f(spannableStringBuilder, this.f37429c, 0, 0, spannableStringBuilder.length(), 16711680);
        e(spannableStringBuilder, this.f37430d, -1, 0, spannableStringBuilder.length(), 16711680);
        g(spannableStringBuilder, this.f37431e, 0, spannableStringBuilder.length());
        float fO = this.f37432f;
        while (this.f37427a.a() >= 8) {
            int iF = this.f37427a.f();
            int iQ = this.f37427a.q();
            int iQ2 = this.f37427a.q();
            if (iQ2 == 1937013100) {
                AbstractC2240a.a(this.f37427a.a() >= 2);
                int iN = this.f37427a.N();
                for (int i12 = 0; i12 < iN; i12++) {
                    d(this.f37427a, spannableStringBuilder);
                }
            } else if (iQ2 == 1952608120 && this.f37428b) {
                AbstractC2240a.a(this.f37427a.a() >= 2);
                fO = N.o(this.f37427a.N() / this.f37433g, 0.0f, 0.95f);
            }
            this.f37427a.U(iF + iQ);
        }
        interfaceC2247h.accept(new e(AbstractC1768x.x(new n0.a.b().o(spannableStringBuilder).h(fO, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p205p1.s
    public int c() {
        return 2;
    }
}
