package com.onesignal.debug.internal.logging.otel.android;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.otel.c {
    @Override // com.onesignal.otel.c
    public void a(String message) {
        q.g(message, "message");
        com.onesignal.debug.internal.logging.a.f(message, null, 2, null);
    }

    @Override // com.onesignal.otel.c
    public void b(String message) {
        q.g(message, "message");
        com.onesignal.debug.internal.logging.a.k(message, null, 2, null);
    }

    @Override // com.onesignal.otel.c
    public void c(String message) {
        q.g(message, "message");
        com.onesignal.debug.internal.logging.a.x(message, null, 2, null);
    }

    @Override // com.onesignal.otel.c
    public void debug(String message) {
        q.g(message, "message");
        com.onesignal.debug.internal.logging.a.d(message, null, 2, null);
    }
}
