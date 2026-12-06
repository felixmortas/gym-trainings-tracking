package com.amazon.a.a.n.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f17795a = new com.amazon.a.a.o.c("SimpleTaskPipeline");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f17796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Runnable> f17797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17798d;

    private b(HandlerThread handlerThread) {
        this.f17797c = Collections.synchronizedSet(new HashSet());
        this.f17798d = handlerThread.getName();
        handlerThread.start();
        this.f17796b = new Handler(handlerThread.getLooper());
    }

    private Runnable c(final com.amazon.a.a.n.a aVar) {
        Runnable runnable = new Runnable() { // from class: com.amazon.a.a.n.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.f17797c.remove(this);
                try {
                    if (com.amazon.a.a.o.c.f17909a) {
                        b.f17795a.a(b.this.f17798d + ": Executing Task: " + aVar + ", current time: " + new Date() + ", uptime: " + SystemClock.uptimeMillis());
                    }
                    aVar.a();
                    if (com.amazon.a.a.o.c.f17909a) {
                        b.f17795a.a(b.this.f17798d + ": Task finished executing: " + aVar);
                    }
                } catch (Throwable th) {
                    try {
                        if (com.amazon.a.a.o.c.f17910b) {
                            b.f17795a.b("Task Failed with unhandled exception: " + th, th);
                        }
                    } finally {
                        if (com.amazon.a.a.o.c.f17909a) {
                            b.f17795a.a(b.this.f17798d + ": Task finished executing: " + aVar);
                        }
                    }
                }
            }

            public String toString() {
                return aVar.toString();
            }
        };
        this.f17797c.add(runnable);
        return runnable;
    }

    public static b a(String str) {
        return new b(new HandlerThread("KIWI_" + str));
    }

    public static b b(String str) {
        return new b(str);
    }

    @Override // com.amazon.a.a.n.b.c
    public void a(com.amazon.a.a.n.a aVar) {
        if (com.amazon.a.a.o.c.f17909a) {
            f17795a.a("Scheduling task: " + aVar);
        }
        this.f17796b.post(c(aVar));
    }

    @Override // com.amazon.a.a.n.b.c
    public void b(com.amazon.a.a.n.a aVar) {
        if (com.amazon.a.a.o.c.f17909a) {
            f17795a.a(this.f17798d + ": Scheduling task immediately: " + aVar);
        }
        this.f17796b.postAtFrontOfQueue(c(aVar));
    }

    private b(String str) {
        this.f17797c = Collections.synchronizedSet(new HashSet());
        this.f17798d = str;
        this.f17796b = new Handler();
    }

    @Override // com.amazon.a.a.n.b.c
    public void a(com.amazon.a.a.n.a aVar, Date date) {
        long jA = a(date);
        if (com.amazon.a.a.o.c.f17909a) {
            f17795a.a(this.f17798d + ": Scheduling task: " + aVar + ", at time: " + date + ", System uptimeMillis: " + System.currentTimeMillis() + ", uptimeMillis: " + jA);
        }
        this.f17796b.postAtTime(c(aVar), jA);
    }

    private long a(Date date) {
        return SystemClock.uptimeMillis() + (date.getTime() - System.currentTimeMillis());
    }

    @Override // com.amazon.a.a.n.b.c
    public void a(com.amazon.a.a.n.a aVar, long j10) {
        if (com.amazon.a.a.o.c.f17909a) {
            f17795a.a(this.f17798d + ": Scheduling task: " + aVar + ", with delay: " + j10);
        }
        this.f17796b.postDelayed(c(aVar), j10);
    }

    @Override // com.amazon.a.a.n.b.c
    public void a() {
        for (Runnable runnable : this.f17797c) {
            if (com.amazon.a.a.o.c.f17909a) {
                f17795a.a(this.f17798d + ": Removing callback: " + runnable);
            }
            this.f17796b.removeCallbacks(runnable);
        }
        this.f17797c.clear();
        if (this.f17796b.getLooper() == Looper.getMainLooper() || !this.f17796b.getLooper().getThread().isAlive()) {
            return;
        }
        com.amazon.a.a.o.c cVar = f17795a;
        cVar.a("Interrupting looper thread!");
        this.f17796b.getLooper().getThread().interrupt();
        cVar.a("Quitting looper: " + this.f17796b.getLooper().getThread() + ", " + this.f17796b.getLooper().getThread().isAlive());
        this.f17796b.getLooper().quit();
    }
}
