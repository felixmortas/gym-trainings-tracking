package Z1;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9989e = T1.k.i("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T1.s f9990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f9991b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f9992c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f9993d = new Object();

    public interface a {
        void b(Y1.m mVar);
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D f9994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Y1.m f9995b;

        b(D d10, Y1.m mVar) {
            this.f9994a = d10;
            this.f9995b = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f9994a.f9993d) {
                try {
                    if (((b) this.f9994a.f9991b.remove(this.f9995b)) != null) {
                        a aVar = (a) this.f9994a.f9992c.remove(this.f9995b);
                        if (aVar != null) {
                            aVar.b(this.f9995b);
                        }
                    } else {
                        T1.k.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f9995b));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public D(T1.s sVar) {
        this.f9990a = sVar;
    }

    public void a(Y1.m mVar, long j10, a aVar) {
        synchronized (this.f9993d) {
            T1.k.e().a(f9989e, "Starting timer for " + mVar);
            b(mVar);
            b bVar = new b(this, mVar);
            this.f9991b.put(mVar, bVar);
            this.f9992c.put(mVar, aVar);
            this.f9990a.b(j10, bVar);
        }
    }

    public void b(Y1.m mVar) {
        synchronized (this.f9993d) {
            try {
                if (((b) this.f9991b.remove(mVar)) != null) {
                    T1.k.e().a(f9989e, "Stopping timer for " + mVar);
                    this.f9992c.remove(mVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
