package U6;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class u implements p036c7.d, p036c7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8465a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f8466b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f8467c;

    u(Executor executor) {
        this.f8467c = executor;
    }

    private synchronized Set d(p036c7.a aVar) {
        throw null;
    }

    @Override // p036c7.d
    public void a(Class cls, p036c7.b bVar) {
        f(cls, this.f8467c, bVar);
    }

    void c() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f8466b;
                if (queue != null) {
                    this.f8466b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                e(null);
            }
        }
    }

    public void e(final p036c7.a aVar) {
        C.b(aVar);
        synchronized (this) {
            try {
                Queue queue = this.f8466b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry entry : d(aVar)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, aVar) { // from class: U6.t

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ Map.Entry f8464a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((p036c7.b) this.f8464a.getKey()).a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void f(Class cls, Executor executor, p036c7.b bVar) {
        try {
            C.b(cls);
            C.b(bVar);
            C.b(executor);
            if (!this.f8465a.containsKey(cls)) {
                this.f8465a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f8465a.get(cls)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
