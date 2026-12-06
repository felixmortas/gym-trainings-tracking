package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2255a;

/* JADX INFO: loaded from: classes2.dex */
class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f23454b = new p242s.a();

    interface a {
        AbstractC2263i start();
    }

    V(Executor executor) {
        this.f23453a = executor;
    }

    public static /* synthetic */ AbstractC2263i a(V v10, String str, AbstractC2263i abstractC2263i) {
        synchronized (v10) {
            v10.f23454b.remove(str);
        }
        return abstractC2263i;
    }

    synchronized AbstractC2263i b(final String str, a aVar) {
        AbstractC2263i abstractC2263i = (AbstractC2263i) this.f23454b.get(str);
        if (abstractC2263i != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC2263i;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC2263i abstractC2263iI = aVar.start().i(this.f23453a, new InterfaceC2255a() { // from class: com.google.firebase.messaging.U
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i2) {
                return V.a(this.f23451a, str, abstractC2263i2);
            }
        });
        this.f23454b.put(str, abstractC2263iI);
        return abstractC2263iI;
    }
}
