package com.zmxv.RNSound;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeSoundAndroidSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNSound";

    public NativeSoundAndroidSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void addListener(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void getCurrentTime(double d10, Callback callback);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @DoNotStrip
    @ReactMethod
    public abstract void getSystemVolume(Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void pause(double d10, Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void play(double d10, Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void prepare(String str, double d10, ReadableMap readableMap, Callback callback);

    @DoNotStrip
    @ReactMethod
    public abstract void release(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void removeListeners(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void reset(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void setCategory(String str, boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setCurrentTime(double d10, double d11);

    @DoNotStrip
    @ReactMethod
    public abstract void setLooping(double d10, boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setPitch(double d10, double d11);

    @DoNotStrip
    @ReactMethod
    public abstract void setSpeakerphoneOn(double d10, boolean z10);

    @DoNotStrip
    @ReactMethod
    public abstract void setSpeed(double d10, double d11);

    @DoNotStrip
    @ReactMethod
    public abstract void setSystemVolume(double d10);

    @DoNotStrip
    @ReactMethod
    public abstract void setVolume(double d10, double d11, double d12);

    @DoNotStrip
    @ReactMethod
    public abstract void stop(double d10, Callback callback);
}
