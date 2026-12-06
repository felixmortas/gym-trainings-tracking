package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
class f0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f23522i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f23524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f23525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f23526d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f23528f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f23530h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f23527e = new p242s.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23529g = false;

    private f0(FirebaseMessaging firebaseMessaging, I i10, d0 d0Var, D d10, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f23526d = firebaseMessaging;
        this.f23524b = i10;
        this.f23530h = d0Var;
        this.f23525c = d10;
        this.f23523a = context;
        this.f23528f = scheduledExecutorService;
    }

    public static /* synthetic */ f0 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, I i10, D d10) {
        return new f0(firebaseMessaging, i10, d0.a(context, scheduledExecutorService), d10, context, scheduledExecutorService);
    }

    private static void b(AbstractC2263i abstractC2263i) throws IOException {
        try {
            p197o6.l.b(abstractC2263i, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    private void c(String str) throws IOException {
        b(this.f23525c.l(this.f23526d.k(), str));
    }

    private void d(String str) throws IOException {
        b(this.f23525c.m(this.f23526d.k(), str));
    }

    static AbstractC2263i e(final FirebaseMessaging firebaseMessaging, final I i10, final D d10, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return p197o6.l.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.e0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f0.a(context, scheduledExecutorService, firebaseMessaging, i10, d10);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void i(c0 c0Var) {
        synchronized (this.f23527e) {
            try {
                String strE = c0Var.e();
                if (this.f23527e.containsKey(strE)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f23527e.get(strE);
                    p197o6.j jVar = (p197o6.j) arrayDeque.poll();
                    if (jVar != null) {
                        jVar.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f23527e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void m() {
        if (h()) {
            return;
        }
        p(0L);
    }

    boolean f() {
        return this.f23530h.b() != null;
    }

    synchronized boolean h() {
        return this.f23529g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    boolean j(c0 c0Var) throws IOException {
        byte b10;
        try {
            String strB = c0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (strB.equals("S")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                c(c0Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + c0Var.c() + " succeeded.");
                }
            } else if (b10 == 1) {
                d(c0Var.c());
                if (g()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + c0Var.c() + " succeeded.");
                }
            } else if (g()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + c0Var + ".");
            }
            return true;
        } catch (IOException e10) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void k(Runnable runnable, long j10) {
        this.f23528f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    synchronized void l(boolean z10) {
        this.f23529g = z10;
    }

    void n() {
        if (f()) {
            m();
        }
    }

    boolean o() {
        while (true) {
            synchronized (this) {
                try {
                    c0 c0VarB = this.f23530h.b();
                    if (c0VarB == null) {
                        if (g()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!j(c0VarB)) {
                        return false;
                    }
                    this.f23530h.d(c0VarB);
                    i(c0VarB);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void p(long j10) {
        k(new g0(this, this.f23523a, this.f23524b, Math.min(Math.max(30L, 2 * j10), f23522i)), j10);
        l(true);
    }
}
