package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
abstract class c extends f.a implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    p f23278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Object f23279i;

    private static final class a extends c {
        a(p pVar, d dVar) {
            super(pVar, dVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.c
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public p I(d dVar, Object obj) {
            p pVarApply = dVar.apply(obj);
            K6.m.l(pVarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", dVar);
            return pVarApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.c
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public void J(p pVar) {
            F(pVar);
        }
    }

    c(p pVar, Object obj) {
        this.f23278h = (p) K6.m.j(pVar);
        this.f23279i = K6.m.j(obj);
    }

    static p H(p pVar, d dVar, Executor executor) {
        K6.m.j(executor);
        a aVar = new a(pVar, dVar);
        pVar.b(aVar, s.c(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.a
    protected String A() {
        String str;
        p pVar = this.f23278h;
        Object obj = this.f23279i;
        String strA = super.A();
        if (pVar != null) {
            str = "inputFuture=[" + pVar + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + "]";
        }
        if (strA == null) {
            return null;
        }
        return str + strA;
    }

    abstract Object I(Object obj, Object obj2);

    abstract void J(Object obj);

    @Override // com.google.common.util.concurrent.a
    protected final void o() {
        z(this.f23278h);
        this.f23278h = null;
        this.f23279i = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f23278h;
        Object obj = this.f23279i;
        if ((isCancelled() | (pVar == null)) || (obj == null)) {
            return;
        }
        this.f23278h = null;
        if (pVar.isCancelled()) {
            F(pVar);
            return;
        }
        try {
            try {
                Object objI = I(obj, j.b(pVar));
                this.f23279i = null;
                J(objI);
            } catch (Throwable th) {
                try {
                    v.a(th);
                    E(th);
                } finally {
                    this.f23279i = null;
                }
            }
        } catch (Error e10) {
            E(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            E(e11.getCause());
        } catch (Exception e12) {
            E(e12);
        }
    }
}
