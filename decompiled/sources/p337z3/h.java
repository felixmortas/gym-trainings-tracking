package p337z3;

import java.util.IdentityHashMap;
import java.util.Map;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f39125d = new IdentityHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f39126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39127b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f39128c;

    public static class a extends RuntimeException {
        public a() {
            super("Null shared reference");
        }
    }

    public h(Object obj, g gVar, boolean z10) {
        this.f39126a = k.g(obj);
        this.f39128c = gVar;
        if (z10) {
            a(obj);
        }
    }

    private static void a(Object obj) {
        Map map = f39125d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized int c() {
        int i10;
        e();
        k.b(Boolean.valueOf(this.f39127b > 0));
        i10 = this.f39127b - 1;
        this.f39127b = i10;
        return i10;
    }

    private void e() {
        if (!h(this)) {
            throw new a();
        }
    }

    public static boolean h(h hVar) {
        return hVar != null && hVar.g();
    }

    private static void i(Object obj) {
        Map map = f39125d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    p298w3.a.O("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                } else if (num.intValue() == 1) {
                    map.remove(obj);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void b() {
        e();
        this.f39127b++;
    }

    public void d() {
        Object obj;
        if (c() == 0) {
            synchronized (this) {
                obj = this.f39126a;
                this.f39126a = null;
            }
            if (obj != null) {
                g gVar = this.f39128c;
                if (gVar != null) {
                    gVar.release(obj);
                }
                i(obj);
            }
        }
    }

    public synchronized Object f() {
        return this.f39126a;
    }

    public synchronized boolean g() {
        return this.f39127b > 0;
    }
}
