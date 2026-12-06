package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f21445a = new G();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f21447c;

    F0(Class cls) {
        this.f21446b = cls.getName();
    }

    final Logger a() {
        Logger logger = this.f21447c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f21445a) {
            try {
                Logger logger2 = this.f21447c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f21446b);
                this.f21447c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
