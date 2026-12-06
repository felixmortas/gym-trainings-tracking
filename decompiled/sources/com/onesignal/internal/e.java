package com.onesignal.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f24869a = new e();

    private e() {
    }

    public final d a(c cVar, c cVar2) {
        Z7.b bVarA;
        q.g(cVar2, "new");
        boolean z10 = false;
        if (cVar != null && cVar.b()) {
            z10 = true;
        }
        boolean zB = cVar2.b();
        if (!z10 && zB) {
            Z7.b bVarA2 = cVar2.a();
            if (bVarA2 == null) {
                bVarA2 = Z7.b.ERROR;
            }
            return new d.b(bVarA2);
        }
        if (z10 && !zB) {
            return d.a.f24864a;
        }
        if (z10 && zB) {
            if ((cVar != null ? cVar.a() : null) != cVar2.a()) {
                if (cVar == null || (bVarA = cVar.a()) == null) {
                    bVarA = Z7.b.ERROR;
                }
                Z7.b bVarA3 = cVar2.a();
                if (bVarA3 == null) {
                    bVarA3 = Z7.b.ERROR;
                }
                return new d.C0439d(bVarA, bVarA3);
            }
        }
        return d.c.f24866a;
    }
}
