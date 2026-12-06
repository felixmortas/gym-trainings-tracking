package com.facebook.react.util;

import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.ReactConstants;
import kotlin.jvm.internal.q;
import p298w3.a;

/* JADX INFO: loaded from: classes2.dex */
public final class RNLog {
    public static final int ADVICE = 4;
    public static final int ERROR = 6;
    public static final RNLog INSTANCE = new RNLog();
    public static final int LOG = 2;
    public static final int MINIMUM_LEVEL_FOR_UI = 5;
    public static final int TRACE = 3;
    public static final int WARN = 5;

    private RNLog() {
    }

    public static final void a(String message) {
        q.g(message, "message");
        a.I(ReactConstants.TAG, "(ADVICE)" + message);
    }

    public static final void e(ReactContext reactContext, String message) {
        q.g(message, "message");
        INSTANCE.logInternal(reactContext, message, 6);
        a.m(ReactConstants.TAG, message);
    }

    public static final void l(String message) {
        q.g(message, "message");
        a.s(ReactConstants.TAG, message);
    }

    private final String levelToString(int i10) {
        if (i10 == 2 || i10 == 3) {
            return "log";
        }
        if (i10 == 4 || i10 == 5) {
            return LogEvent.LEVEL_WARN;
        }
        return i10 != 6 ? "none" : LogEvent.LEVEL_ERROR;
    }

    private final void logInternal(ReactContext reactContext, String str, int i10) {
        if (i10 < 5 || reactContext == null || !reactContext.hasActiveReactInstance() || str == null) {
            return;
        }
        ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook(levelToString(i10), str);
    }

    public static final void t(String message) {
        q.g(message, "message");
        a.s(ReactConstants.TAG, message);
    }

    public static final void w(ReactContext reactContext, String message) {
        q.g(message, "message");
        INSTANCE.logInternal(reactContext, message, 5);
        a.I(ReactConstants.TAG, message);
    }

    public static final void e(String message) {
        q.g(message, "message");
        a.m(ReactConstants.TAG, message);
    }
}
