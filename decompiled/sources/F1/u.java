package F1;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f2167o = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile J1.g f2168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f2169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f2170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J1.h f2171d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected List f2175h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0746c f2178k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f2180m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f2181n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f2172e = g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f2176i = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ReentrantReadWriteLock f2177j = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ThreadLocal f2179l = new ThreadLocal();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f2183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f2184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f2185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f2186e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f2187f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Executor f2188g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Executor f2189h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private J1.h.c f2190i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f2191j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private d f2192k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Intent f2193l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f2194m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f2195n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f2196o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private TimeUnit f2197p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final e f2198q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Set f2199r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Set f2200s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private String f2201t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private File f2202u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Callable f2203v;

        public a(Context context, Class klass, String str) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(klass, "klass");
            this.f2182a = context;
            this.f2183b = klass;
            this.f2184c = str;
            this.f2185d = new ArrayList();
            this.f2186e = new ArrayList();
            this.f2187f = new ArrayList();
            this.f2192k = d.AUTOMATIC;
            this.f2194m = true;
            this.f2196o = -1L;
            this.f2198q = new e();
            this.f2199r = new LinkedHashSet();
        }

        public a a(b callback) {
            kotlin.jvm.internal.q.g(callback, "callback");
            this.f2185d.add(callback);
            return this;
        }

        public a b(G1.b... migrations) {
            kotlin.jvm.internal.q.g(migrations, "migrations");
            if (this.f2200s == null) {
                this.f2200s = new HashSet();
            }
            for (G1.b bVar : migrations) {
                Set set = this.f2200s;
                kotlin.jvm.internal.q.d(set);
                set.add(Integer.valueOf(bVar.f3014a));
                Set set2 = this.f2200s;
                kotlin.jvm.internal.q.d(set2);
                set2.add(Integer.valueOf(bVar.f3015b));
            }
            this.f2198q.b((G1.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a c() {
            this.f2191j = true;
            return this;
        }

        public u d() {
            Executor executor = this.f2188g;
            if (executor == null && this.f2189h == null) {
                Executor executorF = p164m.c.f();
                this.f2189h = executorF;
                this.f2188g = executorF;
            } else if (executor != null && this.f2189h == null) {
                this.f2189h = executor;
            } else if (executor == null) {
                this.f2188g = this.f2189h;
            }
            Set set = this.f2200s;
            if (set != null) {
                kotlin.jvm.internal.q.d(set);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (this.f2199r.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + iIntValue).toString());
                    }
                }
            }
            J1.h.c zVar = this.f2190i;
            if (zVar == null) {
                zVar = new K1.f();
            }
            if (zVar != null) {
                if (this.f2196o > 0) {
                    if (this.f2184c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.f2196o;
                    TimeUnit timeUnit = this.f2197p;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.f2188g;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    zVar = new F1.e(zVar, new C0746c(j10, timeUnit, executor2));
                }
                String str = this.f2201t;
                if (str != null || this.f2202u != null || this.f2203v != null) {
                    if (this.f2184c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i10 = str == null ? 0 : 1;
                    File file = this.f2202u;
                    int i11 = file == null ? 0 : 1;
                    Callable callable = this.f2203v;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    zVar = new z(str, file, callable, zVar);
                }
            } else {
                zVar = null;
            }
            J1.h.c cVar = zVar;
            if (cVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = this.f2182a;
            String str2 = this.f2184c;
            e eVar = this.f2198q;
            List list = this.f2185d;
            boolean z10 = this.f2191j;
            d dVarC = this.f2192k.c(context);
            Executor executor3 = this.f2188g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.f2189h;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            F1.f fVar = new F1.f(context, str2, cVar, eVar, list, z10, dVarC, executor3, executor4, this.f2193l, this.f2194m, this.f2195n, this.f2199r, this.f2201t, this.f2202u, this.f2203v, null, this.f2186e, this.f2187f);
            u uVar = (u) t.b(this.f2183b, "_Impl");
            uVar.r(fVar);
            return uVar;
        }

        public a e() {
            this.f2194m = false;
            this.f2195n = true;
            return this;
        }

        public a f(J1.h.c cVar) {
            this.f2190i = cVar;
            return this;
        }

        public a g(Executor executor) {
            kotlin.jvm.internal.q.g(executor, "executor");
            this.f2188g = executor;
            return this;
        }
    }

    public static abstract class b {
        public void a(J1.g db2) {
            kotlin.jvm.internal.q.g(db2, "db");
        }

        public void b(J1.g db2) {
            kotlin.jvm.internal.q.g(db2, "db");
        }

        public void c(J1.g db2) {
            kotlin.jvm.internal.q.g(db2, "db");
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean b(ActivityManager activityManager) {
            return J1.c.b(activityManager);
        }

        public final d c(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            kotlin.jvm.internal.q.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return !b((ActivityManager) systemService) ? WRITE_AHEAD_LOGGING : TRUNCATE;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f2208a = new LinkedHashMap();

        private final void a(G1.b bVar) {
            int i10 = bVar.f3014a;
            int i11 = bVar.f3015b;
            Map map = this.f2208a;
            Integer numValueOf = Integer.valueOf(i10);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + bVar);
            }
            treeMap2.put(Integer.valueOf(i11), bVar);
        }

        private final List e(List list, boolean z10, int i10, int i11) {
            boolean z11;
            do {
                if (z10) {
                    if (i10 >= i11) {
                        return list;
                    }
                } else if (i10 <= i11) {
                    return list;
                }
                TreeMap treeMap = (TreeMap) this.f2208a.get(Integer.valueOf(i10));
                if (treeMap != null) {
                    Iterator it = (z10 ? treeMap.descendingKeySet() : treeMap.keySet()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        }
                        Integer targetVersion = (Integer) it.next();
                        if (!z10) {
                            kotlin.jvm.internal.q.f(targetVersion, "targetVersion");
                            int iIntValue = targetVersion.intValue();
                            if (i11 <= iIntValue && iIntValue < i10) {
                                Object obj = treeMap.get(targetVersion);
                                kotlin.jvm.internal.q.d(obj);
                                list.add(obj);
                                i10 = targetVersion.intValue();
                                z11 = true;
                                break;
                                break;
                            }
                        } else {
                            int i12 = i10 + 1;
                            kotlin.jvm.internal.q.f(targetVersion, "targetVersion");
                            int iIntValue2 = targetVersion.intValue();
                            if (i12 <= iIntValue2 && iIntValue2 <= i11) {
                                Object obj2 = treeMap.get(targetVersion);
                                kotlin.jvm.internal.q.d(obj2);
                                list.add(obj2);
                                i10 = targetVersion.intValue();
                                z11 = true;
                                break;
                            }
                        }
                    }
                } else {
                    return null;
                }
            } while (z11);
            return null;
        }

        public void b(G1.b... migrations) {
            kotlin.jvm.internal.q.g(migrations, "migrations");
            for (G1.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int i10, int i11) {
            Map mapF = f();
            if (!mapF.containsKey(Integer.valueOf(i10))) {
                return false;
            }
            Map mapH = (Map) mapF.get(Integer.valueOf(i10));
            if (mapH == null) {
                mapH = L.h();
            }
            return mapH.containsKey(Integer.valueOf(i11));
        }

        public List d(int i10, int i11) {
            if (i10 == i11) {
                return AbstractC2399p.k();
            }
            return e(new ArrayList(), i11 > i10, i10, i11);
        }

        public Map f() {
            return this.f2208a;
        }
    }

    public static abstract class f {
    }

    static final class g extends kotlin.jvm.internal.r implements Function1 {
        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(J1.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            u.this.s();
            return null;
        }
    }

    static final class h extends kotlin.jvm.internal.r implements Function1 {
        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(J1.g it) {
            kotlin.jvm.internal.q.g(it, "it");
            u.this.t();
            return null;
        }
    }

    public u() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        kotlin.jvm.internal.q.f(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f2180m = mapSynchronizedMap;
        this.f2181n = new LinkedHashMap();
    }

    private final Object C(Class cls, J1.h hVar) {
        if (cls.isInstance(hVar)) {
            return hVar;
        }
        if (hVar instanceof F1.g) {
            return C(cls, ((F1.g) hVar).getDelegate());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        c();
        J1.g writableDatabase = m().getWritableDatabase();
        l().t(writableDatabase);
        if (writableDatabase.f1()) {
            writableDatabase.L();
        } else {
            writableDatabase.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        m().getWritableDatabase().Q();
        if (q()) {
            return;
        }
        l().l();
    }

    public static /* synthetic */ Cursor y(u uVar, J1.j jVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return uVar.x(jVar, cancellationSignal);
    }

    public void A(Runnable body) {
        kotlin.jvm.internal.q.g(body, "body");
        e();
        try {
            body.run();
            B();
        } finally {
            i();
        }
    }

    public void B() {
        m().getWritableDatabase().J();
    }

    public void c() {
        if (!this.f2173f && v()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void d() {
        if (!q() && this.f2179l.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void e() {
        c();
        C0746c c0746c = this.f2178k;
        if (c0746c == null) {
            s();
        } else {
            c0746c.g(new g());
        }
    }

    public J1.k f(String sql) {
        kotlin.jvm.internal.q.g(sql, "sql");
        c();
        d();
        return m().getWritableDatabase().A0(sql);
    }

    protected abstract o g();

    protected abstract J1.h h(F1.f fVar);

    public void i() {
        C0746c c0746c = this.f2178k;
        if (c0746c == null) {
            t();
        } else {
            c0746c.g(new h());
        }
    }

    public List j(Map autoMigrationSpecs) {
        kotlin.jvm.internal.q.g(autoMigrationSpecs, "autoMigrationSpecs");
        return AbstractC2399p.k();
    }

    public final Lock k() {
        ReentrantReadWriteLock.ReadLock lock = this.f2177j.readLock();
        kotlin.jvm.internal.q.f(lock, "readWriteLock.readLock()");
        return lock;
    }

    public o l() {
        return this.f2172e;
    }

    public J1.h m() {
        J1.h hVar = this.f2171d;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.q.v("internalOpenHelper");
        return null;
    }

    public Executor n() {
        Executor executor = this.f2169b;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.q.v("internalQueryExecutor");
        return null;
    }

    public Set o() {
        return U.e();
    }

    protected Map p() {
        return L.h();
    }

    public boolean q() {
        return m().getWritableDatabase().b1();
    }

    public void r(F1.f configuration) {
        kotlin.jvm.internal.q.g(configuration, "configuration");
        this.f2171d = h(configuration);
        Set setO = o();
        BitSet bitSet = new BitSet();
        Iterator it = setO.iterator();
        while (true) {
            int i10 = -1;
            if (it.hasNext()) {
                Class cls = (Class) it.next();
                int size = configuration.f2108r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (cls.isAssignableFrom(configuration.f2108r.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.f2176i.put(cls, configuration.f2108r.get(i10));
            } else {
                int size2 = configuration.f2108r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (G1.b bVar : j(this.f2176i)) {
                    if (!configuration.f2094d.c(bVar.f3014a, bVar.f3015b)) {
                        configuration.f2094d.b(bVar);
                    }
                }
                y yVar = (y) C(y.class, m());
                if (yVar != null) {
                    yVar.d(configuration);
                }
                F1.d dVar = (F1.d) C(F1.d.class, m());
                if (dVar != null) {
                    this.f2178k = dVar.f2064b;
                    l().o(dVar.f2064b);
                }
                boolean z10 = configuration.f2097g == d.WRITE_AHEAD_LOGGING;
                m().setWriteAheadLoggingEnabled(z10);
                this.f2175h = configuration.f2095e;
                this.f2169b = configuration.f2098h;
                this.f2170c = new C(configuration.f2099i);
                this.f2173f = configuration.f2096f;
                this.f2174g = z10;
                if (configuration.f2100j != null) {
                    if (configuration.f2092b == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    l().p(configuration.f2091a, configuration.f2092b, configuration.f2100j);
                }
                Map mapP = p();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry entry : mapP.entrySet()) {
                    Class cls2 = (Class) entry.getKey();
                    for (Class cls3 : (List) entry.getValue()) {
                        int size3 = configuration.f2107q.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i13 = size3 - 1;
                            if (cls3.isAssignableFrom(configuration.f2107q.get(size3).getClass())) {
                                bitSet2.set(size3);
                                break;
                            } else {
                                if (i13 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i13;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.f2181n.put(cls3, configuration.f2107q.get(size3));
                    }
                }
                int size4 = configuration.f2107q.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i14 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException("Unexpected type converter " + configuration.f2107q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                    if (i14 < 0) {
                        return;
                    } else {
                        size4 = i14;
                    }
                }
            }
        }
    }

    protected void u(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        l().i(db2);
    }

    public final boolean v() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean w() {
        Boolean boolValueOf;
        boolean zIsOpen;
        C0746c c0746c = this.f2178k;
        if (c0746c == null) {
            J1.g gVar = this.f2168a;
            if (gVar != null) {
                zIsOpen = gVar.isOpen();
            } else {
                boolValueOf = null;
            }
            return kotlin.jvm.internal.q.b(boolValueOf, Boolean.TRUE);
        }
        zIsOpen = c0746c.l();
        boolValueOf = Boolean.valueOf(zIsOpen);
        return kotlin.jvm.internal.q.b(boolValueOf, Boolean.TRUE);
    }

    public Cursor x(J1.j query, CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.q.g(query, "query");
        c();
        d();
        return cancellationSignal != null ? m().getWritableDatabase().A(query, cancellationSignal) : m().getWritableDatabase().u0(query);
    }

    public Object z(Callable body) {
        kotlin.jvm.internal.q.g(body, "body");
        e();
        try {
            Object objCall = body.call();
            B();
            return objCall;
        } finally {
            i();
        }
    }
}
