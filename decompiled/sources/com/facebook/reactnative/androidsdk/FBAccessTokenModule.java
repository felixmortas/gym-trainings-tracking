package com.facebook.reactnative.androidsdk;

import com.facebook.AbstractC1421m;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBAccessTokenModule.NAME)
public class FBAccessTokenModule extends ReactContextBaseJavaModule {
    public static final String CHANGE_EVENT_NAME = "fbsdk.accessTokenDidChange";
    public static final String NAME = "FBAccessToken";
    private AbstractC1421m accessTokenTracker;
    private final ReactApplicationContext mReactContext;

    class a extends AbstractC1421m {
        a() {
        }

        @Override // com.facebook.AbstractC1421m
        protected void d(C1378a c1378a, C1378a c1378a2) {
            try {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) FBAccessTokenModule.this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(FBAccessTokenModule.CHANGE_EVENT_NAME, c1378a2 == null ? null : f.a(c1378a2));
            } catch (RuntimeException unused) {
            }
        }
    }

    class b implements C1378a.InterfaceC0347a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f20431a;

        b(Promise promise) {
            this.f20431a = promise;
        }

        @Override // com.facebook.C1378a.InterfaceC0347a
        public void a(C1512z c1512z) {
            this.f20431a.reject(c1512z);
        }

        @Override // com.facebook.C1378a.InterfaceC0347a
        public void b(C1378a c1378a) {
            this.f20431a.resolve(f.a(c1378a));
        }
    }

    public FBAccessTokenModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mReactContext = reactApplicationContext;
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void getCurrentAccessToken(Callback callback) {
        callback.invoke(C1378a.v() == null ? null : f.a(C1378a.v()));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        this.accessTokenTracker = new a();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        AbstractC1421m abstractC1421m = this.accessTokenTracker;
        if (abstractC1421m != null) {
            abstractC1421m.f();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        super.onCatalystInstanceDestroy();
        AbstractC1421m abstractC1421m = this.accessTokenTracker;
        if (abstractC1421m != null) {
            abstractC1421m.f();
        }
    }

    @ReactMethod
    public void refreshCurrentAccessTokenAsync(Promise promise) {
        C1378a.H(new b(promise));
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }

    @ReactMethod
    public void setCurrentAccessToken(ReadableMap readableMap) {
        C1378a.I(f.c(readableMap));
    }
}
