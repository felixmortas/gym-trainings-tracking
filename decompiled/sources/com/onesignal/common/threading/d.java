package com.onesignal.common.threading;

import Vb.g;
import Vb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vb.d f23775a = g.b(-1, null, null, 6, null);

    public final Object a(Ab.d dVar) {
        return this.f23775a.c(dVar);
    }

    public final void b() throws Exception {
        Object objE = this.f23775a.e(null);
        if (h.f(objE)) {
            throw new Exception("Waiter.wait failed", h.c(objE));
        }
    }
}
