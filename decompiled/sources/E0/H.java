package E0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class H implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f1698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f1700c;

    public static class b implements j.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [E0.H$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // E0.j.b
        public j a(j.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecB = b(aVar);
                try {
                    p191o0.I.a("configureCodec");
                    mediaCodecB.configure(aVar.f1752b, aVar.f1754d, aVar.f1755e, aVar.f1756f);
                    p191o0.I.b();
                    p191o0.I.a("startCodec");
                    mediaCodecB.start();
                    p191o0.I.b();
                    return new H(mediaCodecB);
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (RuntimeException e12) {
                e = e12;
            }
        }

        protected MediaCodec b(j.a aVar) throws IOException {
            AbstractC2240a.e(aVar.f1751a);
            String str = aVar.f1751a.f1760a;
            p191o0.I.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            p191o0.I.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void p(H h10, j.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        h10.getClass();
        dVar.a(h10, j10, j11);
    }

    @Override // E0.j
    public void a(int i10, int i11, int i12, long j10, int i13) {
        this.f1698a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // E0.j
    public void b(Bundle bundle) {
        this.f1698a.setParameters(bundle);
    }

    @Override // E0.j
    public void c(int i10, int i11, p269u0.c cVar, long j10, int i12) {
        this.f1698a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // E0.j
    public MediaFormat e() {
        return this.f1698a.getOutputFormat();
    }

    @Override // E0.j
    public void f(int i10) {
        this.f1698a.setVideoScalingMode(i10);
    }

    @Override // E0.j
    public void flush() {
        this.f1698a.flush();
    }

    @Override // E0.j
    public ByteBuffer g(int i10) {
        return N.f33109a >= 21 ? this.f1698a.getInputBuffer(i10) : ((ByteBuffer[]) N.i(this.f1699b))[i10];
    }

    @Override // E0.j
    public void h(Surface surface) {
        this.f1698a.setOutputSurface(surface);
    }

    @Override // E0.j
    public boolean i() {
        return false;
    }

    @Override // E0.j
    public void j(int i10, long j10) {
        this.f1698a.releaseOutputBuffer(i10, j10);
    }

    @Override // E0.j
    public int k() {
        return this.f1698a.dequeueInputBuffer(0L);
    }

    @Override // E0.j
    public int l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f1698a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && N.f33109a < 21) {
                this.f1700c = this.f1698a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // E0.j
    public void m(final j.d dVar, Handler handler) {
        this.f1698a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: E0.G
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                H.p(this.f1696a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // E0.j
    public void n(int i10, boolean z10) {
        this.f1698a.releaseOutputBuffer(i10, z10);
    }

    @Override // E0.j
    public ByteBuffer o(int i10) {
        return N.f33109a >= 21 ? this.f1698a.getOutputBuffer(i10) : ((ByteBuffer[]) N.i(this.f1700c))[i10];
    }

    @Override // E0.j
    public void release() {
        this.f1699b = null;
        this.f1700c = null;
        try {
            int i10 = N.f33109a;
            if (i10 >= 30 && i10 < 33) {
                this.f1698a.stop();
            }
        } finally {
            this.f1698a.release();
        }
    }

    private H(MediaCodec mediaCodec) {
        this.f1698a = mediaCodec;
        if (N.f33109a < 21) {
            this.f1699b = mediaCodec.getInputBuffers();
            this.f1700c = mediaCodec.getOutputBuffers();
        }
    }
}
