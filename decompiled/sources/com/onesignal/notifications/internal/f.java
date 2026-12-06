package com.onesignal.notifications.internal;

import android.content.Context;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.onesignal.notifications.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f25247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25249d;

    public f(Context context, c notification) {
        q.g(context, "context");
        q.g(notification, "notification");
        this.f25246a = context;
        this.f25247b = notification;
    }

    public final boolean a() {
        return this.f25249d;
    }

    public final boolean b() {
        return this.f25248c;
    }
}
