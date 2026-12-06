package com.facebook.react.uimanager.common;

import android.view.View;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewUtil {
    public static final ViewUtil INSTANCE = new ViewUtil();
    public static final int NO_SURFACE_ID = -1;

    private ViewUtil() {
    }

    public static final int getUIManagerType(int i10) {
        return i10 % 2 == 0 ? 2 : 1;
    }

    public static final boolean isRootTag(int i10) {
        return i10 % 10 == 1;
    }

    public static final int getUIManagerType(View view) {
        q.g(view, "view");
        return getUIManagerType(view.getId());
    }

    public static final int getUIManagerType(int i10, int i11) {
        int i12 = i11 == -1 ? 1 : 2;
        if (i12 == 1 && !isRootTag(i10) && i10 % 2 == 0) {
            return 2;
        }
        return i12;
    }
}
