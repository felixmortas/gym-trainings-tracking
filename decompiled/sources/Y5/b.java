package Y5;

import S5.AbstractC0905q;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f9835b = Executors.defaultThreadFactory();

    public b(String str) {
        AbstractC0905q.m(str, "Name must not be null");
        this.f9834a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f9835b.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f9834a);
        return threadNewThread;
    }
}
