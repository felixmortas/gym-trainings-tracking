package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class e implements p023b8.i, p023b8.h, p023b8.f, p023b8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p023b8.a f24530a;

    public e(p023b8.a message) {
        q.g(message, "message");
        this.f24530a = message;
    }

    @Override // p023b8.i, p023b8.h, p023b8.f, p023b8.e
    public p023b8.a getMessage() {
        return this.f24530a;
    }
}
