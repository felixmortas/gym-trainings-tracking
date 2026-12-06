package com.facebook.react.viewmanagers;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface KeyboardGestureAreaManagerInterface<T extends View> {
    void setEnableSwipeToDismiss(T t10, boolean z10);

    void setInterpolator(T t10, String str);

    void setOffset(T t10, double d10);

    void setShowOnSwipeUp(T t10, boolean z10);

    void setTextInputNativeID(T t10, String str);
}
