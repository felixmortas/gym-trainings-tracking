package com.amazon.device.drm.a;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f18151a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f18152b;

    private a() {
    }

    public static a a() {
        return f18151a;
    }

    public c a(Context context) {
        if (f18152b == null) {
            synchronized (a.class) {
                try {
                    if (f18152b == null) {
                        if (com.amazon.a.a.a((Application) context.getApplicationContext())) {
                            f18152b = new com.amazon.device.drm.a.d.c();
                        } else {
                            f18152b = new com.amazon.device.drm.a.b.c();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18152b;
    }
}
