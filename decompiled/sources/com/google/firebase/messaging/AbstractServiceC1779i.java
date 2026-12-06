package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: renamed from: com.google.firebase.messaging.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractServiceC1779i extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Binder f23548b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23550d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExecutorService f23547a = AbstractC1785o.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23549c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23551e = 0;

    /* JADX INFO: renamed from: com.google.firebase.messaging.i$a */
    class a implements k0.a {
        a() {
        }

        @Override // com.google.firebase.messaging.k0.a
        public AbstractC2263i a(Intent intent) {
            return AbstractServiceC1779i.this.h(intent);
        }
    }

    public static /* synthetic */ void a(AbstractServiceC1779i abstractServiceC1779i, Intent intent, p197o6.j jVar) {
        abstractServiceC1779i.getClass();
        try {
            abstractServiceC1779i.f(intent);
        } finally {
            jVar.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        if (intent != null) {
            i0.c(intent);
        }
        synchronized (this.f23549c) {
            try {
                int i10 = this.f23551e - 1;
                this.f23551e = i10;
                if (i10 == 0) {
                    i(this.f23550d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2263i h(final Intent intent) {
        if (g(intent)) {
            return p197o6.l.e(null);
        }
        final p197o6.j jVar = new p197o6.j();
        this.f23547a.execute(new Runnable() { // from class: com.google.firebase.messaging.h
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC1779i.a(this.f23543a, intent, jVar);
            }
        });
        return jVar.a();
    }

    protected abstract Intent e(Intent intent);

    public abstract void f(Intent intent);

    public boolean g(Intent intent) {
        return false;
    }

    boolean i(int i10) {
        return stopSelfResult(i10);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f23548b == null) {
                this.f23548b = new k0(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23548b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f23547a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, int i11) {
        synchronized (this.f23549c) {
            this.f23550d = i11;
            this.f23551e++;
        }
        Intent intentE = e(intent);
        if (intentE == null) {
            d(intent);
            return 2;
        }
        AbstractC2263i abstractC2263iH = h(intentE);
        if (abstractC2263iH.n()) {
            d(intent);
            return 2;
        }
        abstractC2263iH.b(new D1.b(), new InterfaceC2258d() { // from class: com.google.firebase.messaging.g
            @Override // p197o6.InterfaceC2258d
            public final void a(AbstractC2263i abstractC2263i) {
                this.f23531a.d(intent);
            }
        });
        return 3;
    }
}
