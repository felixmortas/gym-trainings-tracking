package com.onesignal.notifications.services;

import Ab.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import com.onesignal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class ADMMessageHandler extends ADMMessageHandlerBase {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bundle f25672c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Bundle bundle, d dVar) {
            super(1, dVar);
            this.f25671b = context;
            this.f25672c = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new a(this.f25671b, this.f25672c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25670a;
            if (i10 == 0) {
                s.b(obj);
                Context context = this.f25671b;
                q.f(context, "$context");
                this.f25670a = 1;
                obj = f.i(context, this);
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
                com.onesignal.debug.internal.logging.a.x("onMessage skipped due to failed OneSignal init", null, 2, null);
                return H.f36859a;
            }
            p342z8.a aVar = (p342z8.a) f.f24271a.f().l(p342z8.a.class);
            Context context2 = this.f25671b;
            q.f(context2, "$context");
            aVar.a(context2, this.f25672c);
            return H.f36859a;
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25674b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, d dVar) {
            super(1, dVar);
            this.f25674b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new b(this.f25674b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25673a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.notifications.internal.registration.impl.d dVar = (com.onesignal.notifications.internal.registration.impl.d) f.f24271a.f().l(com.onesignal.notifications.internal.registration.impl.d.class);
                String str = this.f25674b;
                this.f25673a = 1;
                if (dVar.a(str, this) == objE) {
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

    static final class c extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25675a;

        c(d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new c(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((c) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25675a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.notifications.internal.registration.impl.d dVar = (com.onesignal.notifications.internal.registration.impl.d) f.f24271a.f().l(com.onesignal.notifications.internal.registration.impl.d.class);
                this.f25675a = 1;
                if (dVar.a(null, this) == objE) {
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

    public ADMMessageHandler() {
        super("ADMMessageHandler");
    }

    protected void onMessage(Intent intent) {
        q.g(intent, "intent");
        Context applicationContext = getApplicationContext();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new a(applicationContext, extras, null));
    }

    protected void onRegistered(String newRegistrationId) {
        q.g(newRegistrationId, "newRegistrationId");
        com.onesignal.debug.internal.logging.a.k("ADM registration ID: " + newRegistrationId, null, 2, null);
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new b(newRegistrationId, null));
    }

    protected void onRegistrationError(String error) {
        q.g(error, "error");
        com.onesignal.debug.internal.logging.a.k("ADM:onRegistrationError: " + error, null, 2, null);
        if (q.b("INVALID_SENDER", error)) {
            com.onesignal.debug.internal.logging.a.k("Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null, 2, null);
        }
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new c(null));
    }

    protected void onUnregistered(String info) {
        q.g(info, "info");
        com.onesignal.debug.internal.logging.a.k("ADM:onUnregistered: " + info, null, 2, null);
    }
}
