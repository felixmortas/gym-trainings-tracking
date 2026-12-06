package p152l0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2203j f31469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f31472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31473e;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C2203j f31474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f31475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f31476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f31477d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f31478e;

        public b(C2203j c2203j, int i10, int i11) {
            this.f31474a = c2203j;
            this.f31475b = i10;
            this.f31476c = i11;
        }

        public u a() {
            return new u(this.f31474a, this.f31475b, this.f31476c, this.f31477d, this.f31478e);
        }

        public b b(float f10) {
            this.f31477d = f10;
            return this;
        }
    }

    private u(C2203j c2203j, int i10, int i11, float f10, long j10) {
        AbstractC2240a.b(i10 > 0, "width must be positive, but is: " + i10);
        AbstractC2240a.b(i11 > 0, "height must be positive, but is: " + i11);
        this.f31469a = c2203j;
        this.f31470b = i10;
        this.f31471c = i11;
        this.f31472d = f10;
        this.f31473e = j10;
    }
}
