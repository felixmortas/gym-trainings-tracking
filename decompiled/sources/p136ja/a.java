package p136ja;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class a extends ReferenceQueue implements Runnable, Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ConcurrentMap f30540a;

    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f30541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map.Entry f30542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f30543c;

        private void b() {
            while (this.f30541a.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f30541a.next();
                this.f30542b = entry;
                T t10 = ((d) entry.getKey()).get();
                this.f30543c = t10;
                if (t10 != 0) {
                    return;
                }
            }
            this.f30542b = null;
            this.f30543c = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Object obj = this.f30543c;
            if (obj == null) {
                throw new NoSuchElementException();
            }
            try {
                return new c(obj, this.f30542b);
            } finally {
                b();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30543c != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b(Iterator it) {
            this.f30541a = it;
            b();
        }
    }

    private class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f30545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map.Entry f30546b;

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f30545a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f30546b.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            obj.getClass();
            return this.f30546b.setValue(obj);
        }

        private c(Object obj, Map.Entry entry) {
            this.f30545a = obj;
            this.f30546b = entry;
        }
    }

    public static final class d extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30548a;

        d(Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f30548a = System.identityHashCode(obj);
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return ((d) obj).get() == get();
            }
            return obj.equals(this);
        }

        public int hashCode() {
            return this.f30548a;
        }

        public String toString() {
            return String.valueOf(get());
        }
    }

    protected a(ConcurrentMap concurrentMap) {
        this.f30540a = concurrentMap;
    }

    protected Object b(Object obj) {
        return null;
    }

    public void c() {
        while (true) {
            Reference referencePoll = poll();
            if (referencePoll == null) {
                return;
            } else {
                this.f30540a.remove(referencePoll);
            }
        }
    }

    public Object e(Object obj) {
        Object objPutIfAbsent;
        obj.getClass();
        Object objF = f(obj);
        try {
            Object obj2 = this.f30540a.get(objF);
            i(objF);
            if (obj2 != null) {
                return obj2;
            }
            Object objB = b(obj);
            return (objB == null || (objPutIfAbsent = this.f30540a.putIfAbsent(new d(obj, this), objB)) == null) ? objB : objPutIfAbsent;
        } catch (Throwable th) {
            i(objF);
            throw th;
        }
    }

    protected abstract Object f(Object obj);

    public Object g(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        return this.f30540a.put(new d(obj, this), obj2);
    }

    public Object h(Object obj) {
        obj.getClass();
        Object objF = f(obj);
        try {
            return this.f30540a.remove(objF);
        } finally {
            i(objF);
        }
    }

    protected abstract void i(Object obj);

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b(this.f30540a.entrySet().iterator());
    }

    public void run() {
        while (!Thread.interrupted()) {
            try {
                this.f30540a.remove(remove());
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public String toString() {
        return this.f30540a.toString();
    }
}
