package com.github.penfeizhou.animation.decode;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f20710u = "b";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Rect f20711v = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p157l5.b f20713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f20714c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20717f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f20719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f20720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f20721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f20722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f20723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f20724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Map f20725n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected ByteBuffer f20726o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected volatile Rect f20727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.github.penfeizhou.animation.io.e f20728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Reader f20729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20730s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile k f20731t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected List f20715d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f20716e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f20718g = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f20720i.get()) {
                return;
            }
            if (!b.this.q()) {
                b.this.R();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jQ = b.this.Q();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            b.this.f20714c.removeCallbacks(b.this.f20721j);
            b.this.f20714c.postDelayed(this, Math.max(0L, jQ - jCurrentTimeMillis2));
            for (j jVar : b.this.f20719h) {
                ByteBuffer byteBuffer = b.this.f20726o;
                if (byteBuffer != null) {
                    jVar.a(byteBuffer);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.github.penfeizhou.animation.decode.b$b, reason: collision with other inner class name */
    class RunnableC0366b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f20733a;

        RunnableC0366b(j jVar) {
            this.f20733a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f20719h.add(this.f20733a);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f20735a;

        c(j jVar) {
            this.f20735a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f20719h.remove(this.f20735a);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f20719h.size() == 0) {
                b.this.R();
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread f20738a;

        e(Thread thread) {
            this.f20738a = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.f20727p == null) {
                        if (b.this.f20729r == null) {
                            b bVar = b.this;
                            bVar.f20729r = bVar.A(bVar.f20713b.a());
                        } else {
                            b.this.f20729r.reset();
                        }
                        b bVar2 = b.this;
                        bVar2.D(bVar2.I(bVar2.f20729r));
                    }
                } finally {
                    LockSupport.unpark(this.f20738a);
                }
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
                b.this.f20727p = b.f20711v;
                LockSupport.unpark(this.f20738a);
            } catch (OutOfMemoryError e11) {
                e = e11;
                e.printStackTrace();
                b.this.f20727p = b.f20711v;
                LockSupport.unpark(this.f20738a);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.E();
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f20717f = 0;
            b bVar = b.this;
            bVar.f20716e = -1;
            bVar.f20730s = false;
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20744b;

        i(int i10, boolean z10) {
            this.f20743a = i10;
            this.f20744b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.F();
            try {
                b bVar = b.this;
                bVar.f20722k = this.f20743a;
                bVar.D(bVar.I(bVar.A(bVar.f20713b.a())));
                if (this.f20744b) {
                    b.this.E();
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public interface j {
        void a(ByteBuffer byteBuffer);

        void b();

        void onStart();
    }

    private enum k {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public b(p157l5.b bVar, j jVar) {
        HashSet hashSet = new HashSet();
        this.f20719h = hashSet;
        this.f20720i = new AtomicBoolean(true);
        this.f20721j = new a();
        this.f20722k = 1;
        this.f20723l = new HashSet();
        this.f20724m = new Object();
        this.f20725n = new WeakHashMap();
        this.f20728q = C();
        this.f20729r = null;
        this.f20730s = false;
        this.f20731t = k.IDLE;
        this.f20713b = bVar;
        if (jVar != null) {
            hashSet.add(jVar);
        }
        int iA = p090g5.a.b().a();
        this.f20712a = iA;
        this.f20714c = new Handler(p090g5.a.b().c(iA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Rect rect) {
        this.f20727p = rect;
        long jWidth = ((long) rect.width()) * ((long) rect.height());
        int i10 = this.f20722k;
        long j10 = ((jWidth / (((long) i10) * ((long) i10))) + 1) * 4;
        try {
            this.f20726o = ByteBuffer.allocate((int) j10);
            if (this.f20728q == null) {
                this.f20728q = C();
            }
        } catch (OutOfMemoryError e10) {
            Log.e(f20710u, String.format("OutOfMemoryError in FrameSeqDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j10 / 1048576.0d), Long.valueOf(j10)));
            this.f20726o = null;
            this.f20727p = f20711v;
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.f20720i.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (w() == 0) {
                try {
                    Reader reader = this.f20729r;
                    if (reader == null) {
                        this.f20729r = A(this.f20713b.a());
                    } else {
                        reader.reset();
                    }
                    D(I(this.f20729r));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            String str = f20710u;
            Log.i(str, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f20731t = k.RUNNING;
            if (z() != 0 && this.f20730s) {
                Log.i(str, r() + " No need to started");
                return;
            }
            this.f20716e = -1;
            this.f20714c.removeCallbacks(this.f20721j);
            this.f20721j.run();
            Iterator it = this.f20719h.iterator();
            while (it.hasNext()) {
                ((j) it.next()).onStart();
            }
        } catch (Throwable th2) {
            Log.i(f20710u, r() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.f20731t = k.RUNNING;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.f20714c.removeCallbacks(this.f20721j);
        this.f20715d.clear();
        synchronized (this.f20724m) {
            try {
                for (Bitmap bitmap : this.f20723l) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.f20723l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f20726o != null) {
            this.f20726o = null;
        }
        this.f20725n.clear();
        try {
            Reader reader = this.f20729r;
            if (reader != null) {
                reader.close();
                this.f20729r = null;
            }
            com.github.penfeizhou.animation.io.e eVar = this.f20728q;
            if (eVar != null) {
                eVar.close();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        K();
        this.f20731t = k.IDLE;
        Iterator it = this.f20719h.iterator();
        while (it.hasNext()) {
            ((j) it.next()).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long Q() {
        int i10 = this.f20716e + 1;
        this.f20716e = i10;
        if (i10 >= w()) {
            this.f20716e = 0;
            this.f20717f++;
        }
        com.github.penfeizhou.animation.decode.a aVarU = u(this.f20716e);
        if (aVarU == null) {
            return 0L;
        }
        M(aVarU);
        return aVarU.frameDuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        if (!G() || w() == 0) {
            return false;
        }
        if (z() <= 0 || this.f20717f < z() - 1) {
            return true;
        }
        if (this.f20717f == z() - 1 && this.f20716e < w() - 1) {
            return true;
        }
        this.f20730s = true;
        return false;
    }

    private String r() {
        return "";
    }

    private int z() {
        Integer num = this.f20718g;
        return num != null ? num.intValue() : x();
    }

    protected abstract Reader A(Reader reader);

    public int B() {
        return this.f20722k;
    }

    protected abstract com.github.penfeizhou.animation.io.e C();

    public boolean G() {
        return this.f20731t == k.RUNNING || this.f20731t == k.INITIALIZING;
    }

    protected Bitmap H(int i10, int i11) {
        synchronized (this.f20724m) {
            try {
                Iterator it = this.f20723l.iterator();
                Bitmap bitmapCreateBitmap = null;
                while (it.hasNext()) {
                    int i12 = i10 * i11 * 4;
                    Bitmap bitmap = (Bitmap) it.next();
                    if (bitmap != null && bitmap.getAllocationByteCount() >= i12) {
                        it.remove();
                        if (bitmap.getWidth() != i10 || bitmap.getHeight() != i11) {
                            if (i10 > 0 && i11 > 0) {
                                bitmap.reconfigure(i10, i11, Bitmap.Config.ARGB_8888);
                            }
                        }
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                    bitmapCreateBitmap = bitmap;
                }
                if (i10 <= 0 || i11 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                } catch (OutOfMemoryError e11) {
                    e11.printStackTrace();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract Rect I(Reader reader);

    protected void J(Bitmap bitmap) {
        synchronized (this.f20724m) {
            if (bitmap != null) {
                try {
                    this.f20723l.add(bitmap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected abstract void K();

    public void L(j jVar) {
        this.f20714c.post(new c(jVar));
    }

    protected abstract void M(com.github.penfeizhou.animation.decode.a aVar);

    public void N() {
        this.f20714c.post(new h());
    }

    public int O(int i10, int i11) {
        int iT = t(i10, i11);
        if (iT != B()) {
            boolean zG = G();
            this.f20714c.removeCallbacks(this.f20721j);
            this.f20714c.post(new i(iT, zG));
        }
        return iT;
    }

    public void P() {
        if (this.f20727p == f20711v) {
            return;
        }
        if (this.f20731t != k.RUNNING) {
            k kVar = this.f20731t;
            k kVar2 = k.INITIALIZING;
            if (kVar != kVar2) {
                if (this.f20731t == k.FINISHING) {
                    Log.e(f20710u, r() + " Processing,wait for finish at " + this.f20731t);
                }
                this.f20731t = kVar2;
                if (Looper.myLooper() == this.f20714c.getLooper()) {
                    E();
                    return;
                } else {
                    this.f20714c.post(new f());
                    return;
                }
            }
        }
        Log.i(f20710u, r() + " Already started");
    }

    public void R() {
        if (this.f20727p == f20711v) {
            return;
        }
        k kVar = this.f20731t;
        k kVar2 = k.FINISHING;
        if (kVar == kVar2 || this.f20731t == k.IDLE) {
            Log.i(f20710u, r() + "No need to stop");
            return;
        }
        if (this.f20731t == k.INITIALIZING) {
            Log.e(f20710u, r() + "Processing,wait for finish at " + this.f20731t);
        }
        this.f20731t = kVar2;
        if (Looper.myLooper() == this.f20714c.getLooper()) {
            F();
        } else {
            this.f20714c.post(new g());
        }
    }

    public void S() {
        this.f20714c.post(new d());
    }

    public void p(j jVar) {
        this.f20714c.post(new RunnableC0366b(jVar));
    }

    public Rect s() {
        if (this.f20727p == null) {
            if (this.f20731t == k.FINISHING) {
                Log.e(f20710u, "In finishing,do not interrupt");
            }
            Thread threadCurrentThread = Thread.currentThread();
            this.f20714c.post(new e(threadCurrentThread));
            LockSupport.park(threadCurrentThread);
        }
        return this.f20727p == null ? f20711v : this.f20727p;
    }

    protected int t(int i10, int i11) {
        int i12 = 1;
        if (i10 != 0 && i11 != 0) {
            int iMin = Math.min(s().width() / i10, s().height() / i11);
            while (true) {
                int i13 = i12 * 2;
                if (i13 > iMin) {
                    break;
                }
                i12 = i13;
            }
        }
        return i12;
    }

    public com.github.penfeizhou.animation.decode.a u(int i10) {
        if (i10 < 0 || i10 >= this.f20715d.size()) {
            return null;
        }
        return (com.github.penfeizhou.animation.decode.a) this.f20715d.get(i10);
    }

    public Bitmap v(int i10) {
        if (this.f20731t != k.IDLE) {
            Log.e(f20710u, r() + ",stop first");
            return null;
        }
        this.f20731t = k.RUNNING;
        this.f20720i.compareAndSet(true, false);
        if (this.f20715d.size() == 0) {
            Reader reader = this.f20729r;
            if (reader == null) {
                this.f20729r = A(this.f20713b.a());
            } else {
                reader.reset();
            }
            D(I(this.f20729r));
        }
        if (i10 < 0) {
            i10 += this.f20715d.size();
        }
        int i11 = i10 >= 0 ? i10 : 0;
        this.f20716e = -1;
        while (this.f20716e < i11 && q()) {
            Q();
        }
        this.f20726o.rewind();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(s().width() / B(), s().height() / B(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(this.f20726o);
        F();
        return bitmapCreateBitmap;
    }

    public int w() {
        return this.f20715d.size();
    }

    protected abstract int x();

    public int y() {
        int iCapacity;
        synchronized (this.f20724m) {
            try {
                iCapacity = 0;
                for (Bitmap bitmap : this.f20723l) {
                    if (!bitmap.isRecycled()) {
                        iCapacity += bitmap.getAllocationByteCount();
                    }
                }
                ByteBuffer byteBuffer = this.f20726o;
                if (byteBuffer != null) {
                    iCapacity += byteBuffer.capacity();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iCapacity;
    }
}
