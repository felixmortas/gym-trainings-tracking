package com.onesignal.notifications.internal.display.impl;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.onesignal.notifications.activities.NotificationOpenedActivity;
import com.onesignal.notifications.activities.NotificationOpenedActivityAndroid22AndOlder;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f25191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f25192c;

    public a(Context context) {
        q.g(context, "context");
        this.f25190a = context;
        this.f25191b = NotificationOpenedActivity.class;
        this.f25192c = NotificationOpenedActivityAndroid22AndOlder.class;
    }

    private final Intent c() {
        return new Intent(this.f25190a, (Class<?>) this.f25191b);
    }

    public final PendingIntent a(int i10, Intent oneSignalIntent) {
        q.g(oneSignalIntent, "oneSignalIntent");
        return PendingIntent.getActivity(this.f25190a, i10, oneSignalIntent, 201326592);
    }

    public final Intent b(int i10) {
        Intent intentAddFlags = c().putExtra("androidNotificationId", i10).addFlags(603979776);
        q.f(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }
}
