package p152l0;

import android.media.AudioAttributes;
import p191o0.N;

/* JADX INFO: renamed from: l0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2197d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2197d f31288g = new e().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f31289h = N.I0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f31290i = N.I0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f31291j = N.I0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f31292k = N.I0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f31293l = N.I0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0576d f31299f;

    /* JADX INFO: renamed from: l0.d$b */
    private static final class b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: l0.d$c */
    private static final class c {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: l0.d$d, reason: collision with other inner class name */
    public static final class C0576d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f31300a;

        private C0576d(C2197d c2197d) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c2197d.f31294a).setFlags(c2197d.f31295b).setUsage(c2197d.f31296c);
            int i10 = N.f33109a;
            if (i10 >= 29) {
                b.a(usage, c2197d.f31297d);
            }
            if (i10 >= 32) {
                c.a(usage, c2197d.f31298e);
            }
            this.f31300a = usage.build();
        }
    }

    /* JADX INFO: renamed from: l0.d$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31301a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31302b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f31303c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f31304d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31305e = 0;

        public C2197d a() {
            return new C2197d(this.f31301a, this.f31302b, this.f31303c, this.f31304d, this.f31305e);
        }

        public e b(int i10) {
            this.f31301a = i10;
            return this;
        }

        public e c(int i10) {
            this.f31303c = i10;
            return this;
        }
    }

    public C0576d a() {
        if (this.f31299f == null) {
            this.f31299f = new C0576d();
        }
        return this.f31299f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2197d.class == obj.getClass()) {
            C2197d c2197d = (C2197d) obj;
            if (this.f31294a == c2197d.f31294a && this.f31295b == c2197d.f31295b && this.f31296c == c2197d.f31296c && this.f31297d == c2197d.f31297d && this.f31298e == c2197d.f31298e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f31294a) * 31) + this.f31295b) * 31) + this.f31296c) * 31) + this.f31297d) * 31) + this.f31298e;
    }

    private C2197d(int i10, int i11, int i12, int i13, int i14) {
        this.f31294a = i10;
        this.f31295b = i11;
        this.f31296c = i12;
        this.f31297d = i13;
        this.f31298e = i14;
    }
}
