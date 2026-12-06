package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBMessageDialogModule.NAME)
public class FBMessageDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBMessageDialog";
    private boolean mShouldFailOnDataError;

    private class a extends e {
        public a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC1508v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Q4.b bVar) {
            if (this.f20458a != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("postId", bVar.a());
                this.f20458a.resolve(writableMapCreateMap);
                this.f20458a = null;
            }
        }
    }

    public FBMessageDialogModule(ReactApplicationContext reactApplicationContext, com.facebook.reactnative.androidsdk.a aVar) {
        super(reactApplicationContext, aVar);
    }

    @ReactMethod
    public void canShow(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
        } else {
            promise.resolve(Boolean.valueOf(new com.facebook.share.widget.a(getCurrentActivity()).b(f.e(readableMap))));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void setShouldFailOnDataError(boolean z10) {
        this.mShouldFailOnDataError = z10;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        S4.e eVarE = f.e(readableMap);
        com.facebook.share.widget.a aVar = new com.facebook.share.widget.a(getCurrentActivity());
        aVar.t(this.mShouldFailOnDataError);
        aVar.j(getCallbackManager(), new a(promise));
        aVar.m(eVarE);
    }
}
