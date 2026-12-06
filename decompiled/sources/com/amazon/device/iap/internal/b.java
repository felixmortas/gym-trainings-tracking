package com.amazon.device.iap.internal;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f18249a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18250b = b.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile e f18251c;

    private b() {
    }

    public static b a() {
        return f18249a;
    }

    public e a(Context context) {
        if (f18251c == null) {
            synchronized (b.class) {
                try {
                    if (f18251c == null) {
                        if (com.amazon.a.a.a((Application) context.getApplicationContext())) {
                            f18251c = new com.amazon.device.iap.internal.c.e();
                        } else {
                            f18251c = new com.amazon.device.iap.internal.a.d();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18251c;
    }
}
