package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14041a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f14042b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f14043c = false;

    private static void b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    final void a() {
        this.f14043c = true;
        Map map = this.f14041a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f14041a.values().iterator();
                    while (it.hasNext()) {
                        b(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set set = this.f14042b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f14042b.iterator();
                    while (it2.hasNext()) {
                        b((Closeable) it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        d();
    }

    Object c(String str) {
        Object obj;
        Map map = this.f14041a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f14041a.get(str);
        }
        return obj;
    }

    protected void d() {
    }

    Object e(String str, Object obj) {
        Object obj2;
        synchronized (this.f14041a) {
            try {
                obj2 = this.f14041a.get(str);
                if (obj2 == null) {
                    this.f14041a.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f14043c) {
            b(obj);
        }
        return obj;
    }
}
