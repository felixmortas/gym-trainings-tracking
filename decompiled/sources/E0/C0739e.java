package E0;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.AbstractC1208l;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p191o0.AbstractC2240a;
import p191o0.C2246g;
import p191o0.N;

/* JADX INFO: renamed from: E0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C0739e implements k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque f1714g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f1715h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f1716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f1717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f1718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f1719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2246g f1720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1721f;

    /* JADX INFO: renamed from: E0.e$a */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0739e.this.j(message);
        }
    }

    /* JADX INFO: renamed from: E0.e$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f1726d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1728f;

        b() {
        }

        public void a(int i10, int i11, int i12, long j10, int i13) {
            this.f1723a = i10;
            this.f1724b = i11;
            this.f1725c = i12;
            this.f1727e = j10;
            this.f1728f = i13;
        }
    }

    public C0739e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C2246g());
    }

    private void f() {
        this.f1720e.c();
        ((Handler) AbstractC2240a.e(this.f1718c)).obtainMessage(3).sendToTarget();
        this.f1720e.a();
    }

    private static void g(p269u0.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f36080f;
        cryptoInfo.numBytesOfClearData = i(cVar.f36078d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f36079e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) AbstractC2240a.e(h(cVar.f36076b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) AbstractC2240a.e(h(cVar.f36075a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f36077c;
        if (N.f33109a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f36081g, cVar.f36082h));
        }
    }

    private static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public void j(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 != 2) {
                bVar2 = null;
                if (i10 == 3) {
                    this.f1720e.e();
                } else if (i10 != 4) {
                    AbstractC1208l.a(this.f1719d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                l(bVar.f1723a, bVar.f1724b, bVar.f1726d, bVar.f1727e, bVar.f1728f);
            }
            if (bVar2 != null) {
                p(bVar2);
            }
        }
        bVar = (b) message.obj;
        k(bVar.f1723a, bVar.f1724b, bVar.f1725c, bVar.f1727e, bVar.f1728f);
        bVar2 = bVar;
        if (bVar2 != null) {
            p(bVar2);
        }
    }

    private void k(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f1716a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            AbstractC1208l.a(this.f1719d, null, e10);
        }
    }

    private void l(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f1715h) {
                this.f1716a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            AbstractC1208l.a(this.f1719d, null, e10);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.f1716a.setParameters(bundle);
        } catch (RuntimeException e10) {
            AbstractC1208l.a(this.f1719d, null, e10);
        }
    }

    private void n() {
        ((Handler) AbstractC2240a.e(this.f1718c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque arrayDeque = f1714g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque arrayDeque = f1714g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // E0.k
    public void a(int i10, int i11, int i12, long j10, int i13) {
        d();
        b bVarO = o();
        bVarO.a(i10, i11, i12, j10, i13);
        ((Handler) N.i(this.f1718c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // E0.k
    public void b(Bundle bundle) {
        d();
        ((Handler) N.i(this.f1718c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // E0.k
    public void c(int i10, int i11, p269u0.c cVar, long j10, int i12) {
        d();
        b bVarO = o();
        bVarO.a(i10, i11, 0, j10, i12);
        g(cVar, bVarO.f1726d);
        ((Handler) N.i(this.f1718c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // E0.k
    public void d() {
        RuntimeException runtimeException = (RuntimeException) this.f1719d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // E0.k
    public void flush() {
        if (this.f1721f) {
            try {
                n();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // E0.k
    public void shutdown() {
        if (this.f1721f) {
            flush();
            this.f1717b.quit();
        }
        this.f1721f = false;
    }

    @Override // E0.k
    public void start() {
        if (this.f1721f) {
            return;
        }
        this.f1717b.start();
        this.f1718c = new a(this.f1717b.getLooper());
        this.f1721f = true;
    }

    C0739e(MediaCodec mediaCodec, HandlerThread handlerThread, C2246g c2246g) {
        this.f1716a = mediaCodec;
        this.f1717b = handlerThread;
        this.f1720e = c2246g;
        this.f1719d = new AtomicReference();
    }
}
