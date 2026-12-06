package com.onesignal.debug.internal.crash;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f24157a = new Handler(Looper.getMainLooper());

    @Override // com.onesignal.debug.internal.crash.e
    public Thread a() {
        Thread thread = Looper.getMainLooper().getThread();
        q.f(thread, "getThread(...)");
        return thread;
    }

    @Override // com.onesignal.debug.internal.crash.e
    public void b(Runnable runnable) {
        q.g(runnable, "runnable");
        this.f24157a.removeCallbacks(runnable);
    }

    @Override // com.onesignal.debug.internal.crash.e
    public StackTraceElement[] c() {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        q.f(stackTrace, "getStackTrace(...)");
        return stackTrace;
    }

    @Override // com.onesignal.debug.internal.crash.e
    public void d(Runnable runnable) {
        q.g(runnable, "runnable");
        this.f24157a.post(runnable);
    }

    @Override // com.onesignal.debug.internal.crash.e
    public long now() {
        return SystemClock.uptimeMillis();
    }
}
