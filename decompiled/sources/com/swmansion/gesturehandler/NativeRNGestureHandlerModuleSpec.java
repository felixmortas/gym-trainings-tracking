package com.swmansion.gesturehandler;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeRNGestureHandlerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNGestureHandlerModule";

    public NativeRNGestureHandlerModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void attachGestureHandler(double d10, double d11, double d12);

    @DoNotStrip
    @ReactMethod
    public abstract void createGestureHandler(String str, double d10, ReadableMap readableMap);

    @DoNotStrip
    @ReactMethod
    public abstract void dropGestureHandler(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void flushOperations();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerModule";
    }

    @DoNotStrip
    @ReactMethod
    public abstract void handleClearJSResponder();

    @DoNotStrip
    @ReactMethod
    public abstract void handleSetJSResponder(double d10, boolean z10);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean install();

    @DoNotStrip
    @ReactMethod
    public abstract void updateGestureHandler(double d10, ReadableMap readableMap);
}
