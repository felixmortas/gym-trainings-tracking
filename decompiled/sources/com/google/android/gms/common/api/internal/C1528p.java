package com.google.android.gms.common.api.internal;

import P5.C0838b;
import S5.AbstractC0891c;
import S5.AbstractC0905q;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1528p implements AbstractC0891c.InterfaceC0150c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f21050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q5.a f21051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21052c;

    public C1528p(C1536y c1536y, Q5.a aVar, boolean z10) {
        this.f21050a = new WeakReference(c1536y);
        this.f21051b = aVar;
        this.f21052c = z10;
    }

    @Override // S5.AbstractC0891c.InterfaceC0150c
    public final void c(C0838b c0838b) {
        C1536y c1536y = (C1536y) this.f21050a.get();
        if (c1536y == null) {
            return;
        }
        AbstractC0905q.o(Looper.myLooper() == c1536y.f21065a.f20911p.j(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        c1536y.f21066b.lock();
        try {
            if (c1536y.o(0)) {
                if (!c0838b.w()) {
                    c1536y.m(c0838b, this.f21051b, this.f21052c);
                }
                if (c1536y.p()) {
                    c1536y.n();
                }
            }
        } finally {
            c1536y.f21066b.unlock();
        }
    }
}
