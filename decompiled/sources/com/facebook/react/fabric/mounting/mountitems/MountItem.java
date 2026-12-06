package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.proguard.annotations.DoNotStripAny;
import com.facebook.react.fabric.mounting.MountingManager;

/* JADX INFO: loaded from: classes.dex */
@DoNotStripAny
public interface MountItem {
    void execute(MountingManager mountingManager);

    int getSurfaceId();
}
