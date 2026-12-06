package yc;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f38924a = new f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord record) {
        q.g(record, "record");
        e eVar = e.f38921a;
        String loggerName = record.getLoggerName();
        q.f(loggerName, "record.loggerName");
        int iB = g.b(record);
        String message = record.getMessage();
        q.f(message, "record.message");
        eVar.a(loggerName, iB, message, record.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
