package com.sayem.keepawake;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeKCKeepAwakeSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ReactNativeKCKeepAwake";

    public NativeKCKeepAwakeSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void activate();

    @DoNotStrip
    @ReactMethod
    public abstract void deactivate();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
