package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference f23509d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f23510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Z f23511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f23512c;

    private d0(SharedPreferences sharedPreferences, Executor executor) {
        this.f23512c = executor;
        this.f23510a = sharedPreferences;
    }

    public static synchronized d0 a(Context context, Executor executor) {
        d0 d0Var;
        try {
            WeakReference weakReference = f23509d;
            d0Var = weakReference != null ? (d0) weakReference.get() : null;
            if (d0Var == null) {
                d0Var = new d0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                d0Var.c();
                f23509d = new WeakReference(d0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d0Var;
    }

    private synchronized void c() {
        this.f23511b = Z.c(this.f23510a, "topic_operation_queue", com.amazon.a.a.o.b.f.f17904a, this.f23512c);
    }

    synchronized c0 b() {
        return c0.a(this.f23511b.e());
    }

    synchronized boolean d(c0 c0Var) {
        return this.f23511b.f(c0Var.e());
    }
}
