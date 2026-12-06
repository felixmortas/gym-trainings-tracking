package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class LogHandlerWithMapping implements LogHandler {
    private final Function1 callback;

    public LogHandlerWithMapping(Function1 callback) {
        q.g(callback, "callback");
        this.callback = callback;
    }

    private final void invokeCallback(LogLevel logLevel, String str) {
        Function1 function1 = this.callback;
        String upperCase = logLevel.name().toUpperCase(Locale.ROOT);
        q.f(upperCase, "toUpperCase(...)");
        function1.invoke(L.k(w.a("logLevel", upperCase), w.a("message", str)));
    }

    @Override // com.revenuecat.purchases.LogHandler
    public void d(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        invokeCallback(LogLevel.DEBUG, msg);
    }

    @Override // com.revenuecat.purchases.LogHandler
    public void e(String tag, String msg, Throwable th) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        if (th != null) {
            String str = msg + ". Throwable: " + th;
            if (str != null) {
                msg = str;
            }
        }
        invokeCallback(LogLevel.ERROR, msg);
    }

    @Override // com.revenuecat.purchases.LogHandler
    public void i(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        invokeCallback(LogLevel.INFO, msg);
    }

    @Override // com.revenuecat.purchases.LogHandler
    public void v(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        invokeCallback(LogLevel.VERBOSE, msg);
    }

    @Override // com.revenuecat.purchases.LogHandler
    public void w(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        invokeCallback(LogLevel.WARN, msg);
    }
}
