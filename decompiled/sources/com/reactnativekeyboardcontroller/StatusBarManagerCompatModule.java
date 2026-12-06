package com.reactnativekeyboardcontroller;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Map;
import kotlin.jvm.internal.q;
import p265t9.f;

/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarManagerCompatModule extends NativeStatusBarManagerCompatSpec {
    private final f module;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarManagerCompatModule(ReactApplicationContext mReactContext) {
        super(mReactContext);
        q.g(mReactContext, "mReactContext");
        this.module = new f(mReactContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.module.f();
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "StatusBarManager";
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setColor(double d10, boolean z10) {
        this.module.i((int) d10, z10);
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setHidden(boolean z10) {
        this.module.l(z10);
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setStyle(String style) {
        q.g(style, "style");
        this.module.n(style);
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setTranslucent(boolean z10) {
        this.module.p(z10);
    }
}
