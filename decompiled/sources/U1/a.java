package U1;

import T1.k;
import T1.s;
import Y1.u;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f7829d = k.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f7830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f7831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f7832c = new HashMap();

    /* JADX INFO: renamed from: U1.a$a, reason: collision with other inner class name */
    class RunnableC0168a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f7833a;

        RunnableC0168a(u uVar) {
            this.f7833a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.e().a(a.f7829d, "Scheduling work " + this.f7833a.f9708a);
            a.this.f7830a.f(this.f7833a);
        }
    }

    public a(b bVar, s sVar) {
        this.f7830a = bVar;
        this.f7831b = sVar;
    }

    public void a(u uVar) {
        Runnable runnable = (Runnable) this.f7832c.remove(uVar.f9708a);
        if (runnable != null) {
            this.f7831b.a(runnable);
        }
        RunnableC0168a runnableC0168a = new RunnableC0168a(uVar);
        this.f7832c.put(uVar.f9708a, runnableC0168a);
        this.f7831b.b(uVar.c() - System.currentTimeMillis(), runnableC0168a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f7832c.remove(str);
        if (runnable != null) {
            this.f7831b.a(runnable);
        }
    }
}
