package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f23291a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f23293c;

    o(Class cls) {
        this.f23292b = cls.getName();
    }

    Logger a() {
        Logger logger = this.f23293c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f23291a) {
            try {
                Logger logger2 = this.f23293c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f23292b);
                this.f23293c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
