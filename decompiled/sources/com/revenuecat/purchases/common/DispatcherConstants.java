package com.revenuecat.purchases.common;

import Sb.c;
import Sb.d;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class DispatcherConstants {
    public static final DispatcherConstants INSTANCE = new DispatcherConstants();
    private static final long jitterDelay;
    private static final long jitterLongDelay;

    static {
        Sb.a.C0152a c0152a = Sb.a.f7295b;
        d dVar = d.MILLISECONDS;
        jitterDelay = c.t(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, dVar);
        jitterLongDelay = c.t(10000L, dVar);
    }

    private DispatcherConstants() {
    }

    /* JADX INFO: renamed from: getJitterDelay-UwyO8pc, reason: not valid java name */
    public final long m159getJitterDelayUwyO8pc() {
        return jitterDelay;
    }

    /* JADX INFO: renamed from: getJitterLongDelay-UwyO8pc, reason: not valid java name */
    public final long m160getJitterLongDelayUwyO8pc() {
        return jitterLongDelay;
    }
}
