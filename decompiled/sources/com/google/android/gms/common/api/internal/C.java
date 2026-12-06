package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class C extends R5.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f20871a;

    C(D d10) {
        this.f20871a = new WeakReference(d10);
    }

    @Override // R5.x
    public final void a() {
        D d10 = (D) this.f20871a.get();
        if (d10 == null) {
            return;
        }
        D.t(d10);
    }
}
