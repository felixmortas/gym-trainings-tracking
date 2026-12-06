package com.onesignal.common;

import android.os.Build;
import java.time.ZoneId;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f23689a = new m();

    private m() {
    }

    public final String a() {
        if (Build.VERSION.SDK_INT >= 26) {
            String id = ZoneId.systemDefault().getId();
            kotlin.jvm.internal.q.d(id);
            return id;
        }
        String id2 = TimeZone.getDefault().getID();
        kotlin.jvm.internal.q.d(id2);
        return id2;
    }
}
