package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1520h implements Q5.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f21030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1522j f21031b;

    C1520h(C1522j c1522j, BasePendingResult basePendingResult) {
        this.f21031b = c1522j;
        this.f21030a = basePendingResult;
    }

    @Override // Q5.h.a
    public final void a(Status status) {
        this.f21031b.f21038a.remove(this.f21030a);
    }
}
