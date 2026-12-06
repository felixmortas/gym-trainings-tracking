package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {
    public static final ReactContext a(View view) {
        kotlin.jvm.internal.q.g(view, "view");
        ReactContext reactContext = UIManagerHelper.getReactContext(view);
        kotlin.jvm.internal.q.f(reactContext, "getReactContext(...)");
        return reactContext;
    }

    public static final int b(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        return UIManagerHelper.getSurfaceId(context);
    }
}
