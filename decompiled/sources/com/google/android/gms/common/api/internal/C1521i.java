package com.google.android.gms.common.api.internal;

import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1521i implements InterfaceC2258d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p197o6.j f21036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1522j f21037b;

    C1521i(C1522j c1522j, p197o6.j jVar) {
        this.f21037b = c1522j;
        this.f21036a = jVar;
    }

    @Override // p197o6.InterfaceC2258d
    public final void a(AbstractC2263i abstractC2263i) {
        this.f21037b.f21039b.remove(this.f21036a);
    }
}
