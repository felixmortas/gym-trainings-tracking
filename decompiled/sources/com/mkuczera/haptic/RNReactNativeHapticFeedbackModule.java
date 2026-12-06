package com.mkuczera.haptic;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes2.dex */
public class RNReactNativeHapticFeedbackModule extends NativeHapticFeedbackSpec {
    ReactApplicationContext reactContext;

    RNReactNativeHapticFeedbackModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeHapticFeedbackSpec.NAME;
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public void getSystemHapticStatus(Promise promise) {
        b.b(this.reactContext, promise);
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public boolean isSupported() {
        return b.c(this.reactContext);
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public void playAHAP(String str, Promise promise) {
        promise.resolve(null);
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public void stop() {
        b.e(this.reactContext);
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public void trigger(String str, ReadableMap readableMap) {
        b.f(this.reactContext, str, readableMap);
    }

    @Override // com.mkuczera.haptic.NativeHapticFeedbackSpec
    public void triggerPattern(ReadableArray readableArray, ReadableMap readableMap) {
        b.g(this.reactContext, readableArray, readableMap);
    }
}
