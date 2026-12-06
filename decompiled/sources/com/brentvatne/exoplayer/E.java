package com.brentvatne.exoplayer;

import com.facebook.react.uimanager.ViewDefaults;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class E extends O0.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18773b;

    public E(int i10) {
        super(i10);
        this.f18773b = i10;
    }

    @Override // O0.j, O0.k
    public int b(int i10) {
        return ViewDefaults.NUMBER_OF_LINES;
    }

    @Override // O0.j, O0.k
    public long d(O0.k.c loadErrorInfo) {
        kotlin.jvm.internal.q.g(loadErrorInfo, "loadErrorInfo");
        String message = loadErrorInfo.f5335c.getMessage();
        if ((loadErrorInfo.f5335c instanceof p230r0.s) && message != null && (kotlin.jvm.internal.q.b(message, "Unable to connect") || kotlin.jvm.internal.q.b(message, "Software caused connection abort"))) {
            return 1000L;
        }
        int i10 = loadErrorInfo.f5336d;
        if (i10 < this.f18773b) {
            return Math.min(((long) (i10 - 1)) * 1000, HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
        }
        return -9223372036854775807L;
    }
}
