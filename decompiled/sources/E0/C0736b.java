package E0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: renamed from: E0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0736b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f1704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0741g f1705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f1706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1708e;

    /* JADX INFO: renamed from: E0.b$b, reason: collision with other inner class name */
    public static final class C0035b implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K6.r f1709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final K6.r f1710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1711c;

        public C0035b(final int i10) {
            this(new K6.r() { // from class: E0.c
                @Override // K6.r
                public final Object get() {
                    return C0736b.C0035b.c(i10);
                }
            }, new K6.r() { // from class: E0.d
                @Override // K6.r
                public final Object get() {
                    return C0736b.C0035b.b(i10);
                }
            });
        }

        public static /* synthetic */ HandlerThread b(int i10) {
            return new HandlerThread(C0736b.u(i10));
        }

        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(C0736b.t(i10));
        }

        private static boolean f(C2212t c2212t) {
            int i10 = N.f33109a;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || p152l0.B.s(c2212t.f31420n);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [E0.b$a] */
        /* JADX WARN: Type inference failed for: r1v1, types: [E0.b] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // E0.j.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C0736b a(j.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            k c0739e;
            String str = aVar.f1751a.f1760a;
            ?? r10 = 0;
            r10 = 0;
            try {
                p191o0.I.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i10 = aVar.f1756f;
                    if (this.f1711c && f(aVar.f1753c)) {
                        c0739e = new I(mediaCodecCreateByCodecName);
                        i10 |= 4;
                    } else {
                        c0739e = new C0739e(mediaCodecCreateByCodecName, (HandlerThread) this.f1710b.get());
                    }
                    C0736b c0736b = new C0736b(mediaCodecCreateByCodecName, (HandlerThread) this.f1709a.get(), c0739e);
                    try {
                        p191o0.I.b();
                        c0736b.w(aVar.f1752b, aVar.f1754d, aVar.f1755e, i10);
                        return c0736b;
                    } catch (Exception e10) {
                        e = e10;
                        r10 = c0736b;
                        if (r10 != 0) {
                            r10.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void e(boolean z10) {
            this.f1711c = z10;
        }

        C0035b(K6.r rVar, K6.r rVar2) {
            this.f1709a = rVar;
            this.f1710b = rVar2;
            this.f1711c = true;
        }
    }

    public static /* synthetic */ void p(C0736b c0736b, j.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        c0736b.getClass();
        dVar.a(c0736b, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int i10) {
        return v(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(int i10) {
        return v(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String v(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        this.f1705b.h(this.f1704a);
        p191o0.I.a("configureCodec");
        this.f1704a.configure(mediaFormat, surface, mediaCrypto, i10);
        p191o0.I.b();
        this.f1706c.start();
        p191o0.I.a("startCodec");
        this.f1704a.start();
        p191o0.I.b();
        this.f1708e = 1;
    }

    @Override // E0.j
    public void a(int i10, int i11, int i12, long j10, int i13) {
        this.f1706c.a(i10, i11, i12, j10, i13);
    }

    @Override // E0.j
    public void b(Bundle bundle) {
        this.f1706c.b(bundle);
    }

    @Override // E0.j
    public void c(int i10, int i11, p269u0.c cVar, long j10, int i12) {
        this.f1706c.c(i10, i11, cVar, j10, i12);
    }

    @Override // E0.j
    public boolean d(j.c cVar) {
        this.f1705b.p(cVar);
        return true;
    }

    @Override // E0.j
    public MediaFormat e() {
        return this.f1705b.g();
    }

    @Override // E0.j
    public void f(int i10) {
        this.f1704a.setVideoScalingMode(i10);
    }

    @Override // E0.j
    public void flush() {
        this.f1706c.flush();
        this.f1704a.flush();
        this.f1705b.e();
        this.f1704a.start();
    }

    @Override // E0.j
    public ByteBuffer g(int i10) {
        return this.f1704a.getInputBuffer(i10);
    }

    @Override // E0.j
    public void h(Surface surface) {
        this.f1704a.setOutputSurface(surface);
    }

    @Override // E0.j
    public boolean i() {
        return false;
    }

    @Override // E0.j
    public void j(int i10, long j10) {
        this.f1704a.releaseOutputBuffer(i10, j10);
    }

    @Override // E0.j
    public int k() {
        this.f1706c.d();
        return this.f1705b.c();
    }

    @Override // E0.j
    public int l(MediaCodec.BufferInfo bufferInfo) {
        this.f1706c.d();
        return this.f1705b.d(bufferInfo);
    }

    @Override // E0.j
    public void m(final j.d dVar, Handler handler) {
        this.f1704a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: E0.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C0736b.p(this.f1702a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // E0.j
    public void n(int i10, boolean z10) {
        this.f1704a.releaseOutputBuffer(i10, z10);
    }

    @Override // E0.j
    public ByteBuffer o(int i10) {
        return this.f1704a.getOutputBuffer(i10);
    }

    @Override // E0.j
    public void release() {
        try {
            if (this.f1708e == 1) {
                this.f1706c.shutdown();
                this.f1705b.q();
            }
            this.f1708e = 2;
            if (this.f1707d) {
                return;
            }
            try {
                int i10 = N.f33109a;
                if (i10 >= 30 && i10 < 33) {
                    this.f1704a.stop();
                }
            } finally {
                this.f1704a.release();
                this.f1707d = true;
            }
        } catch (Throwable th) {
            if (!this.f1707d) {
                try {
                    int i11 = N.f33109a;
                    if (i11 >= 30 && i11 < 33) {
                        this.f1704a.stop();
                    }
                } finally {
                    this.f1704a.release();
                    this.f1707d = true;
                }
            }
            throw th;
        }
    }

    private C0736b(MediaCodec mediaCodec, HandlerThread handlerThread, k kVar) {
        this.f1704a = mediaCodec;
        this.f1705b = new C0741g(handlerThread);
        this.f1706c = kVar;
        this.f1708e = 0;
    }
}
