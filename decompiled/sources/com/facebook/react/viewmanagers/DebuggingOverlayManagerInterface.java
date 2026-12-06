package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: loaded from: classes2.dex */
public interface DebuggingOverlayManagerInterface<T extends View> {
    void clearElementsHighlights(T t10);

    void highlightElements(T t10, ReadableArray readableArray);

    void highlightTraceUpdates(T t10, ReadableArray readableArray);
}
