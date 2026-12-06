package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import io.sentry.protocol.SentryStackFrame;
import java.util.Arrays;
import java.util.List;
import p316x8.a;

/* JADX INFO: loaded from: classes2.dex */
public class HuaweiHomeBadger implements a {
    @Override // p316x8.a
    public List a() {
        return Arrays.asList("com.huawei.android.launcher");
    }

    @Override // p316x8.a
    public void b(Context context, ComponentName componentName, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString(SentryStackFrame.JsonKeys.PACKAGE, context.getPackageName());
        bundle.putString("class", componentName.getClassName());
        bundle.putInt("badgenumber", i10);
        context.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
    }
}
