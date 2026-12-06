package com.onesignal.notifications.internal.receivereceipt.impl;

import D8.i;
import L7.f;
import L8.b;
import T1.e;
import T1.l;
import T1.m;
import T1.v;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.onesignal.common.AndroidUtils;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReceiveReceiptWorkManager implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f25519f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f25522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25524e;

    public static final class ReceiveReceiptWorker extends CoroutineWorker {

        static final class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f25525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f25526b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f25528d;

            a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f25526b = obj;
                this.f25528d |= androidx.customview.widget.a.INVALID_ID;
                return ReceiveReceiptWorker.this.s(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveReceiptWorker(Context context, WorkerParameters workerParams) {
            super(context, workerParams);
            q.g(context, "context");
            q.g(workerParams, "workerParams");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c1, code lost:
        
            if (r6.a(r7, r2, r10, r0) == r1) goto L38;
         */
        @Override // androidx.work.CoroutineWorker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object s(Ab.d r10) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager.ReceiveReceiptWorker.s(Ab.d):java.lang.Object");
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ReceiveReceiptWorkManager(f _applicationService, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.subscriptions.b _subscriptionManager) {
        q.g(_applicationService, "_applicationService");
        q.g(_configModelStore, "_configModelStore");
        q.g(_subscriptionManager, "_subscriptionManager");
        this.f25520a = _applicationService;
        this.f25521b = _configModelStore;
        this.f25522c = _subscriptionManager;
        this.f25524e = 25;
    }

    private final T1.b b() {
        return new T1.b.a().b(l.CONNECTED).a();
    }

    @Override // L8.b
    public void a(String notificationId) throws Throwable {
        q.g(notificationId, "notificationId");
        if (!((com.onesignal.core.internal.config.a) this.f25521b.a()).getReceiveReceiptEnabled()) {
            com.onesignal.debug.internal.logging.a.d("sendReceiveReceipt disabled", null, 2, null);
            return;
        }
        String appId = ((com.onesignal.core.internal.config.a) this.f25521b.a()).getAppId();
        String id = this.f25522c.J().c().getId();
        if (id.length() == 0 || appId.length() == 0) {
            com.onesignal.debug.internal.logging.a.d("ReceiveReceiptWorkManager: No push subscription or appId!", null, 2, null);
        }
        int iH = AndroidUtils.f23642a.h(this.f25523d, this.f25524e);
        androidx.work.b bVarA = new androidx.work.b.a().h("os_notification_id", notificationId).h("os_app_id", appId).h("os_subscription_id", id).a();
        q.f(bVarA, "build(...)");
        m mVar = (m) ((m.a) ((m.a) ((m.a) new m.a(ReceiveReceiptWorker.class).j(b())).l(iH, TimeUnit.SECONDS)).m(bVarA)).b();
        com.onesignal.debug.internal.logging.a.d("OSReceiveReceiptController enqueueing send receive receipt work with notificationId: " + notificationId + " and delay: " + iH + " seconds", null, 2, null);
        v vVarA = i.f1619a.a(this.f25520a.g());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(notificationId);
        sb2.append("_receive_receipt");
        vVarA.f(sb2.toString(), e.KEEP, mVar);
    }
}
