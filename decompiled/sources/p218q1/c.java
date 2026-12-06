package p218q1;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2244e;
import p191o0.B;
import p191o0.q;
import p205p1.k;
import p205p1.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B f34640h = new B();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A f34641i = new A();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f34642j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f34643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f34644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b[] f34645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f34646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f34647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f34648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C0612c f34649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f34650r;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f34651c = new Comparator() { // from class: q1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((c.a) obj2).f34653b, ((c.a) obj).f34653b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p178n0.a f34652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34653b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            n0.a.b bVarN = new n0.a.b().o(charSequence).p(alignment).h(f10, i10).i(i11).k(f11).l(i12).n(f12);
            if (z10) {
                bVarN.s(i13);
            }
            this.f34652a = bVarN.a();
            this.f34653b = i14;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final int[] f34654A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final boolean[] f34655B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final int[] f34656C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final int[] f34657D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final int[] f34658E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final int[] f34659F;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f34660v = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f34661w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f34662x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int[] f34663y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f34664z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34665a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f34666b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f34667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f34668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f34669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f34670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f34671g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f34672h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f34673i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f34674j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f34675k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f34676l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f34677m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f34678n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f34679o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f34680p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f34681q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f34682r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f34683s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f34684t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f34685u;

        static {
            int iH = h(0, 0, 0, 0);
            f34661w = iH;
            int iH2 = h(0, 0, 0, 3);
            f34662x = iH2;
            f34663y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f34664z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f34654A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f34655B = new boolean[]{false, false, false, true, true, true, false};
            f34656C = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            f34657D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f34658E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f34659F = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i10, int i11, int i12) {
            return h(i10, i11, i12, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        public static int h(int i10, int i11, int i12, int i13) {
            int i14;
            AbstractC2240a.c(i10, 0, 4);
            AbstractC2240a.c(i11, 0, 4);
            AbstractC2240a.c(i12, 0, 4);
            AbstractC2240a.c(i13, 0, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 != 3) {
                i14 = 255;
            } else {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void a(char c10) {
            if (c10 != '\n') {
                this.f34666b.append(c10);
                return;
            }
            this.f34665a.add(d());
            this.f34666b.clear();
            if (this.f34679o != -1) {
                this.f34679o = 0;
            }
            if (this.f34680p != -1) {
                this.f34680p = 0;
            }
            if (this.f34681q != -1) {
                this.f34681q = 0;
            }
            if (this.f34683s != -1) {
                this.f34683s = 0;
            }
            while (true) {
                if (this.f34665a.size() < this.f34674j && this.f34665a.size() < 15) {
                    this.f34685u = this.f34665a.size();
                    return;
                }
                this.f34665a.remove(0);
            }
        }

        public void b() {
            int length = this.f34666b.length();
            if (length > 0) {
                this.f34666b.delete(length - 1, length);
            }
        }

        public a c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.f34665a.size(); i10++) {
                spannableStringBuilder.append((CharSequence) this.f34665a.get(i10));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i11 = this.f34675k;
            int i12 = 2;
            if (i11 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i11 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f34675k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f34670f) {
                f10 = this.f34672h / 99.0f;
                f11 = this.f34671g / 99.0f;
            } else {
                f10 = this.f34672h / 209.0f;
                f11 = this.f34671g / 74.0f;
            }
            float f12 = (f10 * 0.9f) + 0.05f;
            float f13 = (f11 * 0.9f) + 0.05f;
            int i13 = this.f34673i;
            int i14 = i13 / 3 == 0 ? 0 : i13 / 3 == 1 ? 1 : 2;
            if (i13 % 3 == 0) {
                i12 = 0;
            } else if (i13 % 3 == 1) {
                i12 = 1;
            }
            return new a(spannableStringBuilder, alignment, f13, 0, i14, f12, i12, -3.4028235E38f, this.f34678n != f34661w, this.f34678n, this.f34669e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f34666b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f34679o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f34679o, length, 33);
                }
                if (this.f34680p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f34680p, length, 33);
                }
                if (this.f34681q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f34682r), this.f34681q, length, 33);
                }
                if (this.f34683s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f34684t), this.f34683s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f34665a.clear();
            this.f34666b.clear();
            this.f34679o = -1;
            this.f34680p = -1;
            this.f34681q = -1;
            this.f34683s = -1;
            this.f34685u = 0;
        }

        public void f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f34667c = true;
            this.f34668d = z10;
            this.f34669e = i10;
            this.f34670f = z11;
            this.f34671g = i11;
            this.f34672h = i12;
            this.f34673i = i14;
            int i17 = i13 + 1;
            if (this.f34674j != i17) {
                this.f34674j = i17;
                while (true) {
                    if (this.f34665a.size() < this.f34674j && this.f34665a.size() < 15) {
                        break;
                    } else {
                        this.f34665a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f34676l != i15) {
                this.f34676l = i15;
                int i18 = i15 - 1;
                q(f34656C[i18], f34662x, f34655B[i18], 0, f34664z[i18], f34654A[i18], f34663y[i18]);
            }
            if (i16 == 0 || this.f34677m == i16) {
                return;
            }
            this.f34677m = i16;
            int i19 = i16 - 1;
            m(0, 1, 1, false, false, f34658E[i19], f34657D[i19]);
            n(f34660v, f34659F[i19], f34661w);
        }

        public boolean i() {
            return this.f34667c;
        }

        public boolean j() {
            if (i()) {
                return this.f34665a.isEmpty() && this.f34666b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.f34668d;
        }

        public void l() {
            e();
            this.f34667c = false;
            this.f34668d = false;
            this.f34669e = 4;
            this.f34670f = false;
            this.f34671g = 0;
            this.f34672h = 0;
            this.f34673i = 0;
            this.f34674j = 15;
            this.f34675k = 0;
            this.f34676l = 0;
            this.f34677m = 0;
            int i10 = f34661w;
            this.f34678n = i10;
            this.f34682r = f34660v;
            this.f34684t = i10;
        }

        public void m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f34679o != -1) {
                if (!z10) {
                    this.f34666b.setSpan(new StyleSpan(2), this.f34679o, this.f34666b.length(), 33);
                    this.f34679o = -1;
                }
            } else if (z10) {
                this.f34679o = this.f34666b.length();
            }
            if (this.f34680p == -1) {
                if (z11) {
                    this.f34680p = this.f34666b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f34666b.setSpan(new UnderlineSpan(), this.f34680p, this.f34666b.length(), 33);
                this.f34680p = -1;
            }
        }

        public void n(int i10, int i11, int i12) {
            if (this.f34681q != -1 && this.f34682r != i10) {
                this.f34666b.setSpan(new ForegroundColorSpan(this.f34682r), this.f34681q, this.f34666b.length(), 33);
            }
            if (i10 != f34660v) {
                this.f34681q = this.f34666b.length();
                this.f34682r = i10;
            }
            if (this.f34683s != -1 && this.f34684t != i11) {
                this.f34666b.setSpan(new BackgroundColorSpan(this.f34684t), this.f34683s, this.f34666b.length(), 33);
            }
            if (i11 != f34661w) {
                this.f34683s = this.f34666b.length();
                this.f34684t = i11;
            }
        }

        public void o(int i10, int i11) {
            if (this.f34685u != i10) {
                a('\n');
            }
            this.f34685u = i10;
        }

        public void p(boolean z10) {
            this.f34668d = z10;
        }

        public void q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f34678n = i10;
            this.f34675k = i15;
        }
    }

    /* JADX INFO: renamed from: q1.c$c, reason: collision with other inner class name */
    private static final class C0612c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f34686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f34688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f34689d = 0;

        public C0612c(int i10, int i11) {
            this.f34686a = i10;
            this.f34687b = i11;
            this.f34688c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, List list) {
        this.f34644l = i10 == -1 ? 1 : i10;
        this.f34643k = list != null && AbstractC2244e.h(list);
        this.f34645m = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f34645m[i11] = new b();
        }
        this.f34646n = this.f34645m[0];
    }

    private void A(int i10) {
        if (i10 == 160) {
            this.f34646n.a((char) 13252);
            return;
        }
        q.h("Cea708Decoder", "Invalid G3 character: " + i10);
        this.f34646n.a('_');
    }

    private void B() {
        this.f34646n.m(this.f34641i.h(4), this.f34641i.h(2), this.f34641i.h(2), this.f34641i.g(), this.f34641i.g(), this.f34641i.h(3), this.f34641i.h(3));
    }

    private void C() {
        int iH = b.h(this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2));
        int iH2 = b.h(this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2));
        this.f34641i.r(2);
        this.f34646n.n(iH, iH2, b.g(this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2)));
    }

    private void D() {
        this.f34641i.r(4);
        int iH = this.f34641i.h(4);
        this.f34641i.r(2);
        this.f34646n.o(iH, this.f34641i.h(6));
    }

    private void E() {
        int iH = b.h(this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2));
        int iH2 = this.f34641i.h(2);
        int iG = b.g(this.f34641i.h(2), this.f34641i.h(2), this.f34641i.h(2));
        if (this.f34641i.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f34641i.g();
        int iH3 = this.f34641i.h(2);
        int iH4 = this.f34641i.h(2);
        int iH5 = this.f34641i.h(2);
        this.f34641i.r(8);
        this.f34646n.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void F() {
        C0612c c0612c = this.f34649q;
        if (c0612c.f34689d != (c0612c.f34687b * 2) - 1) {
            q.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f34649q.f34687b * 2) - 1) + ", but current index is " + this.f34649q.f34689d + " (sequence number " + this.f34649q.f34686a + ");");
        }
        A a10 = this.f34641i;
        C0612c c0612c2 = this.f34649q;
        a10.o(c0612c2.f34688c, c0612c2.f34689d);
        boolean z10 = false;
        while (this.f34641i.b() > 0) {
            int iH = this.f34641i.h(3);
            int iH2 = this.f34641i.h(5);
            if (iH == 7) {
                this.f34641i.r(2);
                iH = this.f34641i.h(6);
                if (iH < 7) {
                    q.h("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH == 0) {
                    break;
                }
                q.h("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                break;
            }
            if (iH != this.f34644l) {
                this.f34641i.s(iH2);
            } else {
                int iE = this.f34641i.e() + (iH2 * 8);
                while (this.f34641i.e() < iE) {
                    int iH3 = this.f34641i.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f34641i.h(8);
                        if (iH4 <= 31) {
                            u(iH4);
                        } else {
                            if (iH4 <= 127) {
                                z(iH4);
                            } else if (iH4 <= 159) {
                                v(iH4);
                            } else if (iH4 <= 255) {
                                A(iH4);
                            } else {
                                q.h("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z10 = true;
                        }
                    } else if (iH3 <= 31) {
                        s(iH3);
                    } else {
                        if (iH3 <= 127) {
                            x(iH3);
                        } else if (iH3 <= 159) {
                            t(iH3);
                        } else if (iH3 <= 255) {
                            y(iH3);
                        } else {
                            q.h("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f34647o = r();
        }
    }

    private void G() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f34645m[i10].l();
        }
    }

    private void q() {
        if (this.f34649q == null) {
            return;
        }
        F();
        this.f34649q = null;
    }

    private List r() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f34645m[i10].j() && this.f34645m[i10].k() && (aVarC = this.f34645m[i10].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f34651c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f34652a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f34647o = r();
                return;
            }
            if (i10 == 8) {
                this.f34646n.b();
                return;
            }
            switch (i10) {
                case 12:
                    G();
                    break;
                case 13:
                    this.f34646n.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        q.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i10);
                        this.f34641i.r(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        q.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i10);
                        this.f34641i.r(16);
                    } else {
                        q.h("Cea708Decoder", "Invalid C0 command: " + i10);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void t(int i10) {
        int i11 = 1;
        switch (i10) {
            case CipherStorageKeystoreAesGcm.IV.TAG_LENGTH /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 - 128;
                if (this.f34650r != i12) {
                    this.f34650r = i12;
                    this.f34646n = this.f34645m[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f34641i.g()) {
                        this.f34645m[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f34641i.g()) {
                        this.f34645m[8 - i13].p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f34641i.g()) {
                        this.f34645m[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f34641i.g()) {
                        b bVar = this.f34645m[8 - i14];
                        bVar.p(!bVar.k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f34641i.g()) {
                        this.f34645m[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f34641i.r(8);
                break;
            case 142:
                break;
            case 143:
                G();
                break;
            case 144:
                if (this.f34646n.i()) {
                    B();
                } else {
                    this.f34641i.r(16);
                }
                break;
            case 145:
                if (this.f34646n.i()) {
                    C();
                } else {
                    this.f34641i.r(24);
                }
                break;
            case 146:
                if (this.f34646n.i()) {
                    D();
                } else {
                    this.f34641i.r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                q.h("Cea708Decoder", "Invalid C1 command: " + i10);
                break;
            case 151:
                if (this.f34646n.i()) {
                    E();
                } else {
                    this.f34641i.r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i15 = i10 - 152;
                w(i15);
                if (this.f34650r != i15) {
                    this.f34650r = i15;
                    this.f34646n = this.f34645m[i15];
                }
                break;
        }
    }

    private void u(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f34641i.r(8);
        } else if (i10 <= 23) {
            this.f34641i.r(16);
        } else if (i10 <= 31) {
            this.f34641i.r(24);
        }
    }

    private void v(int i10) {
        if (i10 <= 135) {
            this.f34641i.r(32);
            return;
        }
        if (i10 <= 143) {
            this.f34641i.r(40);
        } else if (i10 <= 159) {
            this.f34641i.r(2);
            this.f34641i.r(this.f34641i.h(6) * 8);
        }
    }

    private void w(int i10) {
        b bVar = this.f34645m[i10];
        this.f34641i.r(2);
        boolean zG = this.f34641i.g();
        this.f34641i.r(2);
        int iH = this.f34641i.h(3);
        boolean zG2 = this.f34641i.g();
        int iH2 = this.f34641i.h(7);
        int iH3 = this.f34641i.h(8);
        int iH4 = this.f34641i.h(4);
        int iH5 = this.f34641i.h(4);
        this.f34641i.r(2);
        this.f34641i.r(6);
        this.f34641i.r(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f34641i.h(3), this.f34641i.h(3));
    }

    private void x(int i10) {
        if (i10 == 127) {
            this.f34646n.a((char) 9835);
        } else {
            this.f34646n.a((char) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
        }
    }

    private void y(int i10) {
        this.f34646n.a((char) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
    }

    private void z(int i10) {
        if (i10 == 32) {
            this.f34646n.a(' ');
            return;
        }
        if (i10 == 33) {
            this.f34646n.a((char) 160);
            return;
        }
        if (i10 == 37) {
            this.f34646n.a((char) 8230);
            return;
        }
        if (i10 == 42) {
            this.f34646n.a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f34646n.a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f34646n.a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f34646n.a((char) 8482);
            return;
        }
        if (i10 == 58) {
            this.f34646n.a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f34646n.a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f34646n.a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f34646n.a((char) 9608);
                break;
            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                this.f34646n.a((char) 8216);
                break;
            case 50:
                this.f34646n.a((char) 8217);
                break;
            case 51:
                this.f34646n.a((char) 8220);
                break;
            case 52:
                this.f34646n.a((char) 8221);
                break;
            case 53:
                this.f34646n.a((char) 8226);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f34646n.a((char) 8539);
                        break;
                    case 119:
                        this.f34646n.a((char) 8540);
                        break;
                    case 120:
                        this.f34646n.a((char) 8541);
                        break;
                    case 121:
                        this.f34646n.a((char) 8542);
                        break;
                    case 122:
                        this.f34646n.a((char) 9474);
                        break;
                    case 123:
                        this.f34646n.a((char) 9488);
                        break;
                    case 124:
                        this.f34646n.a((char) 9492);
                        break;
                    case 125:
                        this.f34646n.a((char) 9472);
                        break;
                    case 126:
                        this.f34646n.a((char) 9496);
                        break;
                    case 127:
                        this.f34646n.a((char) 9484);
                        break;
                    default:
                        q.h("Cea708Decoder", "Invalid G2 character: " + i10);
                        break;
                }
                break;
        }
    }

    @Override // p218q1.e, p205p1.l
    public /* bridge */ /* synthetic */ void b(long j10) {
        super.b(j10);
    }

    @Override // p218q1.e, p269u0.d
    public void flush() {
        super.flush();
        this.f34647o = null;
        this.f34648p = null;
        this.f34650r = 0;
        this.f34646n = this.f34645m[0];
        G();
        this.f34649q = null;
    }

    @Override // p218q1.e
    protected k g() {
        List list = this.f34647o;
        this.f34648p = list;
        return new f((List) AbstractC2240a.e(list));
    }

    @Override // p218q1.e
    protected void h(p pVar) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(pVar.f36089d);
        this.f34640h.S(byteBuffer.array(), byteBuffer.limit());
        while (this.f34640h.a() >= 3) {
            int iH = this.f34640h.H();
            int i10 = iH & 3;
            boolean z10 = (iH & 4) == 4;
            byte bH = (byte) this.f34640h.H();
            byte bH2 = (byte) this.f34640h.H();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        q();
                        int i11 = (bH & 192) >> 6;
                        int i12 = this.f34642j;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            G();
                            q.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f34642j + " current=" + i11);
                        }
                        this.f34642j = i11;
                        int i13 = bH & 63;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        C0612c c0612c = new C0612c(i11, i13);
                        this.f34649q = c0612c;
                        byte[] bArr = c0612c.f34688c;
                        int i14 = c0612c.f34689d;
                        c0612c.f34689d = i14 + 1;
                        bArr[i14] = bH2;
                    } else {
                        AbstractC2240a.a(i10 == 2);
                        C0612c c0612c2 = this.f34649q;
                        if (c0612c2 == null) {
                            q.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0612c2.f34688c;
                            int i15 = c0612c2.f34689d;
                            int i16 = i15 + 1;
                            c0612c2.f34689d = i16;
                            bArr2[i15] = bH;
                            c0612c2.f34689d = i15 + 2;
                            bArr2[i16] = bH2;
                        }
                    }
                    C0612c c0612c3 = this.f34649q;
                    if (c0612c3.f34689d == (c0612c3.f34687b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // p218q1.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ p f() {
        return super.f();
    }

    @Override // p218q1.e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ p205p1.q a() {
        return super.a();
    }

    @Override // p218q1.e
    protected boolean m() {
        return this.f34647o != this.f34648p;
    }

    @Override // p218q1.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void d(p pVar) {
        super.d(pVar);
    }

    @Override // p218q1.e, p269u0.d
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
