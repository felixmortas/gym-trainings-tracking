package com.facebook.react.devsupport;

import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
public final class DevSupportSoLoader {
    public static final DevSupportSoLoader INSTANCE = new DevSupportSoLoader();
    private static volatile boolean didInit;

    private DevSupportSoLoader() {
    }

    public static final synchronized void staticInit() {
        if (didInit) {
            return;
        }
        SoLoader.t("react_devsupportjni");
        didInit = true;
    }
}
