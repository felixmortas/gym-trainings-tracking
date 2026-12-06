package com.onesignal.notifications.internal.pushtoken;

import com.onesignal.user.internal.subscriptions.f;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f25518b;

    public c(String str, f status) {
        q.g(status, "status");
        this.f25517a = str;
        this.f25518b = status;
    }

    public final f a() {
        return this.f25518b;
    }

    public final String b() {
        return this.f25517a;
    }
}
