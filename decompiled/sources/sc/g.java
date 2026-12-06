package sc;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.C2231a;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f35792f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rc.d f35795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f35796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentLinkedQueue f35797e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends rc.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // rc.a
        public long f() {
            return g.this.b(System.nanoTime());
        }
    }

    public g(rc.e taskRunner, int i10, long j10, TimeUnit timeUnit) {
        q.g(taskRunner, "taskRunner");
        q.g(timeUnit, "timeUnit");
        this.f35793a = i10;
        this.f35794b = timeUnit.toNanos(j10);
        this.f35795c = taskRunner.i();
        this.f35796d = new b(oc.e.f33510i + " ConnectionPool");
        this.f35797e = new ConcurrentLinkedQueue();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    private final int e(f fVar, long j10) {
        if (oc.e.f33509h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List listN = fVar.n();
        int i10 = 0;
        while (i10 < listN.size()) {
            Reference reference = (Reference) listN.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                q.e(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                xc.j.f38346a.g().m("A connection to " + fVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                listN.remove(i10);
                fVar.D(true);
                if (listN.isEmpty()) {
                    fVar.C(j10 - this.f35794b);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0033 A[SYNTHETIC] */
    public final boolean a(C2231a address, e call, List list, boolean z10) {
        q.g(address, "address");
        q.g(call, "call");
        for (f connection : this.f35797e) {
            q.f(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    try {
                        if (connection.v()) {
                            if (connection.t(address, list)) {
                                call.c(connection);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (connection.t(address, list)) {
                    call.c(connection);
                    return true;
                }
                H h10 = H.f36859a;
            }
        }
        return false;
    }

    public final long b(long j10) {
        int i10 = 0;
        long j11 = Long.MIN_VALUE;
        f fVar = null;
        int i11 = 0;
        for (f connection : this.f35797e) {
            q.f(connection, "connection");
            synchronized (connection) {
                if (e(connection, j10) > 0) {
                    i11++;
                } else {
                    i10++;
                    long jO = j10 - connection.o();
                    if (jO > j11) {
                        fVar = connection;
                        j11 = jO;
                    }
                    H h10 = H.f36859a;
                }
            }
        }
        long j12 = this.f35794b;
        if (j11 < j12 && i10 <= this.f35793a) {
            if (i10 > 0) {
                return j12 - j11;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        q.d(fVar);
        synchronized (fVar) {
            if (!fVar.n().isEmpty()) {
                return 0L;
            }
            if (fVar.o() + j11 != j10) {
                return 0L;
            }
            fVar.D(true);
            this.f35797e.remove(fVar);
            oc.e.n(fVar.E());
            if (this.f35797e.isEmpty()) {
                this.f35795c.a();
            }
            return 0L;
        }
    }

    public final boolean c(f connection) {
        q.g(connection, "connection");
        if (oc.e.f33509h && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.p() && this.f35793a != 0) {
            rc.d.j(this.f35795c, this.f35796d, 0L, 2, null);
            return false;
        }
        connection.D(true);
        this.f35797e.remove(connection);
        if (this.f35797e.isEmpty()) {
            this.f35795c.a();
        }
        return true;
    }

    public final void d() {
        Socket socketE;
        Iterator it = this.f35797e.iterator();
        q.f(it, "connections.iterator()");
        while (it.hasNext()) {
            f connection = (f) it.next();
            q.f(connection, "connection");
            synchronized (connection) {
                if (connection.n().isEmpty()) {
                    it.remove();
                    connection.D(true);
                    socketE = connection.E();
                } else {
                    socketE = null;
                }
            }
            if (socketE != null) {
                oc.e.n(socketE);
            }
        }
        if (this.f35797e.isEmpty()) {
            this.f35795c.a();
        }
    }

    public final void f(f connection) {
        q.g(connection, "connection");
        if (!oc.e.f33509h || Thread.holdsLock(connection)) {
            this.f35797e.add(connection);
            rc.d.j(this.f35795c, this.f35796d, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}
