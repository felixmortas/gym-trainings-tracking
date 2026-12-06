package androidx.work.impl.workers;

import T1.k;
import V1.e;
import X1.n;
import Y1.u;
import Y1.v;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.E;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.p;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class ConstraintTrackingWorker extends c implements V1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WorkerParameters f16748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f16749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f16750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f16751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f16752i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        q.g(appContext, "appContext");
        q.g(workerParameters, "workerParameters");
        this.f16748e = workerParameters;
        this.f16749f = new Object();
        this.f16751h = androidx.work.impl.utils.futures.c.u();
    }

    private final void s() {
        if (this.f16751h.isCancelled()) {
            return;
        }
        String strN = g().n("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        k kVarE = k.e();
        q.f(kVarE, "get()");
        if (strN == null || strN.length() == 0) {
            kVarE.c(p017b2.c.f16825a, "No worker to delegate to.");
            androidx.work.impl.utils.futures.c future = this.f16751h;
            q.f(future, "future");
            p017b2.c.d(future);
            return;
        }
        c cVarB = j().b(b(), strN, this.f16748e);
        this.f16752i = cVarB;
        if (cVarB == null) {
            kVarE.a(p017b2.c.f16825a, "No worker to delegate to.");
            androidx.work.impl.utils.futures.c future2 = this.f16751h;
            q.f(future2, "future");
            p017b2.c.d(future2);
            return;
        }
        E eQ = E.q(b());
        q.f(eQ, "getInstance(applicationContext)");
        v vVarJ = eQ.v().J();
        String string = f().toString();
        q.f(string, "id.toString()");
        u uVarI = vVarJ.i(string);
        if (uVarI == null) {
            androidx.work.impl.utils.futures.c future3 = this.f16751h;
            q.f(future3, "future");
            p017b2.c.d(future3);
            return;
        }
        n nVarU = eQ.u();
        q.f(nVarU, "workManagerImpl.trackers");
        e eVar = new e(nVarU, this);
        eVar.a(AbstractC2399p.e(uVarI));
        String string2 = f().toString();
        q.f(string2, "id.toString()");
        if (!eVar.d(string2)) {
            kVarE.a(p017b2.c.f16825a, "Constraints not met for delegate " + strN + ". Requesting retry.");
            androidx.work.impl.utils.futures.c future4 = this.f16751h;
            q.f(future4, "future");
            p017b2.c.e(future4);
            return;
        }
        kVarE.a(p017b2.c.f16825a, "Constraints met for delegate " + strN);
        try {
            c cVar = this.f16752i;
            q.d(cVar);
            final p pVarO = cVar.o();
            q.f(pVarO, "delegate!!.startWork()");
            pVarO.b(new Runnable() { // from class: b2.b
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintTrackingWorker.t(this.f16823a, pVarO);
                }
            }, c());
        } catch (Throwable th) {
            kVarE.b(p017b2.c.f16825a, "Delegated worker " + strN + " threw exception in startWork.", th);
            synchronized (this.f16749f) {
                try {
                    if (!this.f16750g) {
                        androidx.work.impl.utils.futures.c future5 = this.f16751h;
                        q.f(future5, "future");
                        p017b2.c.d(future5);
                    } else {
                        kVarE.a(p017b2.c.f16825a, "Constraints were unmet, Retrying.");
                        androidx.work.impl.utils.futures.c future6 = this.f16751h;
                        q.f(future6, "future");
                        p017b2.c.e(future6);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(ConstraintTrackingWorker this$0, p innerFuture) {
        q.g(this$0, "this$0");
        q.g(innerFuture, "$innerFuture");
        synchronized (this$0.f16749f) {
            try {
                if (this$0.f16750g) {
                    androidx.work.impl.utils.futures.c future = this$0.f16751h;
                    q.f(future, "future");
                    p017b2.c.e(future);
                } else {
                    this$0.f16751h.s(innerFuture);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(ConstraintTrackingWorker this$0) {
        q.g(this$0, "this$0");
        this$0.s();
    }

    @Override // V1.c
    public void a(List workSpecs) {
        q.g(workSpecs, "workSpecs");
        k.e().a(p017b2.c.f16825a, "Constraints changed for " + workSpecs);
        synchronized (this.f16749f) {
            this.f16750g = true;
            H h10 = H.f36859a;
        }
    }

    @Override // V1.c
    public void e(List workSpecs) {
        q.g(workSpecs, "workSpecs");
    }

    @Override // androidx.work.c
    public void m() {
        super.m();
        c cVar = this.f16752i;
        if (cVar == null || cVar.k()) {
            return;
        }
        cVar.p();
    }

    @Override // androidx.work.c
    public p o() {
        c().execute(new Runnable() { // from class: b2.a
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.u(this.f16822a);
            }
        });
        androidx.work.impl.utils.futures.c future = this.f16751h;
        q.f(future, "future");
        return future;
    }
}
