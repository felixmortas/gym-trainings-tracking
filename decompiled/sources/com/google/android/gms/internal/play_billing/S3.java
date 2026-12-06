package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class S3 implements G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f21649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N3 f21650b = new R3(this);

    S3(O3 o10) {
        this.f21649a = new WeakReference(o10);
    }

    final boolean a(Object obj) {
        return this.f21650b.d(obj);
    }

    final boolean c(Throwable th) {
        V1 v10 = new V1(th);
        H0 h10 = N3.f21474f;
        N3 n10 = this.f21650b;
        if (!h10.d(n10, null, v10)) {
            return false;
        }
        N3.c(n10);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        O3 o10 = (O3) this.f21649a.get();
        boolean zCancel = this.f21650b.cancel(z10);
        if (!zCancel || o10 == null) {
            return zCancel;
        }
        o10.a();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f21650b.get();
    }

    @Override // com.google.android.gms.internal.play_billing.G0
    public final void i(Runnable runnable, Executor executor) {
        this.f21650b.i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f21650b.f21476a instanceof C1641g1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f21650b.isDone();
    }

    public final String toString() {
        return this.f21650b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f21650b.get(j10, timeUnit);
    }
}
