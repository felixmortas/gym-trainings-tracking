package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationOpenedActivityHMS extends Activity implements L7.g {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23634a;

        a(Ab.d dVar) {
            super(1, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(NotificationOpenedActivityHMS notificationOpenedActivityHMS) {
            AndroidUtils.f23642a.b(notificationOpenedActivityHMS);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return NotificationOpenedActivityHMS.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r5.a(r1, r3, r4) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r4.f23634a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p293vb.s.b(r5)     // Catch: java.lang.Throwable -> L12
                goto L69
            L12:
                r5 = move-exception
                goto L76
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1c:
                p293vb.s.b(r5)     // Catch: java.lang.Throwable -> L12
                goto L37
            L20:
                p293vb.s.b(r5)
                com.onesignal.NotificationOpenedActivityHMS r5 = com.onesignal.NotificationOpenedActivityHMS.this     // Catch: java.lang.Throwable -> L12
                android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> L12
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.q.f(r5, r1)     // Catch: java.lang.Throwable -> L12
                r4.f23634a = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r5 = com.onesignal.f.i(r5, r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L37
                goto L68
            L37:
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L12
                boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L12
                if (r5 != 0) goto L4c
                vb.H r5 = p293vb.H.f36859a     // Catch: java.lang.Throwable -> L12
                com.onesignal.NotificationOpenedActivityHMS r0 = com.onesignal.NotificationOpenedActivityHMS.this
                com.onesignal.e r1 = new com.onesignal.e
                r1.<init>()
                r0.runOnUiThread(r1)
                return r5
            L4c:
                com.onesignal.f r5 = com.onesignal.f.f24271a     // Catch: java.lang.Throwable -> L12
                K7.a r5 = r5.f()     // Catch: java.lang.Throwable -> L12
                java.lang.Class<J8.b> r1 = J8.b.class
                java.lang.Object r5 = r5.l(r1)     // Catch: java.lang.Throwable -> L12
                J8.b r5 = (J8.b) r5     // Catch: java.lang.Throwable -> L12
                com.onesignal.NotificationOpenedActivityHMS r1 = com.onesignal.NotificationOpenedActivityHMS.this     // Catch: java.lang.Throwable -> L12
                android.content.Intent r3 = r1.getIntent()     // Catch: java.lang.Throwable -> L12
                r4.f23634a = r2     // Catch: java.lang.Throwable -> L12
                java.lang.Object r5 = r5.a(r1, r3, r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L69
            L68:
                return r0
            L69:
                com.onesignal.NotificationOpenedActivityHMS r5 = com.onesignal.NotificationOpenedActivityHMS.this
                com.onesignal.e r0 = new com.onesignal.e
                r0.<init>()
                r5.runOnUiThread(r0)
                vb.H r5 = p293vb.H.f36859a
                return r5
            L76:
                com.onesignal.NotificationOpenedActivityHMS r0 = com.onesignal.NotificationOpenedActivityHMS.this
                com.onesignal.e r1 = new com.onesignal.e
                r1.<init>()
                r0.runOnUiThread(r1)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.NotificationOpenedActivityHMS.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void a() {
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.c(new a(null));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        q.g(intent, "intent");
        super.onNewIntent(intent);
        a();
    }
}
