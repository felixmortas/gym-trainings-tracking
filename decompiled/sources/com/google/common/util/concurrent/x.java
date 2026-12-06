package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes2.dex */
class x extends f.a implements RunnableFuture {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile n f23300h;

    private final class a extends n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callable f23301c;

        a(Callable callable) {
            this.f23301c = (Callable) K6.m.j(callable);
        }

        @Override // com.google.common.util.concurrent.n
        void a(Throwable th) {
            x.this.E(th);
        }

        @Override // com.google.common.util.concurrent.n
        void b(Object obj) {
            x.this.D(obj);
        }

        @Override // com.google.common.util.concurrent.n
        final boolean d() {
            return x.this.isDone();
        }

        @Override // com.google.common.util.concurrent.n
        Object e() {
            return this.f23301c.call();
        }

        @Override // com.google.common.util.concurrent.n
        String f() {
            return this.f23301c.toString();
        }
    }

    x(Callable callable) {
        this.f23300h = new a(callable);
    }

    static x H(Runnable runnable, Object obj) {
        return new x(Executors.callable(runnable, obj));
    }

    static x I(Callable callable) {
        return new x(callable);
    }

    @Override // com.google.common.util.concurrent.a
    protected String A() {
        n nVar = this.f23300h;
        if (nVar == null) {
            return super.A();
        }
        return "task=[" + nVar + "]";
    }

    @Override // com.google.common.util.concurrent.a
    protected void o() {
        n nVar;
        super.o();
        if (G() && (nVar = this.f23300h) != null) {
            nVar.c();
        }
        this.f23300h = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        n nVar = this.f23300h;
        if (nVar != null) {
            nVar.run();
        }
        this.f23300h = null;
    }
}
