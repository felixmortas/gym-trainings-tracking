package com.reactcommunity.rndatetimepicker;

import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.I;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialTimePickerModule extends NativeModuleMaterialTimePickerSpec {
    public static final Companion Companion = new Companion(null);
    public static final String NAME = "RNCMaterialTimePicker";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTimePickerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$0(ReadableMap readableMap, Promise promise, I i10, MaterialTimePickerModule materialTimePickerModule) {
        Bundle bundleCreateTimePickerArguments = Common.createTimePickerArguments(readableMap);
        q.d(bundleCreateTimePickerArguments);
        ReactApplicationContext reactApplicationContext = materialTimePickerModule.getReactApplicationContext();
        q.f(reactApplicationContext, "getReactApplicationContext(...)");
        new RNMaterialTimePicker(bundleCreateTimePickerArguments, promise, i10, reactApplicationContext).open();
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleMaterialTimePickerSpec
    public void dismiss(Promise promise) {
        Common.dismissDialog((AbstractActivityC1191u) getCurrentActivity(), "RNCMaterialTimePicker", promise);
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleMaterialTimePickerSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCMaterialTimePicker";
    }

    @Override // com.reactcommunity.rndatetimepicker.NativeModuleMaterialTimePickerSpec
    public void open(final ReadableMap params, final Promise promise) {
        q.g(params, "params");
        q.g(promise, "promise");
        AbstractActivityC1191u abstractActivityC1191u = (AbstractActivityC1191u) getCurrentActivity();
        if (abstractActivityC1191u == null) {
            promise.reject(RNConstants.ERROR_NO_ACTIVITY, "Tried to open a MaterialTimePicker dialog while not attached to an Activity");
        }
        q.d(abstractActivityC1191u);
        final I supportFragmentManager = abstractActivityC1191u.getSupportFragmentManager();
        q.f(supportFragmentManager, "getSupportFragmentManager(...)");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.reactcommunity.rndatetimepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                MaterialTimePickerModule.open$lambda$0(params, promise, supportFragmentManager, this);
            }
        });
    }
}
