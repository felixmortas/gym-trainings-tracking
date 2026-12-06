package E0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f1751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f1752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2212t f1753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f1754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f1755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f1756f;

        private a(m mVar, MediaFormat mediaFormat, C2212t c2212t, Surface surface, MediaCrypto mediaCrypto, int i10) {
            this.f1751a = mVar;
            this.f1752b = mediaFormat;
            this.f1753c = c2212t;
            this.f1754d = surface;
            this.f1755e = mediaCrypto;
            this.f1756f = i10;
        }

        public static a a(m mVar, MediaFormat mediaFormat, C2212t c2212t, MediaCrypto mediaCrypto) {
            return new a(mVar, mediaFormat, c2212t, null, mediaCrypto, 0);
        }

        public static a b(m mVar, MediaFormat mediaFormat, C2212t c2212t, Surface surface, MediaCrypto mediaCrypto) {
            return new a(mVar, mediaFormat, c2212t, surface, mediaCrypto, 0);
        }
    }

    public interface b {
        j a(a aVar);
    }

    public interface c {
        void a();

        void b();
    }

    public interface d {
        void a(j jVar, long j10, long j11);
    }

    void a(int i10, int i11, int i12, long j10, int i13);

    void b(Bundle bundle);

    void c(int i10, int i11, p269u0.c cVar, long j10, int i12);

    default boolean d(c cVar) {
        return false;
    }

    MediaFormat e();

    void f(int i10);

    void flush();

    ByteBuffer g(int i10);

    void h(Surface surface);

    boolean i();

    void j(int i10, long j10);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(d dVar, Handler handler);

    void n(int i10, boolean z10);

    ByteBuffer o(int i10);

    void release();
}
