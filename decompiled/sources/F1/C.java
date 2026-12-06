package F1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f2045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f2046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f2047d;

    public C(Executor executor) {
        kotlin.jvm.internal.q.g(executor, "executor");
        this.f2044a = executor;
        this.f2045b = new ArrayDeque();
        this.f2047d = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable command, C this$0) {
        kotlin.jvm.internal.q.g(command, "$command");
        kotlin.jvm.internal.q.g(this$0, "this$0");
        try {
            command.run();
        } finally {
            this$0.c();
        }
    }

    public final void c() {
        synchronized (this.f2047d) {
            try {
                Object objPoll = this.f2045b.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f2046c = runnable;
                if (objPoll != null) {
                    this.f2044a.execute(runnable);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        kotlin.jvm.internal.q.g(command, "command");
        synchronized (this.f2047d) {
            try {
                this.f2045b.offer(new Runnable() { // from class: F1.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        C.b(command, this);
                    }
                });
                if (this.f2046c == null) {
                    c();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
