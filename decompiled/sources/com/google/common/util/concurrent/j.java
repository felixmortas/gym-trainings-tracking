package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends l {

    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future f23283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i f23284b;

        a(Future future, i iVar) {
            this.f23283a = future;
            this.f23284b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Object obj = this.f23283a;
            if ((obj instanceof N6.a) && (thA = N6.b.a((N6.a) obj)) != null) {
                this.f23284b.onFailure(thA);
                return;
            }
            try {
                this.f23284b.onSuccess(j.b(this.f23283a));
            } catch (ExecutionException e10) {
                this.f23284b.onFailure(e10.getCause());
            } catch (Throwable th) {
                this.f23284b.onFailure(th);
            }
        }

        public String toString() {
            return K6.h.b(this).c(this.f23284b).toString();
        }
    }

    public static void a(p pVar, i iVar, Executor executor) {
        K6.m.j(iVar);
        pVar.b(new a(pVar, iVar), executor);
    }

    public static Object b(Future future) {
        K6.m.r(future.isDone(), "Future was expected to be done: %s", future);
        return y.a(future);
    }

    public static p c(Object obj) {
        return obj == null ? m.f23285b : new m(obj);
    }

    public static p d(p pVar, d dVar, Executor executor) {
        return c.H(pVar, dVar, executor);
    }
}
