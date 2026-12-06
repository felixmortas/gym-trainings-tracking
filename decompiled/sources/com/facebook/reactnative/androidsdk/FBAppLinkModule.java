package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.module.annotations.ReactModule;
import p286v4.Y;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBAppLinkModule.NAME)
public class FBAppLinkModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBAppLink";
    private final ReactApplicationContext mReactContext;

    class a implements m3.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f20433a;

        a(Promise promise) {
            this.f20433a = promise;
        }

        @Override // m3.a.b
        public void a(p168m3.a aVar) {
            if (aVar == null) {
                this.f20433a.resolve(null);
            } else {
                this.f20433a.resolve(aVar.g().toString());
            }
        }
    }

    public FBAppLinkModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mReactContext = reactApplicationContext;
    }

    private m3.a.b createCompletionHandler(Promise promise) {
        return new a(promise);
    }

    @ReactMethod
    public void fetchDeferredAppLink(Promise promise) {
        try {
            p168m3.a.d(this.mReactContext.getApplicationContext(), createCompletionHandler(promise));
        } catch (Exception e10) {
            promise.resolve(null);
            Y.m0(getName(), "Received error while fetching deferred app link", e10);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
