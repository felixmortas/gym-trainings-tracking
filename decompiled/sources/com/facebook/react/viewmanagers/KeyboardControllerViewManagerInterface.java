package com.facebook.react.viewmanagers;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface KeyboardControllerViewManagerInterface<T extends View> {
    void setEnabled(T t10, boolean z10);

    void setNavigationBarTranslucent(T t10, boolean z10);

    void setPreserveEdgeToEdge(T t10, boolean z10);

    void setStatusBarTranslucent(T t10, boolean z10);

    void synchronizeFocusedInputLayout(T t10);
}
