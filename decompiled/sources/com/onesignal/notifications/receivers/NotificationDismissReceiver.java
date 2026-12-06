package com.onesignal.notifications.receivers;

import Ab.d;
import Bb.b;
import Tb.J;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.onesignal.common.threading.c;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationDismissReceiver extends BroadcastReceiver {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f25661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Intent f25662d;

        /* JADX INFO: renamed from: com.onesignal.notifications.receivers.NotificationDismissReceiver$a$a, reason: collision with other inner class name */
        static final class C0465a extends l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25663a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ J8.a f25664b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Context f25665c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Intent f25666d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0465a(J8.a aVar, Context context, Intent intent, d dVar) {
                super(2, dVar);
                this.f25664b = aVar;
                this.f25665c = context;
                this.f25666d = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final d create(Object obj, d dVar) {
                return new C0465a(this.f25664b, this.f25665c, this.f25666d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(J j10, d dVar) {
                return ((C0465a) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = b.e();
                int i10 = this.f25663a;
                if (i10 == 0) {
                    s.b(obj);
                    J8.a aVar = this.f25664b;
                    Context context = this.f25665c;
                    Intent intent = this.f25666d;
                    this.f25663a = 1;
                    if (aVar.a(context, intent, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, BroadcastReceiver.PendingResult pendingResult, Intent intent, d dVar) {
            super(1, dVar);
            this.f25660b = context;
            this.f25661c = pendingResult;
            this.f25662d = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new a(this.f25660b, this.f25661c, this.f25662d, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
        
            if (Tb.AbstractC0928g.g(r2, r4, r7) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r7.f25659a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                p293vb.s.b(r8)
                goto L71
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                p293vb.s.b(r8)
                goto L35
            L1e:
                p293vb.s.b(r8)
                android.content.Context r8 = r7.f25660b
                android.content.Context r8 = r8.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.q.f(r8, r1)
                r7.f25659a = r2
                java.lang.Object r8 = com.onesignal.f.i(r8, r7)
                if (r8 != r0) goto L35
                goto L70
            L35:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                r1 = 0
                if (r8 != 0) goto L4d
                java.lang.String r8 = "NotificationOpenedReceiver skipped due to failed OneSignal init"
                com.onesignal.debug.internal.logging.a.x(r8, r1, r3, r1)
                android.content.BroadcastReceiver$PendingResult r8 = r7.f25661c
                if (r8 == 0) goto L4a
                r8.finish()
            L4a:
                vb.H r8 = p293vb.H.f36859a
                return r8
            L4d:
                com.onesignal.f r8 = com.onesignal.f.f24271a
                K7.a r8 = r8.f()
                java.lang.Class<J8.a> r2 = J8.a.class
                java.lang.Object r8 = r8.l(r2)
                J8.a r8 = (J8.a) r8
                Tb.G0 r2 = Tb.Y.c()
                com.onesignal.notifications.receivers.NotificationDismissReceiver$a$a r4 = new com.onesignal.notifications.receivers.NotificationDismissReceiver$a$a
                android.content.Context r5 = r7.f25660b
                android.content.Intent r6 = r7.f25662d
                r4.<init>(r8, r5, r6, r1)
                r7.f25659a = r3
                java.lang.Object r8 = Tb.AbstractC0928g.g(r2, r4, r7)
                if (r8 != r0) goto L71
            L70:
                return r0
            L71:
                android.content.BroadcastReceiver$PendingResult r8 = r7.f25661c
                if (r8 == 0) goto L78
                r8.finish()
            L78:
                vb.H r8 = p293vb.H.f36859a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.receivers.NotificationDismissReceiver.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        q.g(context, "context");
        q.g(intent, "intent");
        com.onesignal.common.threading.b.f23724a.f();
        c.d(new a(context, goAsync(), intent, null));
    }
}
