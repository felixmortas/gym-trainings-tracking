package p286v4;

import com.facebook.M;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f36461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CountDownLatch f36462b;

    public I(final Callable callable) {
        q.g(callable, "callable");
        this.f36462b = new CountDownLatch(1);
        M.u().execute(new FutureTask(new Callable() { // from class: v4.H
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return I.b(this.f36459a, callable);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b(I this$0, Callable callable) {
        q.g(this$0, "this$0");
        q.g(callable, "$callable");
        try {
            this$0.f36461a = callable.call();
        } finally {
            CountDownLatch countDownLatch = this$0.f36462b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
