package com.facebook.common.time;

import C3.c;
import p285v3.d;

/* JADX INFO: loaded from: classes.dex */
@d
public class AwakeTimeSinceBootClock implements c {

    @d
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @d
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // C3.c, C3.b
    @d
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // C3.c, C3.b
    @d
    public long nowNanos() {
        return System.nanoTime();
    }
}
