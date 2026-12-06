package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1678n3 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f21752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f21753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f21754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f21755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f21756e;

    C1678n3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f21752a = atomicReferenceFieldUpdater;
        this.f21753b = atomicReferenceFieldUpdater2;
        this.f21754c = atomicReferenceFieldUpdater3;
        this.f21755d = atomicReferenceFieldUpdater4;
        this.f21756e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final void a(L3 l10, L3 l11) {
        this.f21753b.lazySet(l10, l11);
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final void b(L3 l10, Thread thread) {
        this.f21752a.lazySet(l10, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean c(N3 n10, C1701s2 c1701s2, C1701s2 c1701s3) {
        return M2.a(this.f21755d, n10, c1701s2, c1701s3);
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean d(N3 n10, Object obj, Object obj2) {
        return M2.a(this.f21756e, n10, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    final boolean e(N3 n10, L3 l10, L3 l11) {
        return M2.a(this.f21754c, n10, l10, l11);
    }
}
