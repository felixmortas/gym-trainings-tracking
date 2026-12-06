package com.reactnativekeyboardcontroller;

import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.KeyboardToolbarGroupViewManagerDelegate;
import com.facebook.react.viewmanagers.KeyboardToolbarGroupViewManagerInterface;
import kotlin.jvm.internal.q;
import p226q9.e;
import p291v9.i;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyboardToolbarGroupViewManager extends ViewGroupManager<i> implements KeyboardToolbarGroupViewManagerInterface<i> {
    private final e manager = new e();
    private final KeyboardToolbarGroupViewManagerDelegate<i, KeyboardToolbarGroupViewManager> mDelegate = new KeyboardToolbarGroupViewManagerDelegate<>(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<i> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardToolbarGroupView";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public i createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }
}
