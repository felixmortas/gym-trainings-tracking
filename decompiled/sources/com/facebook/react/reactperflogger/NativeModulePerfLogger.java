package com.facebook.react.reactperflogger;

import com.facebook.jni.HybridData;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeModulePerfLogger {
    private final HybridData mHybridData;

    protected NativeModulePerfLogger() {
        maybeLoadOtherSoLibraries();
        this.mHybridData = initHybrid();
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    protected abstract HybridData initHybrid();

    protected final synchronized void maybeLoadOtherSoLibraries() {
    }

    public abstract void moduleCreateCacheHit(String str, int i10);

    public abstract void moduleCreateConstructEnd(String str, int i10);

    public abstract void moduleCreateConstructStart(String str, int i10);

    public abstract void moduleCreateEnd(String str, int i10);

    public abstract void moduleCreateFail(String str, int i10);

    public abstract void moduleCreateSetUpEnd(String str, int i10);

    public abstract void moduleCreateSetUpStart(String str, int i10);

    public abstract void moduleCreateStart(String str, int i10);

    public abstract void moduleDataCreateEnd(String str, int i10);

    public abstract void moduleDataCreateStart(String str, int i10);
}
