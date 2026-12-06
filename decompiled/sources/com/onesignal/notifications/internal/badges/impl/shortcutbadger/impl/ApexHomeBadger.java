package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import io.sentry.protocol.SentryStackFrame;
import java.util.Arrays;
import java.util.List;
import p316x8.a;
import p316x8.b;

/* JADX INFO: loaded from: classes2.dex */
public class ApexHomeBadger implements a {
    @Override // p316x8.a
    public List a() {
        return Arrays.asList("com.anddoes.launcher");
    }

    @Override // p316x8.a
    public void b(Context context, ComponentName componentName, int i10) throws b {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra(SentryStackFrame.JsonKeys.PACKAGE, componentName.getPackageName());
        intent.putExtra("count", i10);
        intent.putExtra("class", componentName.getClassName());
        if (p329y8.a.a(context, intent)) {
            context.sendBroadcast(intent);
            return;
        }
        throw new b("unable to resolve intent: " + intent.toString());
    }
}
