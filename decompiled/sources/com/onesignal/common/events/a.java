package com.onesignal.common.events;

import Ab.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f23668a;

    public final void a(Function1 callback) {
        q.g(callback, "callback");
        Object obj = this.f23668a;
        if (obj != null) {
            q.d(obj);
            callback.invoke(obj);
        }
    }

    public void b(Object obj) {
        this.f23668a = obj;
    }

    public final Object c(Function2 function2, d dVar) {
        Object obj = this.f23668a;
        if (obj == null) {
            return H.f36859a;
        }
        q.d(obj);
        Object objInvoke = function2.invoke(obj, dVar);
        return objInvoke == Bb.b.e() ? objInvoke : H.f36859a;
    }
}
