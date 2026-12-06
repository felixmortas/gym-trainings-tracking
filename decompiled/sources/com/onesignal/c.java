package com.onesignal;

import android.content.Context;
import com.onesignal.notifications.k;
import kotlin.jvm.internal.q;
import p023b8.j;

/* JADX INFO: loaded from: classes2.dex */
public interface c {

    public static final class a {
        public static void a(c cVar, String externalId) {
            q.g(externalId, "externalId");
            cVar.c(externalId, null);
        }
    }

    void a();

    void b(boolean z10);

    void c(String str, String str2);

    boolean e(Context context, String str);

    void f(boolean z10);

    j g();

    Q8.a getSession();

    V8.a getUser();

    Object h(Context context, Ab.d dVar);

    k i();

    Z7.a k();

    void m(String str);

    com.onesignal.location.a n();
}
