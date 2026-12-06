package Y5;

import S5.AbstractC0905q;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f9837b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadFactory f9838c = Executors.defaultThreadFactory();

    public c(String str) {
        AbstractC0905q.m(str, "Name must not be null");
        this.f9836a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f9838c.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f9836a + "[" + this.f9837b.getAndIncrement() + "]");
        return threadNewThread;
    }
}
