package com.facebook.react.views.safeareaview;

import C.d;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.I;
import androidx.core.view.L0;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactSafeAreaView extends ViewGroup {
    private final ThemedReactContext reactContext;
    private StateWrapper stateWrapper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactSafeAreaView(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.reactContext = reactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 onAttachedToWindow$lambda$0(ReactSafeAreaView reactSafeAreaView, View view, L0 windowInsets) {
        q.g(view, "<unused var>");
        q.g(windowInsets, "windowInsets");
        d dVarF = windowInsets.f(L0.n.g() | L0.n.a());
        q.f(dVarF, "getInsets(...)");
        reactSafeAreaView.updateState(dVarF);
        return L0.f12903b;
    }

    private final void updateState(final d dVar) {
        StateWrapper stateWrapper = this.stateWrapper;
        if (stateWrapper == null) {
            ThemedReactContext themedReactContext = this.reactContext;
            themedReactContext.runOnNativeModulesQueueThread(new GuardedRunnable(themedReactContext) { // from class: com.facebook.react.views.safeareaview.ReactSafeAreaView.updateState.2
                @Override // com.facebook.react.bridge.GuardedRunnable
                public void runGuarded() {
                    UIManagerModule uIManagerModule = (UIManagerModule) ReactSafeAreaView.this.getReactContext().getReactApplicationContext().getNativeModule(UIManagerModule.class);
                    if (uIManagerModule != null) {
                        int id = ReactSafeAreaView.this.getId();
                        d dVar2 = dVar;
                        uIManagerModule.updateInsetsPadding(id, dVar2.f901b, dVar2.f900a, dVar2.f903d, dVar2.f902c);
                    }
                }
            });
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        writableNativeMap.putDouble("left", pixelUtil.pxToDp(dVar.f900a));
        writableNativeMap.putDouble("top", pixelUtil.pxToDp(dVar.f901b));
        writableNativeMap.putDouble(ViewProps.BOTTOM, pixelUtil.pxToDp(dVar.f903d));
        writableNativeMap.putDouble(ViewProps.RIGHT, pixelUtil.pxToDp(dVar.f902c));
        stateWrapper.updateState(writableNativeMap);
    }

    public final ThemedReactContext getReactContext() {
        return this.reactContext;
    }

    public final StateWrapper getStateWrapper$ReactAndroid_release() {
        return this.stateWrapper;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1099b0.B0(this, new I() { // from class: com.facebook.react.views.safeareaview.a
            @Override // androidx.core.view.I
            public final L0 b(View view, L0 l10) {
                return ReactSafeAreaView.onAttachedToWindow$lambda$0(this.f20415a, view, l10);
            }
        });
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setStateWrapper$ReactAndroid_release(StateWrapper stateWrapper) {
        this.stateWrapper = stateWrapper;
    }
}
