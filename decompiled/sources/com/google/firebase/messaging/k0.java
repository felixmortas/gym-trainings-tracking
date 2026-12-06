package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: loaded from: classes2.dex */
class k0 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f23562a;

    interface a {
        AbstractC2263i a(Intent intent);
    }

    k0(a aVar) {
        this.f23562a = aVar;
    }

    void b(final n0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f23562a.a(aVar.f23575a).b(new D1.b(), new InterfaceC2258d() { // from class: com.google.firebase.messaging.j0
            @Override // p197o6.InterfaceC2258d
            public final void a(AbstractC2263i abstractC2263i) {
                aVar.d();
            }
        });
    }
}
