package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1698s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final F f21786a;

    static {
        F rVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            rVar = new C1689q();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            rVar = new r();
        }
        f21786a = rVar;
    }

    public static F a() {
        return f21786a;
    }
}
