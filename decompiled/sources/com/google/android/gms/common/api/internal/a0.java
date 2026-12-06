package com.google.android.gms.common.api.internal;

import P5.C0840d;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1516d.a f20969c;

    public a0(C1516d.a aVar, p197o6.j jVar) {
        super(4, jVar);
        this.f20969c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final /* bridge */ /* synthetic */ void d(C1522j c1522j, boolean z10) {
    }

    @Override // R5.A
    public final boolean f(M m10) {
        android.support.v4.media.session.b.a(m10.x().get(this.f20969c));
        return false;
    }

    @Override // R5.A
    public final C0840d[] g(M m10) {
        android.support.v4.media.session.b.a(m10.x().get(this.f20969c));
        return null;
    }

    @Override // com.google.android.gms.common.api.internal.V
    public final void h(M m10) {
        android.support.v4.media.session.b.a(m10.x().remove(this.f20969c));
        this.f20955b.e(Boolean.FALSE);
    }
}
