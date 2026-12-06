package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class ReactCxxErrorHandler {
    private static Method mHandleErrorFunc;
    private static Object mObject;

    @DoNotStrip
    private static void handleError(String str) {
        if (mHandleErrorFunc != null) {
            try {
                mHandleErrorFunc.invoke(mObject, new Exception(str));
            } catch (Exception e10) {
                p298w3.a.n("ReactCxxErrorHandler", "Failed to invoke error handler function", e10);
            }
        }
    }

    @DoNotStrip
    public static void setHandleErrorFunc(Object obj, Method method) {
        mObject = obj;
        mHandleErrorFunc = method;
    }
}
