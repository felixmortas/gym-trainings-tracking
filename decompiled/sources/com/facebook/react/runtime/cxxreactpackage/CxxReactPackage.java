package com.facebook.react.runtime.cxxreactpackage;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
public abstract class CxxReactPackage {

    @DoNotStrip
    private HybridData mHybridData;

    protected CxxReactPackage(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
