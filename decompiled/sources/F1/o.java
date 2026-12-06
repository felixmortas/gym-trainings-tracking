package F1;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f2118q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String[] f2119r = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f2120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f2123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f2124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0746c f2125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f2126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f2127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile J1.k f2128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f2129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final m f2130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p177n.b f2131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private r f2132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f2133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f2134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Runnable f2135p;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(J1.g database) {
            kotlin.jvm.internal.q.g(database, "database");
            if (database.f1()) {
                database.L();
            } else {
                database.q();
            }
        }

        public final String b(String tableName, String triggerType) {
            kotlin.jvm.internal.q.g(tableName, "tableName");
            kotlin.jvm.internal.q.g(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f2136e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f2137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f2138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f2139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2140d;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            this.f2137a = new long[i10];
            this.f2138b = new boolean[i10];
            this.f2139c = new int[i10];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.f2140d) {
                        return null;
                    }
                    long[] jArr = this.f2137a;
                    int length = jArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length) {
                        int i12 = i11 + 1;
                        int i13 = 1;
                        boolean z10 = jArr[i10] > 0;
                        boolean[] zArr = this.f2138b;
                        if (z10 != zArr[i11]) {
                            int[] iArr = this.f2139c;
                            if (!z10) {
                                i13 = 2;
                            }
                            iArr[i11] = i13;
                        } else {
                            this.f2139c[i11] = 0;
                        }
                        zArr[i11] = z10;
                        i10++;
                        i11 = i12;
                    }
                    this.f2140d = false;
                    return (int[]) this.f2139c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... tableIds) {
            boolean z10;
            kotlin.jvm.internal.q.g(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.f2137a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            this.f2140d = true;
                            z10 = true;
                        }
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        public final boolean c(int... tableIds) {
            boolean z10;
            kotlin.jvm.internal.q.g(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.f2137a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            this.f2140d = true;
                            z10 = true;
                        }
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.f2138b, false);
                this.f2140d = true;
                H h10 = H.f36859a;
            }
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f2141a;

        public c(String[] tables) {
            kotlin.jvm.internal.q.g(tables, "tables");
            this.f2141a = tables;
        }

        public final String[] a() {
            return this.f2141a;
        }

        public abstract boolean b();

        public abstract void c(Set set);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f2142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f2143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f2144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f2145d;

        public d(c observer, int[] tableIds, String[] tableNames) {
            kotlin.jvm.internal.q.g(observer, "observer");
            kotlin.jvm.internal.q.g(tableIds, "tableIds");
            kotlin.jvm.internal.q.g(tableNames, "tableNames");
            this.f2142a = observer;
            this.f2143b = tableIds;
            this.f2144c = tableNames;
            this.f2145d = !(tableNames.length == 0) ? U.d(tableNames[0]) : U.e();
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        public final int[] a() {
            return this.f2143b;
        }

        public final void b(Set invalidatedTablesIds) {
            Set setE;
            kotlin.jvm.internal.q.g(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f2143b;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    Set setB = U.b();
                    int[] iArr2 = this.f2143b;
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                            setB.add(this.f2144c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    setE = U.a(setB);
                } else {
                    setE = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f2145d : U.e();
                }
            } else {
                setE = U.e();
            }
            if (setE.isEmpty()) {
                return;
            }
            this.f2142a.c(setE);
        }

        public final void c(String[] tables) {
            Set setE;
            kotlin.jvm.internal.q.g(tables, "tables");
            int length = this.f2144c.length;
            if (length == 0) {
                setE = U.e();
            } else if (length == 1) {
                int length2 = tables.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        setE = U.e();
                        break;
                    } else {
                        if (Rb.m.x(tables[i10], this.f2144c[0], true)) {
                            setE = this.f2145d;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                Set setB = U.b();
                for (String str : tables) {
                    for (String str2 : this.f2144c) {
                        if (Rb.m.x(str2, str, true)) {
                            setB.add(str2);
                        }
                    }
                }
                setE = U.a(setB);
            }
            if (setE.isEmpty()) {
                return;
            }
            this.f2142a.c(setE);
        }
    }

    public static final class e implements Runnable {
        e() {
        }

        private final Set a() throws IOException {
            o oVar = o.this;
            Set setB = U.b();
            Cursor cursorY = u.y(oVar.e(), new J1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (cursorY.moveToNext()) {
                try {
                    setB.add(Integer.valueOf(cursorY.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Gb.c.a(cursorY, th);
                        throw th2;
                    }
                }
            }
            H h10 = H.f36859a;
            Gb.c.a(cursorY, null);
            Set setA = U.a(setB);
            if (setA.isEmpty()) {
                return setA;
            }
            if (o.this.d() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            J1.k kVarD = o.this.d();
            if (kVarD == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            kVarD.x();
            return setA;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set setE;
            C0746c c0746c;
            Lock lockK = o.this.e().k();
            lockK.lock();
            try {
                try {
                    if (!o.this.c()) {
                        lockK.unlock();
                        C0746c c0746c2 = o.this.f2125f;
                        if (c0746c2 != null) {
                            c0746c2.e();
                            return;
                        }
                        return;
                    }
                    if (!o.this.g().compareAndSet(true, false)) {
                        lockK.unlock();
                        C0746c c0746c3 = o.this.f2125f;
                        if (c0746c3 != null) {
                            c0746c3.e();
                            return;
                        }
                        return;
                    }
                    if (o.this.e().q()) {
                        lockK.unlock();
                        C0746c c0746c4 = o.this.f2125f;
                        if (c0746c4 != null) {
                            c0746c4.e();
                            return;
                        }
                        return;
                    }
                    J1.g writableDatabase = o.this.e().m().getWritableDatabase();
                    writableDatabase.L();
                    try {
                        setE = a();
                        writableDatabase.J();
                        writableDatabase.Q();
                        lockK.unlock();
                        c0746c = o.this.f2125f;
                        if (c0746c != null) {
                            c0746c.e();
                        }
                        if (setE.isEmpty()) {
                            return;
                        }
                        p177n.b bVarF = o.this.f();
                        o oVar = o.this;
                        synchronized (bVarF) {
                            try {
                                Iterator it = oVar.f().iterator();
                                while (it.hasNext()) {
                                    ((d) ((Map.Entry) it.next()).getValue()).b(setE);
                                }
                                H h10 = H.f36859a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        writableDatabase.Q();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lockK.unlock();
                    C0746c c0746c5 = o.this.f2125f;
                    if (c0746c5 != null) {
                        c0746c5.e();
                    }
                    throw th3;
                }
            } catch (SQLiteException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                setE = U.e();
                lockK.unlock();
                c0746c = o.this.f2125f;
                if (c0746c != null) {
                }
            } catch (IllegalStateException e11) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
                setE = U.e();
                lockK.unlock();
                c0746c = o.this.f2125f;
                if (c0746c != null) {
                }
            }
        }
    }

    public o(u database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        String lowerCase;
        kotlin.jvm.internal.q.g(database, "database");
        kotlin.jvm.internal.q.g(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.q.g(viewTables, "viewTables");
        kotlin.jvm.internal.q.g(tableNames, "tableNames");
        this.f2120a = database;
        this.f2121b = shadowTablesMap;
        this.f2122c = viewTables;
        this.f2126g = new AtomicBoolean(false);
        this.f2129j = new b(tableNames.length);
        this.f2130k = new m(database);
        this.f2131l = new p177n.b();
        this.f2133n = new Object();
        this.f2134o = new Object();
        this.f2123d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale US = Locale.US;
            kotlin.jvm.internal.q.f(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            kotlin.jvm.internal.q.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f2123d.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.f2121b.get(tableNames[i10]);
            if (str2 != null) {
                kotlin.jvm.internal.q.f(US, "US");
                lowerCase = str2.toLowerCase(US);
                kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.f2124e = strArr;
        for (Map.Entry entry : this.f2121b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale US2 = Locale.US;
            kotlin.jvm.internal.q.f(US2, "US");
            String lowerCase3 = str3.toLowerCase(US2);
            kotlin.jvm.internal.q.f(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f2123d.containsKey(lowerCase3)) {
                String str4 = (String) entry.getKey();
                kotlin.jvm.internal.q.f(US2, "US");
                String lowerCase4 = str4.toLowerCase(US2);
                kotlin.jvm.internal.q.f(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map map = this.f2123d;
                map.put(lowerCase4, L.i(map, lowerCase3));
            }
        }
        this.f2135p = new e();
    }

    private final String[] n(String[] strArr) {
        Set setB = U.b();
        for (String str : strArr) {
            Map map = this.f2122c;
            Locale US = Locale.US;
            kotlin.jvm.internal.q.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map map2 = this.f2122c;
                kotlin.jvm.internal.q.f(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                kotlin.jvm.internal.q.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map2.get(lowerCase2);
                kotlin.jvm.internal.q.d(obj);
                setB.addAll((Collection) obj);
            } else {
                setB.add(str);
            }
        }
        Object[] array = U.a(setB).toArray(new String[0]);
        kotlin.jvm.internal.q.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    private final void q(J1.g gVar, int i10) {
        gVar.u("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f2124e[i10];
        for (String str2 : f2119r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f2118q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i10 + " AND invalidated = 0; END";
            kotlin.jvm.internal.q.f(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.u(str3);
        }
    }

    private final void r(J1.g gVar, int i10) {
        String str = this.f2124e[i10];
        for (String str2 : f2119r) {
            String str3 = "DROP TRIGGER IF EXISTS " + f2118q.b(str, str2);
            kotlin.jvm.internal.q.f(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.u(str3);
        }
    }

    public void b(c observer) {
        d dVar;
        kotlin.jvm.internal.q.g(observer, "observer");
        String[] strArrN = n(observer.a());
        ArrayList arrayList = new ArrayList(strArrN.length);
        for (String str : strArrN) {
            Map map = this.f2123d;
            Locale US = Locale.US;
            kotlin.jvm.internal.q.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] iArrE0 = AbstractC2399p.E0(arrayList);
        d dVar2 = new d(observer, iArrE0, strArrN);
        synchronized (this.f2131l) {
            dVar = (d) this.f2131l.h(observer, dVar2);
        }
        if (dVar == null && this.f2129j.b(Arrays.copyOf(iArrE0, iArrE0.length))) {
            s();
        }
    }

    public final boolean c() {
        if (!this.f2120a.w()) {
            return false;
        }
        if (!this.f2127h) {
            this.f2120a.m().getWritableDatabase();
        }
        if (this.f2127h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final J1.k d() {
        return this.f2128i;
    }

    public final u e() {
        return this.f2120a;
    }

    public final p177n.b f() {
        return this.f2131l;
    }

    public final AtomicBoolean g() {
        return this.f2126g;
    }

    public final Map h() {
        return this.f2123d;
    }

    public final void i(J1.g database) {
        kotlin.jvm.internal.q.g(database, "database");
        synchronized (this.f2134o) {
            if (this.f2127h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.u("PRAGMA temp_store = MEMORY;");
            database.u("PRAGMA recursive_triggers='ON';");
            database.u("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            t(database);
            this.f2128i = database.A0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f2127h = true;
            H h10 = H.f36859a;
        }
    }

    public final void j(String... tables) {
        kotlin.jvm.internal.q.g(tables, "tables");
        synchronized (this.f2131l) {
            try {
                for (Map.Entry entry : this.f2131l) {
                    kotlin.jvm.internal.q.f(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    d dVar = (d) entry.getValue();
                    if (!cVar.b()) {
                        dVar.c(tables);
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.f2134o) {
            this.f2127h = false;
            this.f2129j.d();
            H h10 = H.f36859a;
        }
    }

    public void l() {
        if (this.f2126g.compareAndSet(false, true)) {
            C0746c c0746c = this.f2125f;
            if (c0746c != null) {
                c0746c.j();
            }
            this.f2120a.n().execute(this.f2135p);
        }
    }

    public void m(c observer) {
        d dVar;
        kotlin.jvm.internal.q.g(observer, "observer");
        synchronized (this.f2131l) {
            dVar = (d) this.f2131l.i(observer);
        }
        if (dVar != null) {
            b bVar = this.f2129j;
            int[] iArrA = dVar.a();
            if (bVar.c(Arrays.copyOf(iArrA, iArrA.length))) {
                s();
            }
        }
    }

    public final void o(C0746c autoCloser) {
        kotlin.jvm.internal.q.g(autoCloser, "autoCloser");
        this.f2125f = autoCloser;
        autoCloser.m(new Runnable() { // from class: F1.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f2117a.k();
            }
        });
    }

    public final void p(Context context, String name, Intent serviceIntent) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(serviceIntent, "serviceIntent");
        this.f2132m = new r(context, name, serviceIntent, this, this.f2120a.n());
    }

    public final void s() {
        if (this.f2120a.w()) {
            t(this.f2120a.m().getWritableDatabase());
        }
    }

    public final void t(J1.g database) {
        kotlin.jvm.internal.q.g(database, "database");
        if (database.b1()) {
            return;
        }
        try {
            Lock lockK = this.f2120a.k();
            lockK.lock();
            try {
                synchronized (this.f2133n) {
                    int[] iArrA = this.f2129j.a();
                    if (iArrA != null) {
                        f2118q.a(database);
                        try {
                            int length = iArrA.length;
                            int i10 = 0;
                            int i11 = 0;
                            while (i10 < length) {
                                int i12 = iArrA[i10];
                                int i13 = i11 + 1;
                                if (i12 == 1) {
                                    q(database, i11);
                                } else if (i12 == 2) {
                                    r(database, i11);
                                }
                                i10++;
                                i11 = i13;
                            }
                            database.J();
                            database.Q();
                            H h10 = H.f36859a;
                        } catch (Throwable th) {
                            database.Q();
                            throw th;
                        }
                    }
                }
                lockK.unlock();
            } catch (Throwable th2) {
                lockK.unlock();
                throw th2;
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
