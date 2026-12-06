package com.facebook.react.turbomodule.core.interfaces;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public final class BindingsInstallerHolder {

    @DoNotStrip
    private final HybridData mHybridData;

    public BindingsInstallerHolder(HybridData mHybridData) {
        q.g(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }
}
