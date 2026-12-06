package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public interface JavaJSExecutor {

    public interface Factory {
        JavaJSExecutor create();
    }

    public static final class ProxyExecutorException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProxyExecutorException(Throwable cause) {
            super(cause);
            kotlin.jvm.internal.q.g(cause, "cause");
        }
    }

    void close();

    @DoNotStrip
    String executeJSCall(String str, String str2);

    @DoNotStrip
    void loadBundle(String str);

    @DoNotStrip
    void setGlobalVariable(String str, String str2);
}
