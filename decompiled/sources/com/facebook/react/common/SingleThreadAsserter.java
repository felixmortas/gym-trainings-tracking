package com.facebook.react.common;

import kotlin.jvm.internal.q;
import p273u4.a;

/* JADX INFO: loaded from: classes.dex */
public final class SingleThreadAsserter {
    private Thread thread;

    public final void assertNow() {
        Thread threadCurrentThread = Thread.currentThread();
        if (this.thread == null) {
            this.thread = threadCurrentThread;
        }
        a.a(q.b(this.thread, threadCurrentThread));
    }
}
