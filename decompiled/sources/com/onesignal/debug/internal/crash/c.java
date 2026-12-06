package com.onesignal.debug.internal.crash;

import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final String a(StackTraceElement[] stackTrace) {
        String string;
        StackTraceElement stackTraceElement;
        String string2;
        q.g(stackTrace, "stackTrace");
        StackTraceElement stackTraceElement2 = (StackTraceElement) AbstractC2392i.C(stackTrace);
        if (stackTraceElement2 == null || (string = stackTraceElement2.toString()) == null) {
            string = "unknown";
        }
        int length = stackTrace.length;
        int i10 = 0;
        while (true) {
            stackTraceElement = null;
            if (i10 >= length) {
                break;
            }
            StackTraceElement stackTraceElement3 = stackTrace[i10];
            String className = stackTraceElement3.getClassName();
            q.f(className, "getClassName(...)");
            if (Rb.m.I(className, "com.onesignal", false, 2, null)) {
                stackTraceElement = stackTraceElement3;
                break;
            }
            i10++;
        }
        if (stackTraceElement == null || (string2 = stackTraceElement.toString()) == null) {
            string2 = "none";
        }
        return "top=" + string + "|onesignal=" + string2;
    }

    public static final f b(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10) {
        if (!z10) {
            j14 = j15;
        }
        if (j11 - j12 > j13) {
            return f.FROZEN_PROCESS;
        }
        if (j10 <= j14) {
            return f.RESPONSIVE;
        }
        return z10 ? f.FOREGROUND_ANR : f.BACKGROUND_WARNING;
    }
}
