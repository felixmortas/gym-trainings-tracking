package com.google.android.gms.common.api.internal;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1532u extends E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1536y f21060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ p171m6.l f21061c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1532u(BinderC1533v binderC1533v, R5.s sVar, C1536y c1536y, p171m6.l lVar) {
        super(sVar);
        this.f21060b = c1536y;
        this.f21061c = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.E
    public final void a() {
        C1536y.B(this.f21060b, this.f21061c);
    }
}
