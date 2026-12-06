package B2;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements B2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f687a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f688b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f689c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f690d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f692f;

    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f695c;

        a(b bVar) {
            this.f693a = bVar;
        }

        @Override // B2.l
        public void a() {
            this.f693a.c(this);
        }

        void b(int i10, Class cls) {
            this.f694b = i10;
            this.f695c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f694b == aVar.f694b && this.f695c == aVar.f695c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f694b * 31;
            Class cls = this.f695c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f694b + "array=" + this.f695c + '}';
        }
    }

    private static final class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // B2.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, Class cls) {
            a aVar = (a) b();
            aVar.b(i10, cls);
            return aVar;
        }
    }

    public i(int i10) {
        this.f691e = i10;
    }

    private void g(int i10, Class cls) {
        NavigableMap navigableMapN = n(cls);
        Integer num = (Integer) navigableMapN.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapN.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapN.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    private void h() {
        i(this.f691e);
    }

    private void i(int i10) {
        while (this.f692f > i10) {
            Object objF = this.f687a.f();
            S2.k.d(objF);
            B2.a aVarJ = j(objF);
            this.f692f -= aVarJ.d(objF) * aVarJ.c();
            g(aVarJ.d(objF), objF.getClass());
            if (Log.isLoggable(aVarJ.b(), 2)) {
                Log.v(aVarJ.b(), "evicted: " + aVarJ.d(objF));
            }
        }
    }

    private B2.a j(Object obj) {
        return k(obj.getClass());
    }

    private B2.a k(Class cls) {
        B2.a fVar;
        B2.a aVar = (B2.a) this.f690d.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            fVar = new f();
        }
        this.f690d.put(cls, fVar);
        return fVar;
    }

    private Object l(a aVar) {
        return this.f687a.a(aVar);
    }

    private Object m(a aVar, Class cls) {
        B2.a aVarK = k(cls);
        Object objL = l(aVar);
        if (objL != null) {
            this.f692f -= aVarK.d(objL) * aVarK.c();
            g(aVarK.d(objL), cls);
        }
        if (objL != null) {
            return objL;
        }
        if (Log.isLoggable(aVarK.b(), 2)) {
            Log.v(aVarK.b(), "Allocated " + aVar.f694b + " bytes");
        }
        return aVarK.newArray(aVar.f694b);
    }

    private NavigableMap n(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f689c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f689c.put(cls, treeMap);
        return treeMap;
    }

    private boolean o() {
        int i10 = this.f692f;
        return i10 == 0 || this.f691e / i10 >= 2;
    }

    private boolean p(int i10) {
        return i10 <= this.f691e / 2;
    }

    private boolean q(int i10, Integer num) {
        if (num != null) {
            return o() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // B2.b
    public synchronized void a(int i10) {
        try {
            if (i10 >= 40) {
                b();
            } else if (i10 >= 20 || i10 == 15) {
                i(this.f691e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // B2.b
    public synchronized void b() {
        i(0);
    }

    @Override // B2.b
    public synchronized void c(Object obj) {
        Class<?> cls = obj.getClass();
        B2.a aVarK = k(cls);
        int iD = aVarK.d(obj);
        int iC = aVarK.c() * iD;
        if (p(iC)) {
            a aVarE = this.f688b.e(iD, cls);
            this.f687a.d(aVarE, obj);
            NavigableMap navigableMapN = n(cls);
            Integer num = (Integer) navigableMapN.get(Integer.valueOf(aVarE.f694b));
            Integer numValueOf = Integer.valueOf(aVarE.f694b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapN.put(numValueOf, Integer.valueOf(iIntValue));
            this.f692f += iC;
            h();
        }
    }

    @Override // B2.b
    public synchronized Object d(int i10, Class cls) {
        Integer num;
        try {
            num = (Integer) n(cls).ceilingKey(Integer.valueOf(i10));
        } catch (Throwable th) {
            throw th;
        }
        return m(q(i10, num) ? this.f688b.e(num.intValue(), cls) : this.f688b.e(i10, cls), cls);
    }

    @Override // B2.b
    public synchronized Object e(int i10, Class cls) {
        return m(this.f688b.e(i10, cls), cls);
    }

    @Override // B2.b
    public void f(Object obj, Class cls) {
        c(obj);
    }
}
