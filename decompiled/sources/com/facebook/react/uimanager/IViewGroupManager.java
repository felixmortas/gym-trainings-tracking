package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: loaded from: classes2.dex */
public interface IViewGroupManager<T extends View> extends IViewManagerWithChildren {
    void addView(T t10, View view, int i10);

    View getChildAt(T t10, int i10);

    int getChildCount(T t10);

    default void removeAllViews(T parent) {
        kotlin.jvm.internal.q.g(parent, "parent");
        UiThreadUtil.assertOnUiThread();
        int childCount = getChildCount(parent);
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(parent, childCount);
            }
        }
    }

    void removeViewAt(T t10, int i10);
}
