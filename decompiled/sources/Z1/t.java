package Z1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class t implements p003a2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f10019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f10020c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f10018a = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f10021d = new Object();

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f10022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f10023b;

        a(t tVar, Runnable runnable) {
            this.f10022a = tVar;
            this.f10023b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f10023b.run();
                synchronized (this.f10022a.f10021d) {
                    this.f10022a.a();
                }
            } catch (Throwable th) {
                synchronized (this.f10022a.f10021d) {
                    this.f10022a.a();
                    throw th;
                }
            }
        }
    }

    public t(Executor executor) {
        this.f10019b = executor;
    }

    @Override // p003a2.a
    public boolean O0() {
        boolean z10;
        synchronized (this.f10021d) {
            z10 = !this.f10018a.isEmpty();
        }
        return z10;
    }

    void a() {
        Runnable runnable = (Runnable) this.f10018a.poll();
        this.f10020c = runnable;
        if (runnable != null) {
            this.f10019b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f10021d) {
            try {
                this.f10018a.add(new a(this, runnable));
                if (this.f10020c == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
