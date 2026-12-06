package com.onesignal.notifications.services;

import Ab.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import com.onesignal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class ADMMessageHandlerJob extends ADMMessageHandlerJobBase {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f25677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bundle f25678c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Bundle bundle, d dVar) {
            super(1, dVar);
            this.f25677b = context;
            this.f25678c = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new a(this.f25677b, this.f25678c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25676a;
            if (i10 == 0) {
                s.b(obj);
                Context safeContext = this.f25677b;
                q.f(safeContext, "$safeContext");
                this.f25676a = 1;
                obj = f.i(safeContext, this);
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
            Context safeContext2 = this.f25677b;
            q.f(safeContext2, "$safeContext");
            aVar.a(safeContext2, this.f25678c);
            return H.f36859a;
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25680b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, d dVar) {
            super(1, dVar);
            this.f25680b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return new b(this.f25680b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25679a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.notifications.internal.registration.impl.d dVar = (com.onesignal.notifications.internal.registration.impl.d) f.f24271a.f().l(com.onesignal.notifications.internal.registration.impl.d.class);
                String str = this.f25680b;
                this.f25679a = 1;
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
        int f25681a;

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
            int i10 = this.f25681a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.notifications.internal.registration.impl.d dVar = (com.onesignal.notifications.internal.registration.impl.d) f.f24271a.f().l(com.onesignal.notifications.internal.registration.impl.d.class);
                this.f25681a = 1;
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

    protected void onMessage(Context context, Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (context == null || extras == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new a(applicationContext, extras, null));
    }

    protected void onRegistered(Context context, String str) {
        com.onesignal.debug.internal.logging.a.k("ADM registration ID: " + str, null, 2, null);
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new b(str, null));
    }

    protected void onRegistrationError(Context context, String str) {
        com.onesignal.debug.internal.logging.a.k("ADM:onRegistrationError: " + str, null, 2, null);
        if (q.b("INVALID_SENDER", str)) {
            com.onesignal.debug.internal.logging.a.k("Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null, 2, null);
        }
        com.onesignal.common.threading.b.f23724a.f();
        com.onesignal.common.threading.c.d(new c(null));
    }

    protected void onUnregistered(Context context, String str) {
        com.onesignal.debug.internal.logging.a.k("ADM:onUnregistered: " + str, null, 2, null);
    }
}
