package rc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f35384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f35387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f35388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35389f;

    public d(e taskRunner, String name) {
        q.g(taskRunner, "taskRunner");
        q.g(name, "name");
        this.f35384a = taskRunner;
        this.f35385b = name;
        this.f35388e = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        dVar.i(aVar, j10);
    }

    public final void a() {
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f35384a) {
            try {
                if (b()) {
                    this.f35384a.h(this);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f35387d;
        if (aVar != null) {
            q.d(aVar);
            if (aVar.a()) {
                this.f35389f = true;
            }
        }
        boolean z10 = false;
        for (int size = this.f35388e.size() - 1; -1 < size; size--) {
            if (((a) this.f35388e.get(size)).a()) {
                a aVar2 = (a) this.f35388e.get(size);
                if (e.f35390h.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.f35388e.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final a c() {
        return this.f35387d;
    }

    public final boolean d() {
        return this.f35389f;
    }

    public final List e() {
        return this.f35388e;
    }

    public final String f() {
        return this.f35385b;
    }

    public final boolean g() {
        return this.f35386c;
    }

    public final e h() {
        return this.f35384a;
    }

    public final void i(a task, long j10) {
        q.g(task, "task");
        synchronized (this.f35384a) {
            if (!this.f35386c) {
                if (k(task, j10, false)) {
                    this.f35384a.h(this);
                }
                H h10 = H.f36859a;
            } else if (task.a()) {
                if (e.f35390h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f35390h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a task, long j10, boolean z10) {
        String str;
        q.g(task, "task");
        task.e(this);
        long jB = this.f35384a.g().b();
        long j11 = jB + j10;
        int iIndexOf = this.f35388e.indexOf(task);
        if (iIndexOf != -1) {
            if (task.c() <= j11) {
                if (e.f35390h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "already scheduled");
                }
                return false;
            }
            this.f35388e.remove(iIndexOf);
        }
        task.g(j11);
        if (e.f35390h.a().isLoggable(Level.FINE)) {
            if (z10) {
                str = "run again after " + b.b(j11 - jB);
            } else {
                str = "scheduled after " + b.b(j11 - jB);
            }
            b.c(task, this, str);
        }
        Iterator it = this.f35388e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).c() - jB > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f35388e.size();
        }
        this.f35388e.add(size, task);
        return size == 0;
    }

    public final void l(a aVar) {
        this.f35387d = aVar;
    }

    public final void m(boolean z10) {
        this.f35389f = z10;
    }

    public final void n() {
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f35384a) {
            try {
                this.f35386c = true;
                if (b()) {
                    this.f35384a.h(this);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f35385b;
    }
}
