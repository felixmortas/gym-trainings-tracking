package androidx.work;

import T1.f;
import android.content.Context;
import com.google.common.util.concurrent.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.work.impl.utils.futures.c f16442e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.f16442e.q(Worker.this.q());
            } catch (Throwable th) {
                Worker.this.f16442e.r(th);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f16444a;

        b(androidx.work.impl.utils.futures.c cVar) {
            this.f16444a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f16444a.q(Worker.this.r());
            } catch (Throwable th) {
                this.f16444a.r(th);
            }
        }
    }

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.c
    public p d() {
        androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
        c().execute(new b(cVarU));
        return cVarU;
    }

    @Override // androidx.work.c
    public final p o() {
        this.f16442e = androidx.work.impl.utils.futures.c.u();
        c().execute(new a());
        return this.f16442e;
    }

    public abstract c.a q();

    public f r() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }
}
