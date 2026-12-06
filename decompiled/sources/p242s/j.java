package p242s;

import java.util.Map;
import kotlin.jvm.internal.q;
import p255t.b;
import p255t.c;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f35432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f35433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35439i;

    public j(int i10) {
        this.f35431a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f35432b = new c(0, 0.75f);
        this.f35433c = new b();
    }

    private final int g(Object obj, Object obj2) {
        int iH = h(obj, obj2);
        if (iH >= 0) {
            return iH;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    protected Object a(Object key) {
        q.g(key, "key");
        return null;
    }

    protected void b(boolean z10, Object key, Object oldValue, Object obj) {
        q.g(key, "key");
        q.g(oldValue, "oldValue");
    }

    public final void c() {
        i(-1);
    }

    public final Object d(Object key) {
        Object objD;
        q.g(key, "key");
        synchronized (this.f35433c) {
            Object objA = this.f35432b.a(key);
            if (objA != null) {
                this.f35438h++;
                return objA;
            }
            this.f35439i++;
            Object objA2 = a(key);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.f35433c) {
                try {
                    this.f35436f++;
                    objD = this.f35432b.d(key, objA2);
                    if (objD != null) {
                        this.f35432b.d(key, objD);
                    } else {
                        this.f35434d += g(key, objA2);
                        H h10 = H.f36859a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, key, objA2, objD);
                return objD;
            }
            i(this.f35431a);
            return objA2;
        }
    }

    public final Object e(Object key, Object value) {
        Object objD;
        q.g(key, "key");
        q.g(value, "value");
        synchronized (this.f35433c) {
            try {
                this.f35435e++;
                this.f35434d += g(key, value);
                objD = this.f35432b.d(key, value);
                if (objD != null) {
                    this.f35434d -= g(key, objD);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, key, objD, value);
        }
        i(this.f35431a);
        return objD;
    }

    public void f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this.f35433c) {
            this.f35431a = i10;
            H h10 = H.f36859a;
        }
        i(i10);
    }

    protected int h(Object key, Object value) {
        q.g(key, "key");
        q.g(value, "value");
        return 1;
    }

    public void i(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f35433c) {
                try {
                    if (this.f35434d < 0 || (this.f35432b.c() && this.f35434d != 0)) {
                        break;
                    }
                    if (this.f35434d > i10 && !this.f35432b.c()) {
                        Map.Entry entry = (Map.Entry) AbstractC2399p.d0(this.f35432b.b());
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        this.f35432b.e(key);
                        this.f35434d -= g(key, value);
                        this.f35437g++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        synchronized (this.f35433c) {
            try {
                int i10 = this.f35438h;
                int i11 = this.f35439i + i10;
                str = "LruCache[maxSize=" + this.f35431a + ",hits=" + this.f35438h + ",misses=" + this.f35439i + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
