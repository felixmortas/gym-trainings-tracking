package Z1;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class A implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f9968g = T1.k.i("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c f9969a = androidx.work.impl.utils.futures.c.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f9970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Y1.u f9971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.work.c f9972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final T1.g f9973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p003a2.b f9974f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f9975a;

        a(androidx.work.impl.utils.futures.c cVar) {
            this.f9975a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (A.this.f9969a.isCancelled()) {
                return;
            }
            try {
                T1.f fVar = (T1.f) this.f9975a.get();
                if (fVar == null) {
                    throw new IllegalStateException("Worker was marked important (" + A.this.f9971c.f9710c + ") but did not provide ForegroundInfo");
                }
                T1.k.e().a(A.f9968g, "Updating notification for " + A.this.f9971c.f9710c);
                A a10 = A.this;
                a10.f9969a.s(a10.f9973e.a(a10.f9970b, a10.f9972d.f(), fVar));
            } catch (Throwable th) {
                A.this.f9969a.r(th);
            }
        }
    }

    public A(Context context, Y1.u uVar, androidx.work.c cVar, T1.g gVar, p003a2.b bVar) {
        this.f9970b = context;
        this.f9971c = uVar;
        this.f9972d = cVar;
        this.f9973e = gVar;
        this.f9974f = bVar;
    }

    public static /* synthetic */ void a(A a10, androidx.work.impl.utils.futures.c cVar) {
        if (a10.f9969a.isCancelled()) {
            cVar.cancel(true);
        } else {
            cVar.s(a10.f9972d.d());
        }
    }

    public com.google.common.util.concurrent.p b() {
        return this.f9969a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f9971c.f9724q || Build.VERSION.SDK_INT >= 31) {
            this.f9969a.q(null);
            return;
        }
        final androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
        this.f9974f.a().execute(new Runnable() { // from class: Z1.z
            @Override // java.lang.Runnable
            public final void run() {
                A.a(this.f10034a, cVarU);
            }
        });
        cVarU.b(new a(cVarU), this.f9974f.a());
    }
}
