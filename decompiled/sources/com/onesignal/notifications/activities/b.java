package com.onesignal.notifications.activities;

import Ab.d;
import L7.g;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.c;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends Activity implements g {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25019a;

        a(d dVar) {
            super(1, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(b bVar) {
            AndroidUtils.f23642a.b(bVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return b.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        
            if (r6.a(r1, r3, r5) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f25019a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                p293vb.s.b(r6)     // Catch: java.lang.Throwable -> L12
                goto L6e
            L12:
                r6 = move-exception
                goto L7b
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1c:
                p293vb.s.b(r6)     // Catch: java.lang.Throwable -> L12
                goto L37
            L20:
                p293vb.s.b(r6)
                com.onesignal.notifications.activities.b r6 = com.onesignal.notifications.activities.b.this     // Catch: java.lang.Throwable -> L12
                android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L12
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.q.f(r6, r1)     // Catch: java.lang.Throwable -> L12
                r5.f25019a = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r6 = com.onesignal.f.i(r6, r5)     // Catch: java.lang.Throwable -> L12
                if (r6 != r0) goto L37
                goto L6d
            L37:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L12
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L12
                if (r6 != 0) goto L4c
                vb.H r6 = p293vb.H.f36859a     // Catch: java.lang.Throwable -> L12
                com.onesignal.notifications.activities.b r0 = com.onesignal.notifications.activities.b.this
                com.onesignal.notifications.activities.a r1 = new com.onesignal.notifications.activities.a
                r1.<init>()
                r0.runOnUiThread(r1)
                return r6
            L4c:
                com.onesignal.f r6 = com.onesignal.f.f24271a     // Catch: java.lang.Throwable -> L12
                K7.a r6 = r6.f()     // Catch: java.lang.Throwable -> L12
                java.lang.Class<J8.a> r1 = J8.a.class
                java.lang.Object r6 = r6.l(r1)     // Catch: java.lang.Throwable -> L12
                J8.a r6 = (J8.a) r6     // Catch: java.lang.Throwable -> L12
                com.onesignal.notifications.activities.b r1 = com.onesignal.notifications.activities.b.this     // Catch: java.lang.Throwable -> L12
                android.content.Intent r3 = r1.getIntent()     // Catch: java.lang.Throwable -> L12
                java.lang.String r4 = "getIntent(...)"
                kotlin.jvm.internal.q.f(r3, r4)     // Catch: java.lang.Throwable -> L12
                r5.f25019a = r2     // Catch: java.lang.Throwable -> L12
                java.lang.Object r6 = r6.a(r1, r3, r5)     // Catch: java.lang.Throwable -> L12
                if (r6 != r0) goto L6e
            L6d:
                return r0
            L6e:
                com.onesignal.notifications.activities.b r6 = com.onesignal.notifications.activities.b.this
                com.onesignal.notifications.activities.a r0 = new com.onesignal.notifications.activities.a
                r0.<init>()
                r6.runOnUiThread(r0)
                vb.H r6 = p293vb.H.f36859a
                return r6
            L7b:
                com.onesignal.notifications.activities.b r0 = com.onesignal.notifications.activities.b.this
                com.onesignal.notifications.activities.a r1 = new com.onesignal.notifications.activities.a
                r1.<init>()
                r0.runOnUiThread(r1)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.activities.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public void a() {
        com.onesignal.common.threading.b.f23724a.f();
        c.c(new a(null));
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
