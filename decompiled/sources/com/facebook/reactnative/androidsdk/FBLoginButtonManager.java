package com.facebook.reactnative.androidsdk;

import F4.EnumC0751e;
import F4.EnumC0766u;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;
import io.sentry.protocol.App;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class FBLoginButtonManager extends SimpleViewManager<c> {
    public static final String REACT_CLASS = "RCTFBLoginButton";
    private final a mActivityEventListener;

    public FBLoginButtonManager(ReactApplicationContext reactApplicationContext) {
        a aVar = new a();
        this.mActivityEventListener = aVar;
        reactApplicationContext.addActivityEventListener(aVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactProp(name = "defaultAudience")
    public void setDefaultAudience(c cVar, String str) {
        EnumC0751e enumC0751eValueOf = EnumC0751e.FRIENDS;
        if (str != null) {
            enumC0751eValueOf = EnumC0751e.valueOf(str.toUpperCase(Locale.ROOT));
        }
        cVar.setDefaultAudience(enumC0751eValueOf);
    }

    @ReactProp(name = "loginBehaviorAndroid")
    public void setLoginBehavior(c cVar, String str) {
        EnumC0766u enumC0766uValueOf = EnumC0766u.NATIVE_WITH_FALLBACK;
        if (str != null) {
            enumC0766uValueOf = EnumC0766u.valueOf(str.toUpperCase(Locale.ROOT));
        }
        cVar.setLoginBehavior(enumC0766uValueOf);
    }

    @ReactProp(name = App.JsonKeys.APP_PERMISSIONS)
    public void setPermissions(c cVar, ReadableArray readableArray) {
        cVar.setPermissions(f.p(readableArray));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public c createViewInstance(ThemedReactContext themedReactContext) {
        return new c(themedReactContext, this.mActivityEventListener.a());
    }
}
