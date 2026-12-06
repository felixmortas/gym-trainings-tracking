package p197o6;

import S5.AbstractC0905q;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static Object a(AbstractC2263i abstractC2263i) throws InterruptedException {
        AbstractC0905q.j();
        AbstractC0905q.h();
        AbstractC0905q.m(abstractC2263i, "Task must not be null");
        if (abstractC2263i.n()) {
            return f(abstractC2263i);
        }
        n nVar = new n(null);
        g(abstractC2263i, nVar);
        nVar.b();
        return f(abstractC2263i);
    }

    public static Object b(AbstractC2263i abstractC2263i, long j10, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0905q.j();
        AbstractC0905q.h();
        AbstractC0905q.m(abstractC2263i, "Task must not be null");
        AbstractC0905q.m(timeUnit, "TimeUnit must not be null");
        if (abstractC2263i.n()) {
            return f(abstractC2263i);
        }
        n nVar = new n(null);
        g(abstractC2263i, nVar);
        if (nVar.c(j10, timeUnit)) {
            return f(abstractC2263i);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static AbstractC2263i c(Executor executor, Callable callable) {
        AbstractC0905q.m(executor, "Executor must not be null");
        AbstractC0905q.m(callable, "Callback must not be null");
        H h10 = new H();
        executor.execute(new I(h10, callable));
        return h10;
    }

    public static AbstractC2263i d(Exception exc) {
        H h10 = new H();
        h10.q(exc);
        return h10;
    }

    public static AbstractC2263i e(Object obj) {
        H h10 = new H();
        h10.r(obj);
        return h10;
    }

    private static Object f(AbstractC2263i abstractC2263i) throws ExecutionException {
        if (abstractC2263i.o()) {
            return abstractC2263i.k();
        }
        if (abstractC2263i.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC2263i.j());
    }

    private static void g(AbstractC2263i abstractC2263i, o oVar) {
        Executor executor = k.f33383b;
        abstractC2263i.f(executor, oVar);
        abstractC2263i.d(executor, oVar);
        abstractC2263i.a(executor, oVar);
    }
}
