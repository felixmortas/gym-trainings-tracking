package com.facebook.common.time;

import C3.b;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p285v3.d;

/* JADX INFO: loaded from: classes.dex */
@d
public class RealtimeSinceBootClock implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final RealtimeSinceBootClock f19388a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @d
    public static RealtimeSinceBootClock get() {
        return f19388a;
    }

    @Override // C3.b
    public long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // C3.b
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }
}
