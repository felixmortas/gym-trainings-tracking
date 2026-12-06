package com.onesignal.notifications.internal.restoration.impl;

import D8.i;
import N8.b;
import T1.e;
import T1.m;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRestoreWorkManager implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f25594c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f25595d = NotificationRestoreWorker.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f25597b = new Object();

    public static final class NotificationRestoreWorker extends CoroutineWorker {

        static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25598a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f25599b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25601d;

            a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f25599b = obj;
                this.f25601d |= androidx.customview.widget.a.INVALID_ID;
                return NotificationRestoreWorker.this.s(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationRestoreWorker(Context context, WorkerParameters workerParams) {
            super(context, workerParams);
            q.g(context, "context");
            q.g(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0098, code lost:
        
            if (r7.a(r0) == r1) goto L29;
         */
        @Override // androidx.work.CoroutineWorker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object s(Ab.d r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager.NotificationRestoreWorker.a
                if (r0 == 0) goto L13
                r0 = r7
                com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$NotificationRestoreWorker$a r0 = (com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager.NotificationRestoreWorker.a) r0
                int r1 = r0.f25601d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f25601d = r1
                goto L18
            L13:
                com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$NotificationRestoreWorker$a r0 = new com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$NotificationRestoreWorker$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f25599b
                java.lang.Object r1 = Bb.b.e()
                int r2 = r0.f25601d
                java.lang.String r3 = "success(...)"
                r4 = 1
                r5 = 2
                if (r2 == 0) goto L3e
                if (r2 == r4) goto L36
                if (r2 != r5) goto L2e
                p293vb.s.b(r7)
                goto L9b
            L2e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L36:
                java.lang.Object r2 = r0.f25598a
                android.content.Context r2 = (android.content.Context) r2
                p293vb.s.b(r7)
                goto L55
            L3e:
                p293vb.s.b(r7)
                android.content.Context r2 = r6.b()
                java.lang.String r7 = "getApplicationContext(...)"
                kotlin.jvm.internal.q.f(r2, r7)
                r0.f25598a = r2
                r0.f25601d = r4
                java.lang.Object r7 = com.onesignal.f.i(r2, r0)
                if (r7 != r1) goto L55
                goto L9a
            L55:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                r4 = 0
                if (r7 != 0) goto L6b
                java.lang.String r7 = "NotificationRestoreWorker skipped due to failed OneSignal init"
                com.onesignal.debug.internal.logging.a.x(r7, r4, r5, r4)
                androidx.work.c$a r7 = androidx.work.c.a.c()
                kotlin.jvm.internal.q.f(r7, r3)
                return r7
            L6b:
                D8.e r7 = D8.e.f1614a
                boolean r7 = D8.e.b(r7, r2, r4, r5, r4)
                if (r7 != 0) goto L82
                java.lang.String r7 = "NotificationRestoreWorker failed: Notifications disabled"
                com.onesignal.debug.internal.logging.a.d(r7, r4, r5, r4)
                androidx.work.c$a r7 = androidx.work.c.a.a()
                java.lang.String r0 = "failure(...)"
                kotlin.jvm.internal.q.f(r7, r0)
                return r7
            L82:
                com.onesignal.f r7 = com.onesignal.f.f24271a
                K7.a r7 = r7.f()
                java.lang.Class<N8.a> r2 = N8.a.class
                java.lang.Object r7 = r7.l(r2)
                N8.a r7 = (N8.a) r7
                r0.f25598a = r4
                r0.f25601d = r5
                java.lang.Object r7 = r7.a(r0)
                if (r7 != r1) goto L9b
            L9a:
                return r1
            L9b:
                androidx.work.c$a r7 = androidx.work.c.a.c()
                kotlin.jvm.internal.q.f(r7, r3)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager.NotificationRestoreWorker.s(Ab.d):java.lang.Object");
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // N8.b
    public void a(Context context, boolean z10) {
        q.g(context, "context");
        synchronized (this.f25597b) {
            if (this.f25596a) {
                return;
            }
            this.f25596a = true;
            H h10 = H.f36859a;
            i.f1619a.a(context).f(f25595d, e.KEEP, (m) ((m.a) new m.a(NotificationRestoreWorker.class).l(z10 ? 15 : 0, TimeUnit.SECONDS)).b());
        }
    }
}
