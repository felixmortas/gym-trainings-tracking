package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final R8.c f25767b;

    public a(String influenceId, R8.c channel) {
        q.g(influenceId, "influenceId");
        q.g(channel, "channel");
        this.f25766a = influenceId;
        this.f25767b = channel;
    }

    public final R8.c a() {
        return this.f25767b;
    }

    public final String b() {
        return this.f25766a;
    }
}
