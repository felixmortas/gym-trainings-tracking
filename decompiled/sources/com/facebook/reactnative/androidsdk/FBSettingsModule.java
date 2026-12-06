package com.facebook.reactnative.androidsdk;

import com.facebook.M;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBSettingsModule.NAME)
public class FBSettingsModule extends BaseJavaModule {
    public static final String NAME = "FBSettings";

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void initializeSDK() {
        M.j();
    }

    @ReactMethod
    public void setAdvertiserIDCollectionEnabled(Boolean bool) {
        M.Z(bool.booleanValue());
    }

    @ReactMethod
    public void setAppID(String str) {
        M.a0(str);
    }

    @ReactMethod
    public void setAppName(String str) {
        M.b0(str);
    }

    @ReactMethod
    public void setAutoLogAppEventsEnabled(Boolean bool) {
        M.d0(bool.booleanValue());
    }

    @ReactMethod
    public void setClientToken(String str) {
        M.e0(str);
    }

    @ReactMethod
    public void setDataProcessingOptions(ReadableArray readableArray, int i10, int i11) {
        M.f0((String[]) f.p(readableArray).toArray(new String[0]), i10, i11);
    }

    @ReactMethod
    public void setGraphAPIVersion(String str) {
        M.g0(str);
    }
}
