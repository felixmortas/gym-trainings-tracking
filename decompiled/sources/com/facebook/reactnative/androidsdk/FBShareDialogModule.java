package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBShareDialogModule.NAME)
public class FBShareDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBShareDialog";
    private com.facebook.share.widget.e.d mShareDialogMode;
    private boolean mShouldFailOnError;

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

    public FBShareDialogModule(ReactApplicationContext reactApplicationContext, com.facebook.reactnative.androidsdk.a aVar) {
        super(reactApplicationContext, aVar);
    }

    @ReactMethod
    public void canShow(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
        } else {
            com.facebook.share.widget.e eVar = new com.facebook.share.widget.e(getCurrentActivity());
            promise.resolve(Boolean.valueOf(this.mShareDialogMode == null ? eVar.b(f.e(readableMap)) : eVar.q(f.e(readableMap), this.mShareDialogMode)));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void setMode(String str) {
        this.mShareDialogMode = com.facebook.share.widget.e.d.valueOf(str.toUpperCase(Locale.ROOT));
    }

    @ReactMethod
    public void setShouldFailOnError(boolean z10) {
        this.mShouldFailOnError = z10;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        com.facebook.share.widget.e eVar = new com.facebook.share.widget.e(getCurrentActivity());
        eVar.j(getCallbackManager(), new a(promise));
        eVar.t(this.mShouldFailOnError);
        if (this.mShareDialogMode != null) {
            eVar.u(f.e(readableMap), this.mShareDialogMode);
        } else {
            eVar.m(f.e(readableMap));
        }
    }
}
