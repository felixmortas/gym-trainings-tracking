package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1519g f21040a;

    j0(C1519g c1519g) {
        this.f21040a = c1519g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21040a.f21026o.lock();
        try {
            C1519g.y(this.f21040a);
        } finally {
            this.f21040a.f21026o.unlock();
        }
    }
}
