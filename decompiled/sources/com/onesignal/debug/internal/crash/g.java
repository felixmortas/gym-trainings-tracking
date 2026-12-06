package com.onesignal.debug.internal.crash;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f24177a = new g();

    private g() {
    }

    public final com.onesignal.otel.a a(Context context, com.onesignal.otel.c logger, Function0 featureManagerProvider) {
        q.g(context, "context");
        q.g(logger, "logger");
        q.g(featureManagerProvider, "featureManagerProvider");
        if (!m.f24210a.a()) {
            throw new IllegalArgumentException("createCrashHandler called on unsupported SDK (< 26)");
        }
        com.onesignal.debug.internal.logging.a.k("OneSignal: Creating Otel crash handler (SDK >= 26)", null, 2, null);
        return com.onesignal.otel.l.f25742a.a(com.onesignal.debug.internal.logging.otel.android.e.a(context, featureManagerProvider), logger);
    }
}
