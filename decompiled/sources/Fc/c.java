package Fc;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final d f2934s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Map f2935t = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f2940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f2941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Fc.b f2942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Fc.a f2943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f2944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f2945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f2946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f2947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f2948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f2949n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f2950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f2951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f2952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f2953r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f2939d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2936a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2937b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2938c = new ConcurrentHashMap();

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0064c initialValue() {
            return new C0064c();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2955a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f2955a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2955a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2955a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2955a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2955a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: Fc.c$c, reason: collision with other inner class name */
    static final class C0064c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f2956a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        q f2959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f2960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2961f;

        C0064c() {
        }
    }

    c(d dVar) {
        this.f2953r = dVar.b();
        h hVarC = dVar.c();
        this.f2940e = hVarC;
        this.f2941f = hVarC != null ? hVarC.a(this) : null;
        this.f2942g = new Fc.b(this);
        this.f2943h = new Fc.a(this);
        List list = dVar.f2972j;
        this.f2952q = list != null ? list.size() : 0;
        this.f2944i = new p(dVar.f2972j, dVar.f2970h, dVar.f2969g);
        this.f2947l = dVar.f2963a;
        this.f2948m = dVar.f2964b;
        this.f2949n = dVar.f2965c;
        this.f2950o = dVar.f2966d;
        this.f2946k = dVar.f2967e;
        this.f2951p = dVar.f2968f;
        this.f2945j = dVar.f2971i;
    }

    static void a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    private void c(q qVar, Object obj) {
        if (obj != null) {
            o(qVar, obj, i());
        }
    }

    private void f(q qVar, Object obj, Throwable th) {
        if (!(obj instanceof n)) {
            if (this.f2946k) {
                throw new e("Invoking subscriber failed", th);
            }
            if (this.f2947l) {
                this.f2953r.a(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + qVar.f3009a.getClass(), th);
            }
            if (this.f2949n) {
                k(new n(this, th, obj, qVar.f3009a));
                return;
            }
            return;
        }
        if (this.f2947l) {
            g gVar = this.f2953r;
            Level level = Level.SEVERE;
            gVar.a(level, "SubscriberExceptionEvent subscriber " + qVar.f3009a.getClass() + " threw an exception", th);
            n nVar = (n) obj;
            this.f2953r.a(level, "Initial event " + nVar.f2989c + " caused exception in " + nVar.f2990d, nVar.f2988b);
        }
    }

    private boolean i() {
        h hVar = this.f2940e;
        return hVar == null || hVar.isMainThread();
    }

    private static List j(Class cls) {
        List arrayList;
        Map map = f2935t;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f2935t.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private void l(Object obj, C0064c c0064c) {
        boolean zM;
        Class<?> cls = obj.getClass();
        if (this.f2951p) {
            List listJ = j(cls);
            int size = listJ.size();
            zM = false;
            for (int i10 = 0; i10 < size; i10++) {
                zM |= m(obj, c0064c, (Class) listJ.get(i10));
            }
        } else {
            zM = m(obj, c0064c, cls);
        }
        if (zM) {
            return;
        }
        if (this.f2948m) {
            this.f2953r.b(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f2950o || cls == i.class || cls == n.class) {
            return;
        }
        k(new i(this, obj));
    }

    private boolean m(Object obj, C0064c c0064c, Class cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f2936a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (q qVar : copyOnWriteArrayList) {
            c0064c.f2960e = obj;
            c0064c.f2959d = qVar;
            try {
                o(qVar, obj, c0064c.f2958c);
                boolean z10 = c0064c.f2961f;
                c0064c.f2960e = null;
                c0064c.f2959d = null;
                c0064c.f2961f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th) {
                c0064c.f2960e = null;
                c0064c.f2959d = null;
                c0064c.f2961f = false;
                throw th;
            }
        }
        return true;
    }

    private void o(q qVar, Object obj, boolean z10) {
        int i10 = b.f2955a[qVar.f3010b.f2992b.ordinal()];
        if (i10 == 1) {
            h(qVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                h(qVar, obj);
                return;
            } else {
                this.f2941f.a(qVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            l lVar = this.f2941f;
            if (lVar != null) {
                lVar.a(qVar, obj);
                return;
            } else {
                h(qVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            if (z10) {
                this.f2942g.a(qVar, obj);
                return;
            } else {
                h(qVar, obj);
                return;
            }
        }
        if (i10 == 5) {
            this.f2943h.a(qVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + qVar.f3010b.f2992b);
    }

    private void r(Object obj, o oVar) {
        Class cls = oVar.f2993c;
        q qVar = new q(obj, oVar);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f2936a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f2936a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || oVar.f2994d > ((q) copyOnWriteArrayList.get(i10)).f3010b.f2994d) {
                copyOnWriteArrayList.add(i10, qVar);
                break;
            }
        }
        List arrayList = (List) this.f2937b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f2937b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (oVar.f2995e) {
            if (!this.f2951p) {
                c(qVar, this.f2938c.get(cls));
                return;
            }
            for (Map.Entry entry : this.f2938c.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    c(qVar, entry.getValue());
                }
            }
        }
    }

    ExecutorService d() {
        return this.f2945j;
    }

    public g e() {
        return this.f2953r;
    }

    void g(j jVar) {
        Object obj = jVar.f2982a;
        q qVar = jVar.f2983b;
        j.b(jVar);
        if (qVar.f3011c) {
            h(qVar, obj);
        }
    }

    void h(q qVar, Object obj) {
        try {
            qVar.f3010b.f2991a.invoke(qVar.f3009a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            f(qVar, obj, e11.getCause());
        }
    }

    public void k(Object obj) {
        C0064c c0064c = (C0064c) this.f2939d.get();
        List list = c0064c.f2956a;
        list.add(obj);
        if (c0064c.f2957b) {
            return;
        }
        c0064c.f2958c = i();
        c0064c.f2957b = true;
        if (c0064c.f2961f) {
            throw new e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                l(list.remove(0), c0064c);
            } catch (Throwable th) {
                c0064c.f2957b = false;
                c0064c.f2958c = false;
                throw th;
            }
        }
        c0064c.f2957b = false;
        c0064c.f2958c = false;
    }

    public void n(Object obj) {
        synchronized (this.f2938c) {
            this.f2938c.put(obj.getClass(), obj);
        }
        k(obj);
    }

    public void p(Object obj) {
        if (Gc.b.c() && !Gc.b.a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listA = this.f2944i.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    r(obj, (o) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object q(Class cls) {
        Object objCast;
        synchronized (this.f2938c) {
            objCast = cls.cast(this.f2938c.remove(cls));
        }
        return objCast;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f2952q + ", eventInheritance=" + this.f2951p + "]";
    }
}
