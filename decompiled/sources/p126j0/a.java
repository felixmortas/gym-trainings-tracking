package p126j0;

import I.k;
import L.j;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f30326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile RunnableC0562a f30327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile RunnableC0562a f30328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long f30329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    long f30330m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Handler f30331n;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    final class RunnableC0562a extends d implements Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final CountDownLatch f30332k = new CountDownLatch(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f30333l;

        RunnableC0562a() {
        }

        @Override // p126j0.d
        protected void g(Object obj) {
            try {
                a.this.C(this, obj);
            } finally {
                this.f30332k.countDown();
            }
        }

        @Override // p126j0.d
        protected void h(Object obj) {
            try {
                a.this.D(this, obj);
            } finally {
                this.f30332k.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p126j0.d
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Object b(Void... voidArr) {
            try {
                return a.this.I();
            } catch (k e10) {
                if (f()) {
                    return null;
                }
                throw e10;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30333l = false;
            a.this.E();
        }
    }

    public a(Context context) {
        this(context, d.f30354h);
    }

    void C(RunnableC0562a runnableC0562a, Object obj) {
        H(obj);
        if (this.f30328k == runnableC0562a) {
            w();
            this.f30330m = SystemClock.uptimeMillis();
            this.f30328k = null;
            f();
            E();
        }
    }

    void D(RunnableC0562a runnableC0562a, Object obj) {
        if (this.f30327j != runnableC0562a) {
            C(runnableC0562a, obj);
            return;
        }
        if (k()) {
            H(obj);
            return;
        }
        d();
        this.f30330m = SystemClock.uptimeMillis();
        this.f30327j = null;
        g(obj);
    }

    void E() {
        if (this.f30328k != null || this.f30327j == null) {
            return;
        }
        if (this.f30327j.f30333l) {
            this.f30327j.f30333l = false;
            this.f30331n.removeCallbacks(this.f30327j);
        }
        if (this.f30329l <= 0 || SystemClock.uptimeMillis() >= this.f30330m + this.f30329l) {
            this.f30327j.c(this.f30326i, null);
        } else {
            this.f30327j.f30333l = true;
            this.f30331n.postAtTime(this.f30327j, this.f30330m + this.f30329l);
        }
    }

    public boolean F() {
        return this.f30328k != null;
    }

    public abstract Object G();

    protected Object I() {
        return G();
    }

    @Override // p126j0.c
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.h(str, fileDescriptor, printWriter, strArr);
        if (this.f30327j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f30327j);
            printWriter.print(" waiting=");
            printWriter.println(this.f30327j.f30333l);
        }
        if (this.f30328k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f30328k);
            printWriter.print(" waiting=");
            printWriter.println(this.f30328k.f30333l);
        }
        if (this.f30329l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            j.c(this.f30329l, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            j.b(this.f30330m, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // p126j0.c
    protected boolean o() {
        if (this.f30327j == null) {
            return false;
        }
        if (!this.f30346d) {
            this.f30349g = true;
        }
        if (this.f30328k != null) {
            if (this.f30327j.f30333l) {
                this.f30327j.f30333l = false;
                this.f30331n.removeCallbacks(this.f30327j);
            }
            this.f30327j = null;
            return false;
        }
        if (this.f30327j.f30333l) {
            this.f30327j.f30333l = false;
            this.f30331n.removeCallbacks(this.f30327j);
            this.f30327j = null;
            return false;
        }
        boolean zA = this.f30327j.a(false);
        if (zA) {
            this.f30328k = this.f30327j;
            B();
        }
        this.f30327j = null;
        return zA;
    }

    @Override // p126j0.c
    protected void q() {
        super.q();
        c();
        this.f30327j = new RunnableC0562a();
        E();
    }

    private a(Context context, Executor executor) {
        super(context);
        this.f30330m = -10000L;
        this.f30326i = executor;
    }

    public void B() {
    }

    public void H(Object obj) {
    }
}
