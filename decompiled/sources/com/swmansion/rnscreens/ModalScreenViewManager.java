package com.swmansion.rnscreens;

import com.facebook.react.module.annotations.ReactModule;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = ModalScreenViewManager.REACT_CLASS)
public final class ModalScreenViewManager extends ScreenViewManager {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSModalScreen";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.swmansion.rnscreens.ScreenViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }
}
