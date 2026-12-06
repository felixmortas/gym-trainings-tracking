package com.google.firebase.installations;

import p197o6.j;

/* JADX INFO: loaded from: classes2.dex */
class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f23392a;

    public f(j jVar) {
        this.f23392a = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(p106h7.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f23392a.e(dVar.d());
        return true;
    }
}
