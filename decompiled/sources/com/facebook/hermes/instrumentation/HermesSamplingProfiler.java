package com.facebook.hermes.instrumentation;

import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
public class HermesSamplingProfiler {
    static {
        SoLoader.t("jsijniprofiler");
    }

    private HermesSamplingProfiler() {
    }

    public static native void disable();

    public static native void dumpSampledTraceToFile(String str);

    public static native void enable();
}
