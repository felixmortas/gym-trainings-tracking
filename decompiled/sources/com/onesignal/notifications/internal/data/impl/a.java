package com.onesignal.notifications.internal.data.impl;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements E8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f25077b;

    public a(com.onesignal.core.internal.config.b _configModelStore, X7.a _time) {
        q.g(_configModelStore, "_configModelStore");
        q.g(_time, "_time");
        this.f25076a = _configModelStore;
        this.f25077b = _time;
    }

    @Override // E8.a
    public StringBuilder a() {
        long currentTimeMillis = this.f25077b.getCurrentTimeMillis() / 1000;
        StringBuilder sb2 = new StringBuilder("created_time > " + (currentTimeMillis - 604800) + " AND dismissed = 0 AND opened = 0 AND is_summary = 0");
        if (((com.onesignal.core.internal.config.a) this.f25076a.a()).getRestoreTTLFilter()) {
            sb2.append(" AND expire_time > " + currentTimeMillis);
        }
        return sb2;
    }
}
