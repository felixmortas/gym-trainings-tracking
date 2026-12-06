package C2;

import S2.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f1291a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1292b = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f1293a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1294b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f1295a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVar;
            synchronized (this.f1295a) {
                aVar = (a) this.f1295a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        void b(a aVar) {
            synchronized (this.f1295a) {
                try {
                    if (this.f1295a.size() < 10) {
                        this.f1295a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = (a) this.f1291a.get(str);
                if (aVarA == null) {
                    aVarA = this.f1292b.a();
                    this.f1291a.put(str, aVarA);
                }
                aVarA.f1294b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f1293a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.d(this.f1291a.get(str));
                int i10 = aVar.f1294b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f1294b);
                }
                int i11 = i10 - 1;
                aVar.f1294b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f1291a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f1292b.b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f1293a.unlock();
    }
}
