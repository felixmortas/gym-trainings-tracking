package com.google.firebase.installations;

import p197o6.j;

/* JADX INFO: loaded from: classes2.dex */
class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f23390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f23391b;

    public e(i iVar, j jVar) {
        this.f23390a = iVar;
        this.f23391b = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(Exception exc) {
        this.f23391b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(p106h7.d dVar) {
        if (!dVar.k() || this.f23390a.f(dVar)) {
            return false;
        }
        this.f23391b.c(g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
