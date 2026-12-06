package com.facebook.react.interfaces.fabric;

import com.facebook.react.bridge.NativeMap;

/* JADX INFO: loaded from: classes.dex */
public interface SurfaceHandler {
    String getModuleName();

    int getSurfaceId();

    boolean isRunning();

    void setLayoutConstraints(int i10, int i11, int i12, int i13, boolean z10, boolean z11, float f10);

    void setMountable(boolean z10);

    void setProps(NativeMap nativeMap);
}
