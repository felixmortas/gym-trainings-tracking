package com.reactnativekeyboardcontroller;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.KeyboardControllerViewManagerDelegate;
import com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyboardControllerViewManager extends ReactViewManager implements KeyboardControllerViewManagerInterface<ReactViewGroup> {
    private final p226q9.c manager = new p226q9.c();
    private final KeyboardControllerViewManagerDelegate<ReactViewGroup, KeyboardControllerViewManager> mDelegate = new KeyboardControllerViewManagerDelegate<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<ReactViewGroup> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return this.manager.b();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardControllerView";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        this.manager.c();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public ReactViewGroup createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ReactViewGroup view) {
        q.g(view, "view");
        super.onAfterUpdateTransaction(view);
        this.manager.d((p291v9.d) view);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactViewGroup root, String commandId, ReadableArray readableArray) {
        q.g(root, "root");
        q.g(commandId, "commandId");
        if (q.b(commandId, "synchronizeFocusedInputLayout")) {
            synchronizeFocusedInputLayout(root);
        } else {
            super.receiveCommand(root, commandId, readableArray);
        }
    }

    @Override // com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface
    @ReactProp(name = ViewProps.ENABLED)
    public void setEnabled(ReactViewGroup view, boolean z10) {
        q.g(view, "view");
        this.manager.e((p291v9.d) view, z10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface
    @ReactProp(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(ReactViewGroup view, boolean z10) {
        q.g(view, "view");
        this.manager.f((p291v9.d) view, z10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface
    @ReactProp(name = "preserveEdgeToEdge")
    public void setPreserveEdgeToEdge(ReactViewGroup view, boolean z10) {
        q.g(view, "view");
        this.manager.g((p291v9.d) view, z10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface
    @ReactProp(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(ReactViewGroup view, boolean z10) {
        q.g(view, "view");
        this.manager.h((p291v9.d) view, z10);
    }

    @Override // com.facebook.react.viewmanagers.KeyboardControllerViewManagerInterface
    public void synchronizeFocusedInputLayout(ReactViewGroup view) {
        q.g(view, "view");
        this.manager.i((p291v9.d) view);
    }
}
