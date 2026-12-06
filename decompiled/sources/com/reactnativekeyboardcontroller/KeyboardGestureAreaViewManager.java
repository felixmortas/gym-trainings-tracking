package com.reactnativekeyboardcontroller;

import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.KeyboardGestureAreaManagerDelegate;
import com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import kotlin.jvm.internal.q;
import p291v9.g;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyboardGestureAreaViewManager extends ReactViewManager implements KeyboardGestureAreaManagerInterface<ReactViewGroup> {
    private final p226q9.d manager = new p226q9.d();
    private final KeyboardGestureAreaManagerDelegate<ReactViewGroup, KeyboardGestureAreaViewManager> mDelegate = new KeyboardGestureAreaManagerDelegate<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<ReactViewGroup> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardGestureArea";
    }

    @Override // com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface
    @ReactProp(name = "textInputNativeID")
    public void setTextInputNativeID(ReactViewGroup view, String str) {
        q.g(view, "view");
    }

    @Override // com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface
    @ReactProp(name = "enableSwipeToDismiss")
    public void setEnableSwipeToDismiss(ReactViewGroup reactViewGroup, boolean z10) {
        p226q9.d dVar = this.manager;
        q.e(reactViewGroup, "null cannot be cast to non-null type com.reactnativekeyboardcontroller.views.KeyboardGestureAreaReactViewGroup");
        dVar.d((g) reactViewGroup, z10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface
    @ReactProp(name = "interpolator")
    public void setInterpolator(ReactViewGroup view, String str) {
        q.g(view, "view");
        p226q9.d dVar = this.manager;
        g gVar = (g) view;
        if (str == null) {
            str = "linear";
        }
        dVar.b(gVar, str);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface
    @ReactProp(name = com.amazon.device.iap.internal.c.b.as)
    public void setOffset(ReactViewGroup view, double d10) {
        q.g(view, "view");
        this.manager.c((g) view, d10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardGestureAreaManagerInterface
    @ReactProp(name = "showOnSwipeUp")
    public void setShowOnSwipeUp(ReactViewGroup view, boolean z10) {
        q.g(view, "view");
        this.manager.e((g) view, z10);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public g createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }
}
