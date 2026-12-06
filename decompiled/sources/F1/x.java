package F1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class x implements J1.j, J1.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f2220i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TreeMap f2221j = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f2223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f2225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f2226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f2227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f2228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2229h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(String query, int i10) {
            kotlin.jvm.internal.q.g(query, "query");
            TreeMap treeMap = x.f2221j;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    H h10 = H.f36859a;
                    x xVar = new x(i10, null);
                    xVar.j(query, i10);
                    return xVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                x sqliteQuery = (x) entryCeilingEntry.getValue();
                sqliteQuery.j(query, i10);
                kotlin.jvm.internal.q.f(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
        }

        public final void b() {
            TreeMap treeMap = x.f2221j;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            kotlin.jvm.internal.q.f(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i10;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ x(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static final x d(String str, int i10) {
        return f2220i.a(str, i10);
    }

    @Override // J1.i
    public void C(int i10, double d10) {
        this.f2228g[i10] = 3;
        this.f2225d[i10] = d10;
    }

    @Override // J1.i
    public void K0(int i10, long j10) {
        this.f2228g[i10] = 2;
        this.f2224c[i10] = j10;
    }

    @Override // J1.i
    public void M0(int i10, byte[] value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f2228g[i10] = 5;
        this.f2227f[i10] = value;
    }

    @Override // J1.i
    public void Z0(int i10) {
        this.f2228g[i10] = 1;
    }

    @Override // J1.j
    public String a() {
        String str = this.f2223b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // J1.j
    public void b(J1.i statement) {
        kotlin.jvm.internal.q.g(statement, "statement");
        int i10 = i();
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f2228g[i11];
            if (i12 == 1) {
                statement.Z0(i11);
            } else if (i12 == 2) {
                statement.K0(i11, this.f2224c[i11]);
            } else if (i12 == 3) {
                statement.C(i11, this.f2225d[i11]);
            } else if (i12 == 4) {
                String str = this.f2226e[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.w0(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f2227f[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.M0(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    public int i() {
        return this.f2229h;
    }

    public final void j(String query, int i10) {
        kotlin.jvm.internal.q.g(query, "query");
        this.f2223b = query;
        this.f2229h = i10;
    }

    public final void k() {
        TreeMap treeMap = f2221j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f2222a), this);
            f2220i.b();
            H h10 = H.f36859a;
        }
    }

    @Override // J1.i
    public void w0(int i10, String value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f2228g[i10] = 4;
        this.f2226e[i10] = value;
    }

    private x(int i10) {
        this.f2222a = i10;
        int i11 = i10 + 1;
        this.f2228g = new int[i11];
        this.f2224c = new long[i11];
        this.f2225d = new double[i11];
        this.f2226e = new String[i11];
        this.f2227f = new byte[i11][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
