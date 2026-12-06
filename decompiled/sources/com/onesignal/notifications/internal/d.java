package com.onesignal.notifications.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.onesignal.notifications.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f25075b;

    public d(c _notification, e _result) {
        q.g(_notification, "_notification");
        q.g(_result, "_result");
        this.f25074a = _notification;
        this.f25075b = _result;
    }

    @Override // com.onesignal.notifications.d
    public com.onesignal.notifications.c a() {
        return this.f25074a;
    }

    @Override // com.onesignal.notifications.d
    public com.onesignal.notifications.f getResult() {
        return this.f25075b;
    }
}
