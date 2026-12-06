package com.zmxv.RNSound;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class SoundModule extends SoundSpec {
    public static final a Companion = new a(null);
    public static final String NAME = "RNSound";
    private R9.a module;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundModule(ReactApplicationContext context) {
        super(context);
        q.g(context, "context");
        this.module = new R9.a(context);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void addListener(String eventName) {
        q.g(eventName, "eventName");
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void getCurrentTime(double d10, Callback callback) {
        q.g(callback, "callback");
        this.module.b(Double.valueOf(d10), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void getSystemVolume(Callback callback) {
        q.g(callback, "callback");
        this.module.c(callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void pause(double d10, Callback callback) {
        q.g(callback, "callback");
        this.module.d(Double.valueOf(d10), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void play(double d10, Callback callback) {
        q.g(callback, "callback");
        this.module.e(Double.valueOf(d10), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void prepare(String fileName, double d10, ReadableMap options, Callback callback) {
        q.g(fileName, "fileName");
        q.g(options, "options");
        q.g(callback, "callback");
        this.module.f(fileName, Double.valueOf(d10), options, callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void release(double d10) {
        this.module.g(d10);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void removeListeners(double d10) {
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void reset(double d10) {
        this.module.h(Double.valueOf(d10));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setCategory(String value, boolean z10) {
        q.g(value, "value");
        this.module.i(value, Boolean.valueOf(z10));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setCurrentTime(double d10, double d11) {
        this.module.j(Double.valueOf(d10), (float) d11);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setLooping(double d10, boolean z10) {
        this.module.k(Double.valueOf(d10), Boolean.valueOf(z10));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setPitch(double d10, double d11) {
        this.module.m(Double.valueOf(d10), Float.valueOf((float) d11));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSpeakerphoneOn(double d10, boolean z10) {
        this.module.n(Double.valueOf(d10), z10);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSpeed(double d10, double d11) {
        this.module.o(Double.valueOf(d10), Float.valueOf((float) d11));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSystemVolume(double d10) {
        this.module.p((float) d10);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setVolume(double d10, double d11, double d12) {
        this.module.q(Double.valueOf(d10), Float.valueOf((float) d11), Float.valueOf((float) d12));
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void stop(double d10, Callback callback) {
        q.g(callback, "callback");
        this.module.r(d10, callback);
    }
}
