package Q0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2251l;
import p191o0.RunnableC2249j;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f6023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f6024e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6027c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RunnableC2249j f6028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f6029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f6030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RuntimeException f6031d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private m f6032e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i10) throws AbstractC2251l.a {
            AbstractC2240a.e(this.f6028a);
            this.f6028a.h(i10);
            this.f6032e = new m(this, this.f6028a.g(), i10 != 0);
        }

        private void d() {
            AbstractC2240a.e(this.f6028a);
            this.f6028a.i();
        }

        public m a(int i10) {
            boolean z10;
            start();
            this.f6029b = new Handler(getLooper(), this);
            this.f6028a = new RunnableC2249j(this.f6029b);
            synchronized (this) {
                z10 = false;
                this.f6029b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f6032e == null && this.f6031d == null && this.f6030c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f6031d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f6030c;
            if (error == null) {
                return (m) AbstractC2240a.e(this.f6032e);
            }
            throw error;
        }

        public void c() {
            AbstractC2240a.e(this.f6029b);
            this.f6029b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } catch (Throwable th) {
                        try {
                            p191o0.q.d("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    p191o0.q.d("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f6030c = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    p191o0.q.d("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f6031d = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (AbstractC2251l.a e12) {
                    p191o0.q.d("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f6031d = new IllegalStateException(e12);
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private static int d(Context context) {
        if (AbstractC2251l.i(context)) {
            return AbstractC2251l.j() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean j(Context context) {
        try {
            if (!f6024e) {
                f6023d = d(context);
                f6024e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6023d != 0;
    }

    public static m o(Context context, boolean z10) {
        AbstractC2240a.g(!z10 || j(context));
        return new b().a(z10 ? f6023d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f6026b) {
            try {
                if (!this.f6027c) {
                    this.f6026b.c();
                    this.f6027c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private m(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f6026b = bVar;
        this.f6025a = z10;
    }
}
