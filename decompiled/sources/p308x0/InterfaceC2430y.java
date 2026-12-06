package p308x0;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import p152l0.C2197d;
import p152l0.C2200g;
import p152l0.C2212t;
import p152l0.E;
import p191o0.InterfaceC2243d;
import p295w0.x1;

/* JADX INFO: renamed from: x0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2430y {

    /* JADX INFO: renamed from: x0.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f38015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f38016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f38017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f38018f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f38013a = i10;
            this.f38014b = i11;
            this.f38015c = i12;
            this.f38016d = z10;
            this.f38017e = z11;
            this.f38018f = i13;
        }
    }

    /* JADX INFO: renamed from: x0.y$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f38021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2212t f38022c;

        public c(int i10, int i11, int i12, int i13, C2212t c2212t, boolean z10, Exception exc) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(" ");
            sb2.append(c2212t);
            sb2.append(z10 ? " (recoverable)" : "");
            super(sb2.toString(), exc);
            this.f38020a = i10;
            this.f38021b = z10;
            this.f38022c = c2212t;
        }
    }

    /* JADX INFO: renamed from: x0.y$d */
    public interface d {
        void a(long j10);

        void b(boolean z10);

        void c(Exception exc);

        void d(a aVar);

        void e(a aVar);

        void f();

        void g();

        void h(int i10, long j10, long j11);

        void i();

        void j();

        void k();
    }

    /* JADX INFO: renamed from: x0.y$e */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f38023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f38024b;

        public e(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f38023a = j10;
            this.f38024b = j11;
        }
    }

    /* JADX INFO: renamed from: x0.y$f */
    public static final class f extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f38026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2212t f38027c;

        public f(int i10, C2212t c2212t, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f38026b = z10;
            this.f38025a = i10;
            this.f38027c = c2212t;
        }
    }

    void A(boolean z10);

    boolean a(C2212t c2212t);

    void b(AudioDeviceInfo audioDeviceInfo);

    boolean c();

    void d(E e10);

    E e();

    void f(float f10);

    void flush();

    void g();

    boolean h();

    void i(InterfaceC2243d interfaceC2243d);

    void j(int i10);

    C2417k k(C2212t c2212t);

    void l(int i10);

    void m();

    void n(C2200g c2200g);

    void o(x1 x1Var);

    boolean p(ByteBuffer byteBuffer, long j10, int i10);

    void pause();

    void q();

    void r(C2212t c2212t, int i10, int[] iArr);

    void release();

    void reset();

    void s(C2197d c2197d);

    void t(d dVar);

    void u(int i10, int i11);

    long v(boolean z10);

    void x();

    void y();

    int z(C2212t c2212t);

    /* JADX INFO: renamed from: x0.y$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2212t f38019a;

        public b(Throwable th, C2212t c2212t) {
            super(th);
            this.f38019a = c2212t;
        }

        public b(String str, C2212t c2212t) {
            super(str);
            this.f38019a = c2212t;
        }
    }

    default void w(long j10) {
    }
}
