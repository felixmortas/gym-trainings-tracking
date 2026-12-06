package com.onesignal.notifications.receivers;

import Ab.d;
import Bb.b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.onesignal.common.threading.c;
import com.onesignal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class UpgradeReceiver extends BroadcastReceiver {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f25669c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, BroadcastReceiver.PendingResult pendingResult, d dVar) {
            super(1, dVar);
            this.f25668b = context;
            this.f25669c = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new a(this.f25668b, this.f25669c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = b.e();
            int i10 = this.f25667a;
            if (i10 == 0) {
                s.b(obj);
                Context applicationContext = this.f25668b.getApplicationContext();
                q.f(applicationContext, "getApplicationContext(...)");
                this.f25667a = 1;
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
            if (((Boolean) obj).booleanValue()) {
                ((N8.b) f.f24271a.f().l(N8.b.class)).a(this.f25668b, true);
                BroadcastReceiver.PendingResult pendingResult = this.f25669c;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                return H.f36859a;
            }
            com.onesignal.debug.internal.logging.a.x("UpgradeReceiver skipped due to failed OneSignal init", null, 2, null);
            BroadcastReceiver.PendingResult pendingResult2 = this.f25669c;
            if (pendingResult2 != null) {
                pendingResult2.finish();
            }
            return H.f36859a;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        q.g(context, "context");
        q.g(intent, "intent");
        if (Build.VERSION.SDK_INT == 24) {
            return;
        }
        com.onesignal.common.threading.b.f23724a.f();
        c.d(new a(context, goAsync(), null));
    }
}
