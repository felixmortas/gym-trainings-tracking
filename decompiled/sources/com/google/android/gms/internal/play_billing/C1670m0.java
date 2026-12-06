package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1670m0 extends AbstractC1665l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f21738a = AtomicReferenceFieldUpdater.newUpdater(C1685p0.class, Thread.class, "a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f21739b = AtomicReferenceFieldUpdater.newUpdater(C1685p0.class, C1685p0.class, "b");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f21740c = AtomicReferenceFieldUpdater.newUpdater(AbstractC1690q0.class, C1685p0.class, "c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f21741d = AtomicReferenceFieldUpdater.newUpdater(AbstractC1690q0.class, C1650i0.class, "b");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f21742e = AtomicReferenceFieldUpdater.newUpdater(AbstractC1690q0.class, Object.class, "a");

    /* synthetic */ C1670m0(AbstractC1714v0 abstractC1714v0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1650i0 a(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0) {
        return (C1650i0) f21741d.getAndSet(abstractC1690q0, c1650i0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1685p0 b(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0) {
        return (C1685p0) f21740c.getAndSet(abstractC1690q0, c1685p0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final void c(C1685p0 c1685p0, C1685p0 c1685p1) {
        f21739b.lazySet(c1685p0, c1685p1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    public final void d(C1685p0 c1685p0, Thread thread) {
        f21738a.lazySet(c1685p0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean e(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0, C1650i0 c1650i1) {
        return AbstractC1694r0.a(f21741d, abstractC1690q0, c1650i0, c1650i1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean f(AbstractC1690q0 abstractC1690q0, Object obj, Object obj2) {
        return AbstractC1694r0.a(f21742e, abstractC1690q0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean g(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0, C1685p0 c1685p1) {
        return AbstractC1694r0.a(f21740c, abstractC1690q0, c1685p0, c1685p1);
    }
}
