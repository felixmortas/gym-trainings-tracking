package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class BinderC1533v extends p171m6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f21062a;

    BinderC1533v(C1536y c1536y) {
        this.f21062a = new WeakReference(c1536y);
    }

    @Override // p171m6.f
    public final void c0(p171m6.l lVar) {
        C1536y c1536y = (C1536y) this.f21062a.get();
        if (c1536y == null) {
            return;
        }
        c1536y.f21065a.q(new C1532u(this, c1536y, c1536y, lVar));
    }
}
