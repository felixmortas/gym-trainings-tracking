package p165m0;

import K6.j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f31961a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f31962e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f31963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f31966d;

        public a(C2212t c2212t) {
            this(c2212t.f31397C, c2212t.f31396B, c2212t.f31398D);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31963a == aVar.f31963a && this.f31964b == aVar.f31964b && this.f31965c == aVar.f31965c;
        }

        public int hashCode() {
            return j.b(Integer.valueOf(this.f31963a), Integer.valueOf(this.f31964b), Integer.valueOf(this.f31965c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f31963a + ", channelCount=" + this.f31964b + ", encoding=" + this.f31965c + ']';
        }

        public a(int i10, int i11, int i12) {
            this.f31963a = i10;
            this.f31964b = i11;
            this.f31965c = i12;
            this.f31966d = N.M0(i12) ? N.n0(i12, i11) : -1;
        }
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    public static final class C0583b extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f31967a;

        public C0583b(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public C0583b(String str, a aVar) {
            super(str + " " + aVar);
            this.f31967a = aVar;
        }
    }

    ByteBuffer a();

    boolean b();

    boolean c();

    a d(a aVar);

    void e(ByteBuffer byteBuffer);

    void f();

    void flush();

    void reset();
}
