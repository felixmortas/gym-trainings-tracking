package p089g4;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class A implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicInteger f28352d;

    public A(int i10, String prefix, boolean z10) {
        q.g(prefix, "prefix");
        this.f28349a = i10;
        this.f28350b = prefix;
        this.f28351c = z10;
        this.f28352d = new AtomicInteger(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(A this$0, Runnable runnable) {
        q.g(this$0, "this$0");
        q.g(runnable, "$runnable");
        try {
            Process.setThreadPriority(this$0.f28349a);
        } catch (Throwable unused) {
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        String str;
        q.g(runnable, "runnable");
        Runnable runnable2 = new Runnable() { // from class: g4.z
            @Override // java.lang.Runnable
            public final void run() {
                A.b(this.f28663a, runnable);
            }
        };
        if (this.f28351c) {
            str = this.f28350b + "-" + this.f28352d.getAndIncrement();
        } else {
            str = this.f28350b;
        }
        return new Thread(runnable2, str);
    }
}
