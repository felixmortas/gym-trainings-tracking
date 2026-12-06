package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2255a;

/* JADX INFO: renamed from: com.google.firebase.messaging.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1784n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f23565c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static n0 f23566d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f23568b = new D1.b();

    public C1784n(Context context) {
        this.f23567a = context;
    }

    public static /* synthetic */ AbstractC2263i a(Context context, Intent intent, boolean z10, AbstractC2263i abstractC2263i) {
        return (X5.j.h() && ((Integer) abstractC2263i.k()).intValue() == 402) ? e(context, intent, z10).h(new D1.b(), new InterfaceC2255a() { // from class: com.google.firebase.messaging.l
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i2) {
                return Integer.valueOf(RCHTTPStatusCodes.FORBIDDEN);
            }
        }) : abstractC2263i;
    }

    public static /* synthetic */ Integer c(AbstractC2263i abstractC2263i) {
        return -1;
    }

    private static AbstractC2263i e(Context context, Intent intent, boolean z10) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        n0 n0VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return n0VarF.c(intent).h(new D1.b(), new InterfaceC2255a() { // from class: com.google.firebase.messaging.m
                @Override // p197o6.InterfaceC2255a
                public final Object a(AbstractC2263i abstractC2263i) {
                    return C1784n.c(abstractC2263i);
                }
            });
        }
        if (X.b().e(context)) {
            i0.e(context, n0VarF, intent);
        } else {
            n0VarF.c(intent);
        }
        return p197o6.l.e(-1);
    }

    private static n0 f(Context context, String str) {
        n0 n0Var;
        synchronized (f23565c) {
            try {
                if (f23566d == null) {
                    f23566d = new n0(context, str);
                }
                n0Var = f23566d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n0Var;
    }

    public AbstractC2263i g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f23567a, intent);
    }

    public AbstractC2263i h(final Context context, final Intent intent) {
        boolean z10 = X5.j.h() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? p197o6.l.c(this.f23568b, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(X.b().g(context, intent));
            }
        }).i(this.f23568b, new InterfaceC2255a() { // from class: com.google.firebase.messaging.k
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i) {
                return C1784n.a(context, intent, z11, abstractC2263i);
            }
        }) : e(context, intent, z11);
    }
}
