package O0;

import J0.B;
import J0.C0807y;
import java.io.IOException;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public interface k {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5330d;

        public a(int i10, int i11, int i12, int i13) {
            this.f5327a = i10;
            this.f5328b = i11;
            this.f5329c = i12;
            this.f5330d = i13;
        }

        public boolean a(int i10) {
            if (i10 == 1) {
                return this.f5327a - this.f5328b > 1;
            }
            return this.f5329c - this.f5330d > 1;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5332b;

        public b(int i10, long j10) {
            AbstractC2240a.a(j10 >= 0);
            this.f5331a = i10;
            this.f5332b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0807y f5333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final B f5334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f5335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5336d;

        public c(C0807y c0807y, B b10, IOException iOException, int i10) {
            this.f5333a = c0807y;
            this.f5334b = b10;
            this.f5335c = iOException;
            this.f5336d = i10;
        }
    }

    b a(a aVar, c cVar);

    int b(int i10);

    long d(c cVar);

    default void c(long j10) {
    }
}
