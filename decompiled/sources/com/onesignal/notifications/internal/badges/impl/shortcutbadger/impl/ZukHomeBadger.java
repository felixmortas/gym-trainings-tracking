package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p316x8.a;

/* JADX INFO: loaded from: classes2.dex */
public class ZukHomeBadger implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f25043a = Uri.parse("content://com.android.badge/badge");

    @Override // p316x8.a
    public List a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // p316x8.a
    public void b(Context context, ComponentName componentName, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i10);
        context.getContentResolver().call(this.f25043a, "setAppBadgeCount", (String) null, bundle);
    }
}
