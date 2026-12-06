package com.onesignal.common.threading;

import Vb.g;
import Vb.h;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vb.d f23776a = g.b(-1, null, null, 6, null);

    public final Object a(Ab.d dVar) {
        return this.f23776a.c(dVar);
    }

    public final void b(Object obj) {
        Object objE = this.f23776a.e(obj);
        if (h.f(objE)) {
            throw new Exception("WaiterWithValue.wait failed", h.c(objE));
        }
    }
}
