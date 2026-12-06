package com.google.android.gms.common.api.internal;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractRunnableC1535x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1536y f21064a;

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        this.f21064a.f21066b.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e10) {
                this.f21064a.f21065a.r(e10);
            }
        } finally {
            this.f21064a.f21066b.unlock();
        }
    }
}
