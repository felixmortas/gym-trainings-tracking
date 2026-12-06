package com.onesignal.inAppMessages.internal.triggers.impl;

import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f24786a = new b();

    private b() {
    }

    public final void a(TimerTask timerTask, String triggerId, long j10) {
        q.g(triggerId, "triggerId");
        com.onesignal.debug.internal.logging.a.d("scheduleTrigger: " + triggerId + " delay: " + j10, null, 2, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("trigger_timer:");
        sb2.append(triggerId);
        new Timer(sb2.toString()).schedule(timerTask, j10);
    }
}
