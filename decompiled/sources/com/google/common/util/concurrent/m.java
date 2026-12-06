package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
class m implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final p f23285b = new m(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f23286c = new o(m.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23287a;

    m(Object obj) {
        this.f23287a = obj;
    }

    @Override // com.google.common.util.concurrent.p
    public void b(Runnable runnable, Executor executor) {
        K6.m.k(runnable, "Runnable was null.");
        K6.m.k(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f23286c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f23287a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f23287a + "]]";
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        K6.m.j(timeUnit);
        return get();
    }
}
