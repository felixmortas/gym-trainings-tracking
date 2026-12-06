package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R5.s f20896a;

    protected E(R5.s sVar) {
        this.f20896a = sVar;
    }

    protected abstract void a();

    public final void b(G g10) {
        g10.f20898a.lock();
        try {
            if (g10.f20908m == this.f20896a) {
                a();
            }
        } finally {
            g10.f20898a.unlock();
        }
    }
}
