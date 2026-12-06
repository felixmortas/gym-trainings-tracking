package com.amazon.device.simplesignin.a;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18356a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f18357b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile b f18358c;

    private a() {
    }

    static a a() {
        return f18357b;
    }

    boolean b(Context context) {
        return com.amazon.a.a.a((Application) context.getApplicationContext());
    }

    b a(Context context) {
        if (f18358c == null) {
            synchronized (a.class) {
                try {
                    if (f18358c == null) {
                        if (b(context)) {
                            f18358c = new com.amazon.device.simplesignin.a.c.b();
                            com.amazon.device.simplesignin.a.d.a.a(f18356a, "SDK initialized in Sandbox mode.");
                        } else {
                            f18358c = new com.amazon.device.simplesignin.a.a.b();
                            com.amazon.device.simplesignin.a.d.a.a(f18356a, "SDK initialized in Production mode.");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18358c;
    }
}
