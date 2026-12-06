package Mb;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4941a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f4942b = Db.b.f1625a.b();

    public static final class a extends c implements Serializable {

        /* JADX INFO: renamed from: Mb.c$a$a, reason: collision with other inner class name */
        private static final class C0102a implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0102a f4943a = new C0102a();
            private static final long serialVersionUID = 0;

            private C0102a() {
            }

            private final Object readResolve() {
                return c.f4941a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object writeReplace() {
            return C0102a.f4943a;
        }

        @Override // Mb.c
        public int b(int i10) {
            return c.f4942b.b(i10);
        }

        @Override // Mb.c
        public double c() {
            return c.f4942b.c();
        }

        @Override // Mb.c
        public int d() {
            return c.f4942b.d();
        }

        @Override // Mb.c
        public int e(int i10) {
            return c.f4942b.e(i10);
        }

        @Override // Mb.c
        public long f() {
            return c.f4942b.f();
        }

        @Override // Mb.c
        public long g(long j10, long j11) {
            return c.f4942b.g(j10, j11);
        }

        private a() {
        }
    }

    public abstract int b(int i10);

    public abstract double c();

    public abstract int d();

    public abstract int e(int i10);

    public abstract long f();

    public long g(long j10, long j11) {
        long jF;
        long j12;
        long jB;
        int iD;
        d.b(j10, j11);
        long j13 = j11 - j10;
        if (j13 > 0) {
            if (((-j13) & j13) == j13) {
                int i10 = (int) j13;
                int i11 = (int) (j13 >>> 32);
                if (i10 != 0) {
                    iD = b(d.c(i10));
                } else if (i11 == 1) {
                    iD = d();
                } else {
                    jB = (((long) b(d.c(i11))) << 32) + (((long) d()) & 4294967295L);
                }
                jB = ((long) iD) & 4294967295L;
            } else {
                do {
                    jF = f() >>> 1;
                    j12 = jF % j13;
                } while ((jF - j12) + (j13 - 1) < 0);
                jB = j12;
            }
            return j10 + jB;
        }
        while (true) {
            long jF2 = f();
            if (j10 <= jF2 && jF2 < j11) {
                return jF2;
            }
        }
    }
}
