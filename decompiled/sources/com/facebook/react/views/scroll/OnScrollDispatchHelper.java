package com.facebook.react.views.scroll;

import android.os.SystemClock;
import androidx.customview.widget.a;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class OnScrollDispatchHelper {
    private static final Companion Companion = new Companion(null);
    private static final int MIN_EVENT_SEPARATION_MS = 10;
    private float xFlingVelocity;
    private float yFlingVelocity;
    private int prevX = a.INVALID_ID;
    private int prevY = a.INVALID_ID;
    private long lastScrollEventTimeMs = -11;

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final float getXFlingVelocity() {
        return this.xFlingVelocity;
    }

    public final float getYFlingVelocity() {
        return this.yFlingVelocity;
    }

    public final boolean onScrollChanged(int i10, int i11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j10 = this.lastScrollEventTimeMs;
        boolean z10 = (jUptimeMillis - j10 <= 10 && this.prevX == i10 && this.prevY == i11) ? false : true;
        if (jUptimeMillis - j10 != 0) {
            this.xFlingVelocity = (i10 - this.prevX) / (jUptimeMillis - j10);
            this.yFlingVelocity = (i11 - this.prevY) / (jUptimeMillis - j10);
        }
        this.lastScrollEventTimeMs = jUptimeMillis;
        this.prevX = i10;
        this.prevY = i11;
        return z10;
    }
}
