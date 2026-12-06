package com.onesignal.otel;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f25742a = new l();

    private l() {
    }

    public final a a(g platformProvider, c logger) {
        q.g(platformProvider, "platformProvider");
        q.g(logger, "logger");
        return new com.onesignal.otel.crash.b(c(b(platformProvider), logger), logger);
    }

    public final e b(g platformProvider) {
        q.g(platformProvider, "platformProvider");
        return new i(platformProvider, new com.onesignal.otel.attributes.b(platformProvider), new com.onesignal.otel.attributes.a(platformProvider));
    }

    public final b c(e openTelemetryCrash, c logger) {
        q.g(openTelemetryCrash, "openTelemetryCrash");
        q.g(logger, "logger");
        return new com.onesignal.otel.crash.d(openTelemetryCrash, logger);
    }

    public final com.onesignal.otel.crash.e d(g platformProvider, c logger) {
        q.g(platformProvider, "platformProvider");
        q.g(logger, "logger");
        return new com.onesignal.otel.crash.e(new k(platformProvider, new com.onesignal.otel.attributes.b(platformProvider), new com.onesignal.otel.attributes.a(platformProvider)), platformProvider, logger);
    }

    public final f e(g platformProvider) {
        q.g(platformProvider, "platformProvider");
        return new k(platformProvider, new com.onesignal.otel.attributes.b(platformProvider), new com.onesignal.otel.attributes.a(platformProvider));
    }
}
