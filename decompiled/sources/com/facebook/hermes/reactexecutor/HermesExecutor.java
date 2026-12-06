package com.facebook.hermes.reactexecutor;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
public class HermesExecutor extends JavaScriptExecutor {
    private static String mode_;

    static {
        loadLibrary();
    }

    HermesExecutor(RuntimeConfig runtimeConfig, boolean z10, String str) {
        super(runtimeConfig == null ? initHybridDefaultConfig(z10, str) : initHybrid(z10, str, runtimeConfig.getHeapSizeMB()));
    }

    private static native HybridData initHybrid(boolean z10, String str, long j10);

    private static native HybridData initHybridDefaultConfig(boolean z10, String str);

    public static void loadLibrary() {
        if (mode_ == null) {
            SoLoader.t("hermes");
            SoLoader.t("hermes_executor");
            mode_ = ReactBuildConfig.DEBUG ? "Debug" : "Release";
        }
    }

    @Override // com.facebook.react.bridge.JavaScriptExecutor
    public String getName() {
        return "HermesExecutor" + mode_;
    }
}
