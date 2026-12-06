package com.facebook.react.common.network;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.q;
import nc.InterfaceC2235e;
import nc.p;
import nc.z;

/* JADX INFO: loaded from: classes.dex */
public final class OkHttpCallUtil {
    public static final OkHttpCallUtil INSTANCE = new OkHttpCallUtil();

    private OkHttpCallUtil() {
    }

    public static final void cancelTag(z client, Object tag) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        q.g(client, "client");
        q.g(tag, "tag");
        Method method = z.class.getMethod("p", new Class[0]);
        method.setAccessible(true);
        Object objInvoke = method.invoke(client, new Object[0]);
        q.e(objInvoke, "null cannot be cast to non-null type okhttp3.Dispatcher");
        p pVar = (p) objInvoke;
        for (InterfaceC2235e interfaceC2235e : pVar.j()) {
            if (q.b(tag, interfaceC2235e.i().j())) {
                interfaceC2235e.cancel();
                return;
            }
        }
        for (InterfaceC2235e interfaceC2235e2 : pVar.k()) {
            if (q.b(tag, interfaceC2235e2.i().j())) {
                interfaceC2235e2.cancel();
                return;
            }
        }
    }
}
