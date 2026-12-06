package p152l0;

import java.util.Arrays;
import p191o0.N;

/* JADX INFO: renamed from: l0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2203j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2203j f31314h = new b().d(1).c(2).e(3).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2203j f31315i = new b().d(1).c(1).e(2).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f31316j = N.I0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f31317k = N.I0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f31318l = N.I0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f31319m = N.I0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f31320n = N.I0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f31321o = N.I0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f31325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31328g;

    /* JADX INFO: renamed from: l0.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f31331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f31332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f31334f;

        public C2203j a() {
            return new C2203j(this.f31329a, this.f31330b, this.f31331c, this.f31332d, this.f31333e, this.f31334f);
        }

        public b b(int i10) {
            this.f31334f = i10;
            return this;
        }

        public b c(int i10) {
            this.f31330b = i10;
            return this;
        }

        public b d(int i10) {
            this.f31329a = i10;
            return this;
        }

        public b e(int i10) {
            this.f31331c = i10;
            return this;
        }

        public b f(byte[] bArr) {
            this.f31332d = bArr;
            return this;
        }

        public b g(int i10) {
            this.f31333e = i10;
            return this;
        }

        public b() {
            this.f31329a = -1;
            this.f31330b = -1;
            this.f31331c = -1;
            this.f31333e = -1;
            this.f31334f = -1;
        }

        private b(C2203j c2203j) {
            this.f31329a = c2203j.f31322a;
            this.f31330b = c2203j.f31323b;
            this.f31331c = c2203j.f31324c;
            this.f31332d = c2203j.f31325d;
            this.f31333e = c2203j.f31326e;
            this.f31334f = c2203j.f31327f;
        }
    }

    private static String b(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Chroma";
    }

    private static String c(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i10;
    }

    private static String d(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i10;
    }

    private static String e(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i10;
    }

    public static boolean h(C2203j c2203j) {
        if (c2203j == null) {
            return true;
        }
        int i10 = c2203j.f31322a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = c2203j.f31323b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = c2203j.f31324c;
        if ((i12 != -1 && i12 != 3) || c2203j.f31325d != null) {
            return false;
        }
        int i13 = c2203j.f31327f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = c2203j.f31326e;
        return i14 == -1 || i14 == 8;
    }

    public static int j(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int k(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String l(int i10) {
        if (i10 == -1) {
            return "NA";
        }
        return i10 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2203j.class == obj.getClass()) {
            C2203j c2203j = (C2203j) obj;
            if (this.f31322a == c2203j.f31322a && this.f31323b == c2203j.f31323b && this.f31324c == c2203j.f31324c && Arrays.equals(this.f31325d, c2203j.f31325d) && this.f31326e == c2203j.f31326e && this.f31327f == c2203j.f31327f) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return (this.f31326e == -1 || this.f31327f == -1) ? false : true;
    }

    public boolean g() {
        return (this.f31322a == -1 || this.f31323b == -1 || this.f31324c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f31328g == 0) {
            this.f31328g = ((((((((((527 + this.f31322a) * 31) + this.f31323b) * 31) + this.f31324c) * 31) + Arrays.hashCode(this.f31325d)) * 31) + this.f31326e) * 31) + this.f31327f;
        }
        return this.f31328g;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String strH = g() ? N.H("%s/%s/%s", d(this.f31322a), c(this.f31323b), e(this.f31324c)) : "NA/NA/NA";
        if (f()) {
            str = this.f31326e + "/" + this.f31327f;
        } else {
            str = "NA/NA";
        }
        return strH + "/" + str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(d(this.f31322a));
        sb2.append(", ");
        sb2.append(c(this.f31323b));
        sb2.append(", ");
        sb2.append(e(this.f31324c));
        sb2.append(", ");
        sb2.append(this.f31325d != null);
        sb2.append(", ");
        sb2.append(l(this.f31326e));
        sb2.append(", ");
        sb2.append(b(this.f31327f));
        sb2.append(")");
        return sb2.toString();
    }

    private C2203j(int i10, int i11, int i12, byte[] bArr, int i13, int i14) {
        this.f31322a = i10;
        this.f31323b = i11;
        this.f31324c = i12;
        this.f31325d = bArr;
        this.f31326e = i13;
        this.f31327f = i14;
    }
}
