package com.facebook.react.views.common;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ContextUtils {
    public static final ContextUtils INSTANCE = new ContextUtils();

    private ContextUtils() {
    }

    public static final <T> T findContextOfType(Context context, Class<? extends T> clazz) {
        Context baseContext;
        q.g(clazz, "clazz");
        Object obj = context;
        while (!clazz.isInstance(obj)) {
            if (!(obj instanceof ContextWrapper) || obj == (baseContext = obj.getBaseContext())) {
                return null;
            }
            obj = (T) baseContext;
        }
        return (T) obj;
    }
}
