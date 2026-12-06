package U6;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class x implements p078f7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set f8472b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f8471a = Collections.newSetFromMap(new ConcurrentHashMap());

    x(Collection collection) {
        this.f8471a.addAll(collection);
    }

    static x b(Collection collection) {
        return new x((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator it = this.f8471a.iterator();
            while (it.hasNext()) {
                this.f8472b.add(((p078f7.b) it.next()).get());
            }
            this.f8471a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(p078f7.b bVar) {
        try {
            if (this.f8472b == null) {
                this.f8471a.add(bVar);
            } else {
                this.f8472b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p078f7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f8472b == null) {
            synchronized (this) {
                try {
                    if (this.f8472b == null) {
                        this.f8472b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f8472b);
    }
}
