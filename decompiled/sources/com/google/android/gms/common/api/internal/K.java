package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class K implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ L f20917a;

    K(L l10) {
        this.f20917a = l10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M m10 = this.f20917a.f20918a;
        m10.f20921b.c(m10.f20921b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
