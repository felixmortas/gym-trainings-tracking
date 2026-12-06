package p218q1;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.react.uimanager.ReactStage;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.q;
import p205p1.k;
import p205p1.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f34612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f34613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f34614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f34615l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f34618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f34619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f34620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f34621r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f34622s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f34623t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f34624u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f34625v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f34627x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f34628y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f34610z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[] f34603A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int[] f34604B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int[] f34605C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, ReactStage.ON_ATTACH_TO_INSTANCE, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f34606D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f34607E = {193, RCHTTPStatusCodes.CREATED, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int[] f34608F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final boolean[] f34609G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final B f34611h = new B();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayList f34616m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C0610a f34617n = new C0610a(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f34626w = 0;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    private static final class C0610a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34629a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f34630b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f34631c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f34632d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f34633e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f34634f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f34635g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f34636h;

        /* JADX INFO: renamed from: q1.a$a$a, reason: collision with other inner class name */
        private static class C0611a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f34637a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f34638b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f34639c;

            public C0611a(int i10, boolean z10, int i11) {
                this.f34637a = i10;
                this.f34638b = z10;
                this.f34639c = i11;
            }
        }

        public C0610a(int i10, int i11) {
            j(i10);
            this.f34636h = i11;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f34631c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f34629a.size()) {
                C0611a c0611a = (C0611a) this.f34629a.get(i14);
                boolean z11 = c0611a.f34638b;
                int i16 = c0611a.f34637a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.f34604B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0611a.f34639c;
                i14++;
                if (i17 != (i14 < this.f34629a.size() ? ((C0611a) this.f34629a.get(i14)).f34639c : length)) {
                    if (i10 != -1 && !z11) {
                        q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void e(char c10) {
            if (this.f34631c.length() < 32) {
                this.f34631c.append(c10);
            }
        }

        public void f() {
            int length = this.f34631c.length();
            if (length > 0) {
                this.f34631c.delete(length - 1, length);
                for (int size = this.f34629a.size() - 1; size >= 0; size--) {
                    C0611a c0611a = (C0611a) this.f34629a.get(size);
                    int i10 = c0611a.f34639c;
                    if (i10 != length) {
                        return;
                    }
                    c0611a.f34639c = i10 - 1;
                }
            }
        }

        public p178n0.a g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f34630b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f34630b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f34633e + this.f34634f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f34635g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f34635g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f34632d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f34635g == 1) {
                i14 -= this.f34636h - 1;
            }
            return new n0.a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i14, 1).k(f10).l(i10).a();
        }

        public boolean i() {
            return this.f34629a.isEmpty() && this.f34630b.isEmpty() && this.f34631c.length() == 0;
        }

        public void j(int i10) {
            this.f34635g = i10;
            this.f34629a.clear();
            this.f34630b.clear();
            this.f34631c.setLength(0);
            this.f34632d = 15;
            this.f34633e = 0;
            this.f34634f = 0;
        }

        public void k() {
            this.f34630b.add(h());
            this.f34631c.setLength(0);
            this.f34629a.clear();
            int iMin = Math.min(this.f34636h, this.f34632d);
            while (this.f34630b.size() >= iMin) {
                this.f34630b.remove(0);
            }
        }

        public void l(int i10) {
            this.f34635g = i10;
        }

        public void m(int i10) {
            this.f34636h = i10;
        }

        public void p(int i10, boolean z10) {
            this.f34629a.add(new C0611a(i10, z10, this.f34631c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            AbstractC2240a.a(j10 >= 16000);
            this.f34615l = j10 * 1000;
        } else {
            this.f34615l = -9223372036854775807L;
        }
        this.f34612i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f34614k = 0;
            this.f34613j = 0;
        } else if (i10 == 2) {
            this.f34614k = 1;
            this.f34613j = 0;
        } else if (i10 == 3) {
            this.f34614k = 0;
            this.f34613j = 1;
        } else if (i10 != 4) {
            q.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f34614k = 0;
            this.f34613j = 0;
        } else {
            this.f34614k = 1;
            this.f34613j = 1;
        }
        O(0);
        N();
        this.f34627x = true;
        this.f34628y = -9223372036854775807L;
    }

    private void A(byte b10, byte b11) {
        int i10 = f34610z[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f34617n.f34632d) {
            if (this.f34620q != 1 && !this.f34617n.i()) {
                C0610a c0610a = new C0610a(this.f34620q, this.f34621r);
                this.f34617n = c0610a;
                this.f34616m.add(c0610a);
            }
            this.f34617n.f34632d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f34617n.p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f34617n.f34633e = f34603A[i11];
        }
    }

    private static boolean B(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean C(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean D(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean E(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean F(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean G(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean H(boolean z10, byte b10, byte b11) {
        if (!z10 || !G(b10)) {
            this.f34623t = false;
        } else {
            if (this.f34623t && this.f34624u == b10 && this.f34625v == b11) {
                this.f34623t = false;
                return true;
            }
            this.f34623t = true;
            this.f34624u = b10;
            this.f34625v = b11;
        }
        return false;
    }

    private static boolean I(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean J(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean K(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean L(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void M(byte b10, byte b11) {
        if (L(b10)) {
            this.f34627x = false;
            return;
        }
        if (I(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f34627x = false;
                                break;
                        }
                        return;
                }
            }
            this.f34627x = true;
        }
    }

    private void N() {
        this.f34617n.j(this.f34620q);
        this.f34616m.clear();
        this.f34616m.add(this.f34617n);
    }

    private void O(int i10) {
        int i11 = this.f34620q;
        if (i11 == i10) {
            return;
        }
        this.f34620q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f34616m.size(); i12++) {
                ((C0610a) this.f34616m.get(i12)).l(i10);
            }
            return;
        }
        N();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f34618o = Collections.EMPTY_LIST;
        }
    }

    private void P(int i10) {
        this.f34621r = i10;
        this.f34617n.m(i10);
    }

    private boolean Q() {
        return (this.f34615l == -9223372036854775807L || this.f34628y == -9223372036854775807L || l() - this.f34628y < this.f34615l) ? false : true;
    }

    private boolean R(byte b10) {
        if (B(b10)) {
            this.f34626w = s(b10);
        }
        return this.f34626w == this.f34614k;
    }

    private static char r(byte b10) {
        return (char) f34605C[(b10 & 127) - 32];
    }

    private static int s(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List t() {
        int size = this.f34616m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            p178n0.a aVarG = ((C0610a) this.f34616m.get(i10)).g(androidx.customview.widget.a.INVALID_ID);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f32349i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            p178n0.a aVar = (p178n0.a) arrayList.get(i11);
            if (aVar != null) {
                if (aVar.f32349i != iMin) {
                    aVar = (p178n0.a) AbstractC2240a.e(((C0610a) this.f34616m.get(i11)).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char u(byte b10) {
        return (char) f34607E[b10 & 31];
    }

    private static char v(byte b10) {
        return (char) f34608F[b10 & 31];
    }

    private static char w(byte b10, byte b11) {
        return (b10 & 1) == 0 ? u(b11) : v(b11);
    }

    private static char x(byte b10) {
        return (char) f34606D[b10 & 15];
    }

    private void y(byte b10) {
        this.f34617n.e(' ');
        this.f34617n.p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    private void z(byte b10) {
        if (b10 == 32) {
            O(2);
            return;
        }
        if (b10 == 41) {
            O(3);
            return;
        }
        switch (b10) {
            case 37:
                O(1);
                P(2);
                break;
            case 38:
                O(1);
                P(3);
                break;
            case 39:
                O(1);
                P(4);
                break;
            default:
                int i10 = this.f34620q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f34618o = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    N();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f34617n.i()) {
                                    this.f34617n.k();
                                    break;
                                }
                                break;
                            case 46:
                                N();
                                break;
                            case 47:
                                this.f34618o = t();
                                N();
                                break;
                        }
                    } else {
                        this.f34617n.f();
                        break;
                    }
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
        this.f34618o = null;
        this.f34619p = null;
        O(0);
        P(4);
        N();
        this.f34622s = false;
        this.f34623t = false;
        this.f34624u = (byte) 0;
        this.f34625v = (byte) 0;
        this.f34626w = 0;
        this.f34627x = true;
        this.f34628y = -9223372036854775807L;
    }

    @Override // p218q1.e
    protected k g() {
        List list = this.f34618o;
        this.f34619p = list;
        return new f((List) AbstractC2240a.e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // p218q1.e
    protected void h(p pVar) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(pVar.f36089d);
        this.f34611h.S(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iA = this.f34611h.a();
            int i10 = this.f34612i;
            if (iA < i10) {
                break;
            }
            int iH = i10 == 2 ? -4 : this.f34611h.H();
            int iH2 = this.f34611h.H();
            int iH3 = this.f34611h.H();
            if ((iH & 2) == 0 && (iH & 1) == this.f34613j) {
                byte b10 = (byte) (iH2 & 127);
                byte b11 = (byte) (iH3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f34622s;
                    if ((iH & 4) == 4) {
                        boolean[] zArr = f34609G;
                        if (zArr[iH2] && zArr[iH3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f34622s = z10;
                    if (!H(z10, b10, b11)) {
                        if (this.f34622s) {
                            M(b10, b11);
                            if (this.f34627x && R(b10)) {
                                if (!B(b10)) {
                                    this.f34617n.e(r(b10));
                                    if ((b11 & 224) != 0) {
                                        this.f34617n.e(r(b11));
                                    }
                                } else if (J(b10, b11)) {
                                    this.f34617n.e(x(b11));
                                } else if (C(b10, b11)) {
                                    this.f34617n.f();
                                    this.f34617n.e(w(b10, b11));
                                } else if (D(b10, b11)) {
                                    y(b11);
                                } else if (F(b10, b11)) {
                                    A(b10, b11);
                                } else if (K(b10, b11)) {
                                    this.f34617n.f34634f = b11 - 32;
                                } else if (E(b10, b11)) {
                                    z(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            N();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f34620q;
            if (i11 == 1 || i11 == 3) {
                this.f34618o = t();
                this.f34628y = l();
            }
        }
    }

    @Override // p218q1.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ p f() {
        return super.f();
    }

    @Override // p218q1.e, p269u0.d, D0.c
    /* JADX INFO: renamed from: j */
    public p205p1.q a() {
        p205p1.q qVarK;
        p205p1.q qVarA = super.a();
        if (qVarA != null) {
            return qVarA;
        }
        if (!Q() || (qVarK = k()) == null) {
            return null;
        }
        this.f34618o = Collections.EMPTY_LIST;
        this.f34628y = -9223372036854775807L;
        qVarK.r(l(), g(), Long.MAX_VALUE);
        return qVarK;
    }

    @Override // p218q1.e
    protected boolean m() {
        return this.f34618o != this.f34619p;
    }

    @Override // p218q1.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void d(p pVar) {
        super.d(pVar);
    }

    @Override // p218q1.e, p269u0.d
    public void release() {
    }
}
