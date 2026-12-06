package androidx.work.impl.background.systemalarm;

import T1.k;
import Y1.m;
import Z1.D;
import Z1.x;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1273e;
import androidx.work.impl.r;
import androidx.work.impl.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g implements InterfaceC1273e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f16615k = k.i("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f16616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p003a2.b f16617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f16618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f16619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E f16620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f16621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final List f16622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Intent f16623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f16624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w f16625j;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f16622g) {
                g gVar = g.this;
                gVar.f16623h = (Intent) gVar.f16622g.get(0);
            }
            Intent intent = g.this.f16623h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.f16623h.getIntExtra("KEY_START_ID", 0);
                k kVarE = k.e();
                String str = g.f16615k;
                kVarE.a(str, "Processing command " + g.this.f16623h + ", " + intExtra);
                PowerManager.WakeLock wakeLockB = x.b(g.this.f16616a, action + " (" + intExtra + ")");
                try {
                    k.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.acquire();
                    g gVar2 = g.this;
                    gVar2.f16621f.o(gVar2.f16623h, intExtra, gVar2);
                    k.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                    wakeLockB.release();
                    g.this.f16617b.a().execute(new d(g.this));
                } catch (Throwable th) {
                    try {
                        k.e().d(g.f16615k, "Unexpected error in onHandleIntent", th);
                        k kVarE2 = k.e();
                    } finally {
                        k.e().a(g.f16615k, "Releasing operation wake lock (" + action + ") " + wakeLockB);
                        wakeLockB.release();
                        g.this.f16617b.a().execute(new d(g.this));
                    }
                }
            }
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f16627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f16628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16629c;

        b(g gVar, Intent intent, int i10) {
            this.f16627a = gVar;
            this.f16628b = intent;
            this.f16629c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16627a.a(this.f16628b, this.f16629c);
        }
    }

    interface c {
        void b();
    }

    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f16630a;

        d(g gVar) {
            this.f16630a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16630a.c();
        }
    }

    g(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f16622g) {
            try {
                Iterator it = this.f16622g.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() {
        b();
        PowerManager.WakeLock wakeLockB = x.b(this.f16616a, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f16620e.w().c(new a());
        } finally {
            wakeLockB.release();
        }
    }

    public boolean a(Intent intent, int i10) {
        k kVarE = k.e();
        String str = f16615k;
        kVarE.a(str, "Adding command " + intent + " (" + i10 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            k.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f16622g) {
            try {
                boolean zIsEmpty = this.f16622g.isEmpty();
                this.f16622g.add(intent);
                if (zIsEmpty) {
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void c() {
        k kVarE = k.e();
        String str = f16615k;
        kVarE.a(str, "Checking if commands are complete.");
        b();
        synchronized (this.f16622g) {
            try {
                if (this.f16623h != null) {
                    k.e().a(str, "Removing command " + this.f16623h);
                    if (!((Intent) this.f16622g.remove(0)).equals(this.f16623h)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f16623h = null;
                }
                p003a2.a aVarB = this.f16617b.b();
                if (!this.f16621f.n() && this.f16622g.isEmpty() && !aVarB.O0()) {
                    k.e().a(str, "No more commands & intents.");
                    c cVar = this.f16624i;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.f16622g.isEmpty()) {
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(m mVar, boolean z10) {
        this.f16617b.a().execute(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f16616a, mVar, z10), 0));
    }

    r e() {
        return this.f16619d;
    }

    p003a2.b f() {
        return this.f16617b;
    }

    E g() {
        return this.f16620e;
    }

    D h() {
        return this.f16618c;
    }

    void j() {
        k.e().a(f16615k, "Destroying SystemAlarmDispatcher");
        this.f16619d.l(this);
        this.f16624i = null;
    }

    void l(c cVar) {
        if (this.f16624i != null) {
            k.e().c(f16615k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f16624i = cVar;
        }
    }

    g(Context context, r rVar, E e10) {
        Context applicationContext = context.getApplicationContext();
        this.f16616a = applicationContext;
        this.f16625j = new w();
        this.f16621f = new androidx.work.impl.background.systemalarm.b(applicationContext, this.f16625j);
        e10 = e10 == null ? E.q(context) : e10;
        this.f16620e = e10;
        this.f16618c = new D(e10.o().k());
        rVar = rVar == null ? e10.s() : rVar;
        this.f16619d = rVar;
        this.f16617b = e10.w();
        rVar.g(this);
        this.f16622g = new ArrayList();
        this.f16623h = null;
    }
}
