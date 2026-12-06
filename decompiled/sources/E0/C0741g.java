package E0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: E0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0741g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f1731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f1732c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f1737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f1738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f1739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f1740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f1741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f1743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j.c f1744o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1730a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p242s.e f1733d = new p242s.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p242s.e f1734e = new p242s.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f1735f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f1736g = new ArrayDeque();

    C0741g(HandlerThread handlerThread) {
        this.f1731b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f1734e.a(-2);
        this.f1736g.add(mediaFormat);
    }

    private void f() {
        if (!this.f1736g.isEmpty()) {
            this.f1738i = (MediaFormat) this.f1736g.getLast();
        }
        this.f1733d.b();
        this.f1734e.b();
        this.f1735f.clear();
        this.f1736g.clear();
    }

    private boolean i() {
        return this.f1741l > 0 || this.f1742m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f1743n;
        if (illegalStateException == null) {
            return;
        }
        this.f1743n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f1740k;
        if (cryptoException == null) {
            return;
        }
        this.f1740k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f1739j;
        if (codecException == null) {
            return;
        }
        this.f1739j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f1730a) {
            try {
                if (this.f1742m) {
                    return;
                }
                long j10 = this.f1741l - 1;
                this.f1741l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.f1730a) {
            this.f1743n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f1730a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f1733d.d()) {
                    iE = this.f1733d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f1730a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f1734e.d()) {
                    return -1;
                }
                int iE = this.f1734e.e();
                if (iE >= 0) {
                    AbstractC2240a.i(this.f1737h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f1735f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iE == -2) {
                    this.f1737h = (MediaFormat) this.f1736g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f1730a) {
            this.f1741l++;
            ((Handler) N.i(this.f1732c)).post(new Runnable() { // from class: E0.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1729a.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f1730a) {
            try {
                mediaFormat = this.f1737h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        AbstractC2240a.g(this.f1732c == null);
        this.f1731b.start();
        Handler handler = new Handler(this.f1731b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f1732c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f1730a) {
            this.f1740k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f1730a) {
            this.f1739j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f1730a) {
            try {
                this.f1733d.a(i10);
                j.c cVar = this.f1744o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f1730a) {
            try {
                MediaFormat mediaFormat = this.f1738i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f1738i = null;
                }
                this.f1734e.a(i10);
                this.f1735f.add(bufferInfo);
                j.c cVar = this.f1744o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f1730a) {
            b(mediaFormat);
            this.f1738i = null;
        }
    }

    public void p(j.c cVar) {
        synchronized (this.f1730a) {
            this.f1744o = cVar;
        }
    }

    public void q() {
        synchronized (this.f1730a) {
            this.f1742m = true;
            this.f1731b.quit();
            f();
        }
    }
}
