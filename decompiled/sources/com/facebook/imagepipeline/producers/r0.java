package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class r0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19946b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f19949e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue f19948d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19947c = 0;

    private class a extends AbstractC1411t {

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.r0$a$a, reason: collision with other inner class name */
        class RunnableC0357a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f19951a;

            RunnableC0357a(Pair pair) {
                this.f19951a = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                r0 r0Var = r0.this;
                Pair pair = this.f19951a;
                r0Var.g((InterfaceC1406n) pair.first, (e0) pair.second);
            }
        }

        private void p() {
            Pair pair;
            synchronized (r0.this) {
                try {
                    pair = (Pair) r0.this.f19948d.poll();
                    if (pair == null) {
                        r0.this.f19947c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair != null) {
                r0.this.f19949e.execute(new RunnableC0357a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void f() {
            o().a();
            p();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void g(Throwable th) {
            o().onFailure(th);
            p();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void h(Object obj, int i10) {
            o().b(obj, i10);
            if (AbstractC1395c.d(i10)) {
                p();
            }
        }

        private a(InterfaceC1406n interfaceC1406n) {
            super(interfaceC1406n);
        }
    }

    public r0(int i10, Executor executor, d0 d0Var) {
        this.f19946b = i10;
        this.f19949e = (Executor) p285v3.k.g(executor);
        this.f19945a = (d0) p285v3.k.g(d0Var);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        boolean z10;
        e0Var.v().d(e0Var, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i10 = this.f19947c;
                z10 = true;
                if (i10 >= this.f19946b) {
                    this.f19948d.add(Pair.create(interfaceC1406n, e0Var));
                } else {
                    this.f19947c = i10 + 1;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        g(interfaceC1406n, e0Var);
    }

    void g(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        e0Var.v().j(e0Var, "ThrottlingProducer", null);
        this.f19945a.a(new a(interfaceC1406n), e0Var);
    }
}
