package com.facebook.react.uimanager;

import android.view.Choreographer;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GuardedFrameCallback implements Choreographer.FrameCallback {
    private final ReactContext reactContext;

    protected GuardedFrameCallback(ReactContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        this.reactContext = reactContext;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        try {
            doFrameGuarded(j10);
        } catch (RuntimeException e10) {
            this.reactContext.handleException(e10);
        }
    }

    protected abstract void doFrameGuarded(long j10);
}
