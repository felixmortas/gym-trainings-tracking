package p248s5;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class m implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f35643a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f35644a;

        a(Runnable runnable) {
            this.f35644a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f35644a.run();
            } catch (Exception e10) {
                p300w5.a.d("Executor", "Background execution failure.", e10);
            }
        }
    }

    m(Executor executor) {
        this.f35643a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f35643a.execute(new a(runnable));
    }
}
