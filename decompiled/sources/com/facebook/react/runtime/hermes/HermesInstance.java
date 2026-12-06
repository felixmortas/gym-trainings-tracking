package com.facebook.react.runtime.hermes;

import com.facebook.jni.HybridData;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class HermesInstance extends JSRuntimeFactory {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @DoNotStrip
        protected final HybridData initHybrid(Object obj, boolean z10) {
            return HermesInstance.initHybrid(obj, z10);
        }

        private Companion() {
        }
    }

    static {
        SoLoader.t("hermesinstancejni");
    }

    public HermesInstance(ReactNativeConfig reactNativeConfig, boolean z10) {
        super(initHybrid(reactNativeConfig, z10));
    }

    @DoNotStrip
    protected static final native HybridData initHybrid(Object obj, boolean z10);

    public HermesInstance() {
        this(null, false);
    }
}
