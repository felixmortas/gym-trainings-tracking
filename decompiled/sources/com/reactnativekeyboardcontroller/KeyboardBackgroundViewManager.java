package com.reactnativekeyboardcontroller;

import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.viewmanagers.KeyboardBackgroundViewManagerInterface;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyboardBackgroundViewManager extends ReactViewManager implements KeyboardBackgroundViewManagerInterface<ReactViewGroup> {
    private final p226q9.b manager = new p226q9.b();

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardBackgroundView";
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public p304w9.b createViewInstance(ThemedReactContext context) {
        q.g(context, "context");
        return this.manager.a(context);
    }
}
