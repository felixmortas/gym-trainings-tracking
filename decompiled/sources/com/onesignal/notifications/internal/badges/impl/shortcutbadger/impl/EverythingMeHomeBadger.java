package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import io.sentry.SentryLockReason;
import java.util.Arrays;
import java.util.List;
import p316x8.a;

/* JADX INFO: loaded from: classes2.dex */
public class EverythingMeHomeBadger implements a {
    @Override // p316x8.a
    public List a() {
        return Arrays.asList("me.everything.launcher");
    }

    @Override // p316x8.a
    public void b(Context context, ComponentName componentName, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(SentryLockReason.JsonKeys.PACKAGE_NAME, componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i10));
        context.getContentResolver().insert(Uri.parse("content://me.everything.badger/apps"), contentValues);
    }
}
