package com.onesignal.otel.crash;

import Rb.m;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final boolean a(Throwable throwable) {
        q.g(throwable, "throwable");
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        q.f(stackTrace, "getStackTrace(...)");
        return b(stackTrace);
    }

    public static final boolean b(StackTraceElement[] stackTrace) {
        q.g(stackTrace, "stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            q.f(className, "getClassName(...)");
            if (m.I(className, "com.onesignal", false, 2, null)) {
                return true;
            }
        }
        return false;
    }
}
