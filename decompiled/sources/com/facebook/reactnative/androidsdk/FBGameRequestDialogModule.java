package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBGameRequestDialogModule.NAME)
public class FBGameRequestDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBGameRequestDialog";

    private class a extends e {
        public a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC1508v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Y3.a.f fVar) {
            if (this.f20458a != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString(com.amazon.a.a.o.b.f17825B, fVar.a());
                writableMapCreateMap.putArray("to", f.l(fVar.b()));
                this.f20458a.resolve(writableMapCreateMap);
                this.f20458a = null;
            }
        }
    }

    public FBGameRequestDialogModule(ReactApplicationContext reactApplicationContext, com.facebook.reactnative.androidsdk.a aVar) {
        super(reactApplicationContext, aVar);
    }

    @ReactMethod
    public void canShow(Promise promise) {
        promise.resolve(Boolean.valueOf(Y3.a.r()));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        Y3.a aVar = new Y3.a(getCurrentActivity());
        S4.c cVarD = f.d(readableMap);
        aVar.j(getCallbackManager(), new a(promise));
        aVar.m(cVarD);
    }
}
