package com.onesignal.notifications.receivers;

import Ab.d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.threading.c;
import com.onesignal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class FCMBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25652a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(Intent intent) {
            if (!q.b("com.google.android.c2dm.intent.RECEIVE", intent.getAction())) {
                return false;
            }
            String stringExtra = intent.getStringExtra("message_type");
            return stringExtra == null || q.b("gcm", stringExtra);
        }

        private a() {
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f25655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Intent f25656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ FCMBroadcastReceiver f25657e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bundle f25658f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, BroadcastReceiver.PendingResult pendingResult, Intent intent, FCMBroadcastReceiver fCMBroadcastReceiver, Bundle bundle, d dVar) {
            super(1, dVar);
            this.f25654b = context;
            this.f25655c = pendingResult;
            this.f25656d = intent;
            this.f25657e = fCMBroadcastReceiver;
            this.f25658f = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new b(this.f25654b, this.f25655c, this.f25656d, this.f25657e, this.f25658f, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25653a;
            if (i10 == 0) {
                s.b(obj);
                Context applicationContext = this.f25654b.getApplicationContext();
                q.f(applicationContext, "getApplicationContext(...)");
                this.f25653a = 1;
                obj = f.i(applicationContext, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                com.onesignal.debug.internal.logging.a.x("FCMBroadcastReceiver skipped due to failed OneSignal init", null, 2, null);
                BroadcastReceiver.PendingResult pendingResult = this.f25655c;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                return H.f36859a;
            }
            p342z8.a aVar = (p342z8.a) f.f24271a.f().l(p342z8.a.class);
            if (!FCMBroadcastReceiver.f25652a.b(this.f25656d)) {
                this.f25657e.d();
                BroadcastReceiver.PendingResult pendingResult2 = this.f25655c;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                return H.f36859a;
            }
            p342z8.a.C0667a c0667aA = aVar.a(this.f25654b, this.f25658f);
            if (c0667aA == null || !c0667aA.a()) {
                this.f25657e.d();
                BroadcastReceiver.PendingResult pendingResult3 = this.f25655c;
                if (pendingResult3 != null) {
                    pendingResult3.finish();
                }
                return H.f36859a;
            }
            this.f25657e.c();
            BroadcastReceiver.PendingResult pendingResult4 = this.f25655c;
            if (pendingResult4 != null) {
                pendingResult4.finish();
            }
            return H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (isOrderedBroadcast()) {
            abortBroadcast();
            setResultCode(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        if (isOrderedBroadcast()) {
            setResultCode(-1);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        q.g(context, "context");
        q.g(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null || q.b("google.com/iid", extras.getString("from"))) {
            return;
        }
        com.onesignal.common.threading.b.f23724a.f();
        c.d(new b(context, goAsync(), intent, this, extras, null));
    }
}
