package C0;

import J0.K;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface k {

    public interface a {
        k a(B0.d dVar, O0.k kVar, j jVar);
    }

    public interface b {
        boolean b(Uri uri, O0.k.c cVar, boolean z10);

        void c();
    }

    public static final class c extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f1086a;

        public c(Uri uri) {
            this.f1086a = uri;
        }
    }

    public static final class d extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f1087a;

        public d(Uri uri) {
            this.f1087a = uri;
        }
    }

    public interface e {
        void a(f fVar);
    }

    void a(Uri uri);

    void b(Uri uri);

    void c(b bVar);

    long d();

    g e();

    void f(Uri uri);

    void g(b bVar);

    boolean h(Uri uri);

    boolean j();

    boolean k(Uri uri, long j10);

    void l();

    void n(Uri uri, K.a aVar, e eVar);

    f p(Uri uri, boolean z10);

    void stop();
}
