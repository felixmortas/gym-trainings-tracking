package com.reactnativekeyboardcontroller;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Map;
import kotlin.jvm.internal.q;
import p252s9.g;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyboardControllerModule extends NativeKeyboardControllerSpec {
    private final g module;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardControllerModule(ReactApplicationContext mReactContext) {
        super(mReactContext);
        q.g(mReactContext, "mReactContext");
        this.module = new g(mReactContext);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void addListener(String str) {
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void dismiss(boolean z10, boolean z11) {
        this.module.g(z10, z11);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeKeyboardControllerSpec.NAME;
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    protected Map<String, Object> getTypedExportedConstants() {
        return this.module.l();
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void preload() {
        this.module.m();
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void removeListeners(double d10) {
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setDefaultMode() {
        this.module.n();
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setFocusTo(String direction) {
        q.g(direction, "direction");
        this.module.o(direction);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setInputMode(double d10) {
        this.module.q((int) d10);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setTranslucent(boolean z10) {
        this.module.t(z10);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void viewPositionInWindow(double d10, Promise promise) {
        q.g(promise, "promise");
        this.module.u(d10, promise);
    }
}
