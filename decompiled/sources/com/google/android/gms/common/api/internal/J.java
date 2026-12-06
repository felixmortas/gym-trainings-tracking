package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class J implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f20915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ M f20916b;

    J(M m10, int i10) {
        this.f20916b = m10;
        this.f20915a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20916b.l(this.f20915a);
    }
}
