package com.facebook.reactnative.androidsdk;

import F4.E;
import F4.EnumC0751e;
import F4.EnumC0766u;
import F4.G;
import android.app.Activity;
import com.facebook.C1378a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBLoginManagerModule.NAME)
public class FBLoginManagerModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBLoginManager";

    private class a extends e {
        public a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC1508v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(G g10) {
            if (this.f20458a != null) {
                C1378a.I(g10.a());
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("isCancelled", false);
                writableMapCreateMap.putArray("grantedPermissions", FBLoginManagerModule.this.setToWritableArray(g10.c()));
                writableMapCreateMap.putArray("declinedPermissions", FBLoginManagerModule.this.setToWritableArray(g10.b()));
                this.f20458a.resolve(writableMapCreateMap);
                this.f20458a = null;
            }
        }
    }

    public FBLoginManagerModule(ReactApplicationContext reactApplicationContext, com.facebook.reactnative.androidsdk.a aVar) {
        super(reactApplicationContext, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableArray setToWritableArray(Set<String> set) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        return writableArrayCreateArray;
    }

    @ReactMethod
    public void getDefaultAudience(Promise promise) {
        promise.resolve(E.o().m().name().toLowerCase(Locale.ROOT));
    }

    @ReactMethod
    public void getLoginBehavior(Promise promise) {
        promise.resolve(E.o().p().name().toLowerCase(Locale.ROOT));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void logInWithPermissions(ReadableArray readableArray, Promise promise) {
        E eO = E.o();
        eO.C(getCallbackManager(), new a(promise));
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            eO.s(currentActivity, f.p(readableArray));
        }
    }

    @ReactMethod
    public void logOut() {
        E.o().x();
    }

    @ReactMethod
    public void reauthorizeDataAccess(Promise promise) {
        E eO = E.o();
        eO.C(getCallbackManager(), new a(promise));
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            eO.B(currentActivity);
        }
    }

    @ReactMethod
    public void setDefaultAudience(String str) {
        E.o().G(EnumC0751e.valueOf(str.toUpperCase(Locale.ROOT)));
    }

    @ReactMethod
    public void setLoginBehavior(String str) {
        E.o().J(EnumC0766u.valueOf(str.toUpperCase(Locale.ROOT)));
    }
}
