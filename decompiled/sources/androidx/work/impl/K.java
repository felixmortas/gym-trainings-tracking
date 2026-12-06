package androidx.work.impl;

import Y1.InterfaceC1033b;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class K implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f16536s = T1.k.i("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f16537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f16539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkerParameters.a f16540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Y1.u f16541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.work.c f16542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    p003a2.b f16543g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.a f16545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.work.impl.foreground.a f16546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkDatabase f16547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Y1.v f16548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InterfaceC1033b f16549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f16550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f16551o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f16554r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.work.c.a f16544h = androidx.work.c.a.a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    androidx.work.impl.utils.futures.c f16552p = androidx.work.impl.utils.futures.c.u();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c f16553q = androidx.work.impl.utils.futures.c.u();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.p f16555a;

        a(com.google.common.util.concurrent.p pVar) {
            this.f16555a = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (K.this.f16553q.isCancelled()) {
                return;
            }
            try {
                this.f16555a.get();
                T1.k.e().a(K.f16536s, "Starting work for " + K.this.f16541e.f9710c);
                K k10 = K.this;
                k10.f16553q.s(k10.f16542f.o());
            } catch (Throwable th) {
                K.this.f16553q.r(th);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16557a;

        b(String str) {
            this.f16557a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    androidx.work.c.a aVar = (androidx.work.c.a) K.this.f16553q.get();
                    if (aVar == null) {
                        T1.k.e().c(K.f16536s, K.this.f16541e.f9710c + " returned a null result. Treating it as a failure.");
                    } else {
                        T1.k.e().a(K.f16536s, K.this.f16541e.f9710c + " returned a " + aVar + ".");
                        K.this.f16544h = aVar;
                    }
                    K.this.i();
                } catch (InterruptedException e10) {
                    e = e10;
                    T1.k.e().d(K.f16536s, this.f16557a + " failed because it threw an exception/error", e);
                    K.this.i();
                } catch (CancellationException e11) {
                    T1.k.e().g(K.f16536s, this.f16557a + " was cancelled", e11);
                    K.this.i();
                } catch (ExecutionException e12) {
                    e = e12;
                    T1.k.e().d(K.f16536s, this.f16557a + " failed because it threw an exception/error", e);
                    K.this.i();
                }
            } catch (Throwable th) {
                K.this.i();
                throw th;
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f16559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.work.c f16560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.work.impl.foreground.a f16561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p003a2.b f16562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f16563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WorkDatabase f16564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Y1.u f16565g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List f16566h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List f16567i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        WorkerParameters.a f16568j = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, p003a2.b bVar, androidx.work.impl.foreground.a aVar2, WorkDatabase workDatabase, Y1.u uVar, List list) {
            this.f16559a = context.getApplicationContext();
            this.f16562d = bVar;
            this.f16561c = aVar2;
            this.f16563e = aVar;
            this.f16564f = workDatabase;
            this.f16565g = uVar;
            this.f16567i = list;
        }

        public K b() {
            return new K(this);
        }

        public c c(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f16568j = aVar;
            }
            return this;
        }

        public c d(List list) {
            this.f16566h = list;
            return this;
        }
    }

    K(c cVar) {
        this.f16537a = cVar.f16559a;
        this.f16543g = cVar.f16562d;
        this.f16546j = cVar.f16561c;
        Y1.u uVar = cVar.f16565g;
        this.f16541e = uVar;
        this.f16538b = uVar.f9708a;
        this.f16539c = cVar.f16566h;
        this.f16540d = cVar.f16568j;
        this.f16542f = cVar.f16560b;
        this.f16545i = cVar.f16563e;
        WorkDatabase workDatabase = cVar.f16564f;
        this.f16547k = workDatabase;
        this.f16548l = workDatabase.J();
        this.f16549m = this.f16547k.E();
        this.f16550n = cVar.f16567i;
    }

    public static /* synthetic */ void a(K k10, com.google.common.util.concurrent.p pVar) {
        if (k10.f16553q.isCancelled()) {
            pVar.cancel(true);
        }
    }

    private String b(List list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f16538b);
        sb2.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void f(androidx.work.c.a aVar) {
        if (aVar instanceof androidx.work.c.a.C0291c) {
            T1.k.e().f(f16536s, "Worker result SUCCESS for " + this.f16551o);
            if (this.f16541e.j()) {
                k();
                return;
            } else {
                p();
                return;
            }
        }
        if (aVar instanceof androidx.work.c.a.b) {
            T1.k.e().f(f16536s, "Worker result RETRY for " + this.f16551o);
            j();
            return;
        }
        T1.k.e().f(f16536s, "Worker result FAILURE for " + this.f16551o);
        if (this.f16541e.j()) {
            k();
        } else {
            o();
        }
    }

    private void h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f16548l.h(str2) != T1.u.CANCELLED) {
                this.f16548l.t(T1.u.FAILED, str2);
            }
            linkedList.addAll(this.f16549m.b(str2));
        }
    }

    private void j() {
        this.f16547k.e();
        try {
            this.f16548l.t(T1.u.ENQUEUED, this.f16538b);
            this.f16548l.j(this.f16538b, System.currentTimeMillis());
            this.f16548l.p(this.f16538b, -1L);
            this.f16547k.B();
        } finally {
            this.f16547k.i();
            l(true);
        }
    }

    private void k() {
        this.f16547k.e();
        try {
            this.f16548l.j(this.f16538b, System.currentTimeMillis());
            this.f16548l.t(T1.u.ENQUEUED, this.f16538b);
            this.f16548l.w(this.f16538b);
            this.f16548l.d(this.f16538b);
            this.f16548l.p(this.f16538b, -1L);
            this.f16547k.B();
        } finally {
            this.f16547k.i();
            l(false);
        }
    }

    private void l(boolean z10) {
        this.f16547k.e();
        try {
            if (!this.f16547k.J().v()) {
                Z1.p.a(this.f16537a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f16548l.t(T1.u.ENQUEUED, this.f16538b);
                this.f16548l.p(this.f16538b, -1L);
            }
            if (this.f16541e != null && this.f16542f != null && this.f16546j.b(this.f16538b)) {
                this.f16546j.a(this.f16538b);
            }
            this.f16547k.B();
            this.f16547k.i();
            this.f16552p.q(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f16547k.i();
            throw th;
        }
    }

    private void m() {
        T1.u uVarH = this.f16548l.h(this.f16538b);
        if (uVarH == T1.u.RUNNING) {
            T1.k.e().a(f16536s, "Status for " + this.f16538b + " is RUNNING; not doing any work and rescheduling for later execution");
            l(true);
            return;
        }
        T1.k.e().a(f16536s, "Status for " + this.f16538b + " is " + uVarH + " ; not doing any work");
        l(false);
    }

    private void n() {
        androidx.work.b bVarB;
        if (q()) {
            return;
        }
        this.f16547k.e();
        try {
            Y1.u uVar = this.f16541e;
            if (uVar.f9709b != T1.u.ENQUEUED) {
                m();
                this.f16547k.B();
                T1.k.e().a(f16536s, this.f16541e.f9710c + " is not in ENQUEUED state. Nothing more to do");
                this.f16547k.i();
                return;
            }
            if ((uVar.j() || this.f16541e.i()) && System.currentTimeMillis() < this.f16541e.c()) {
                T1.k.e().a(f16536s, String.format("Delaying execution for %s because it is being executed before schedule.", this.f16541e.f9710c));
                l(true);
                this.f16547k.B();
                this.f16547k.i();
                return;
            }
            this.f16547k.B();
            this.f16547k.i();
            if (this.f16541e.j()) {
                bVarB = this.f16541e.f9712e;
            } else {
                T1.h hVarB = this.f16545i.f().b(this.f16541e.f9711d);
                if (hVarB == null) {
                    T1.k.e().c(f16536s, "Could not create Input Merger " + this.f16541e.f9711d);
                    o();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f16541e.f9712e);
                arrayList.addAll(this.f16548l.m(this.f16538b));
                bVarB = hVarB.b(arrayList);
            }
            androidx.work.b bVar = bVarB;
            UUID uuidFromString = UUID.fromString(this.f16538b);
            List list = this.f16550n;
            WorkerParameters.a aVar = this.f16540d;
            Y1.u uVar2 = this.f16541e;
            WorkerParameters workerParameters = new WorkerParameters(uuidFromString, bVar, list, aVar, uVar2.f9718k, uVar2.f(), this.f16545i.d(), this.f16543g, this.f16545i.n(), new Z1.C(this.f16547k, this.f16543g), new Z1.B(this.f16547k, this.f16546j, this.f16543g));
            if (this.f16542f == null) {
                this.f16542f = this.f16545i.n().b(this.f16537a, this.f16541e.f9710c, workerParameters);
            }
            androidx.work.c cVar = this.f16542f;
            if (cVar == null) {
                T1.k.e().c(f16536s, "Could not create Worker " + this.f16541e.f9710c);
                o();
                return;
            }
            if (cVar.l()) {
                T1.k.e().c(f16536s, "Received an already-used Worker " + this.f16541e.f9710c + "; Worker Factory should return new instances");
                o();
                return;
            }
            this.f16542f.n();
            if (!r()) {
                m();
                return;
            }
            if (q()) {
                return;
            }
            Z1.A a10 = new Z1.A(this.f16537a, this.f16541e, this.f16542f, workerParameters.b(), this.f16543g);
            this.f16543g.a().execute(a10);
            final com.google.common.util.concurrent.p pVarB = a10.b();
            this.f16553q.b(new Runnable() { // from class: androidx.work.impl.J
                @Override // java.lang.Runnable
                public final void run() {
                    K.a(this.f16534a, pVarB);
                }
            }, new Z1.w());
            pVarB.b(new a(pVarB), this.f16543g.a());
            this.f16553q.b(new b(this.f16551o), this.f16543g.b());
        } catch (Throwable th) {
            this.f16547k.i();
            throw th;
        }
    }

    private void p() {
        this.f16547k.e();
        try {
            this.f16548l.t(T1.u.SUCCEEDED, this.f16538b);
            this.f16548l.s(this.f16538b, ((androidx.work.c.a.C0291c) this.f16544h).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f16549m.b(this.f16538b)) {
                if (this.f16548l.h(str) == T1.u.BLOCKED && this.f16549m.c(str)) {
                    T1.k.e().f(f16536s, "Setting status to enqueued for " + str);
                    this.f16548l.t(T1.u.ENQUEUED, str);
                    this.f16548l.j(str, jCurrentTimeMillis);
                }
            }
            this.f16547k.B();
        } finally {
            this.f16547k.i();
            l(false);
        }
    }

    private boolean q() {
        if (!this.f16554r) {
            return false;
        }
        T1.k.e().a(f16536s, "Work interrupted for " + this.f16551o);
        T1.u uVarH = this.f16548l.h(this.f16538b);
        if (uVarH == null) {
            l(false);
        } else {
            l(!uVarH.b());
        }
        return true;
    }

    private boolean r() {
        boolean z10;
        this.f16547k.e();
        try {
            if (this.f16548l.h(this.f16538b) == T1.u.ENQUEUED) {
                this.f16548l.t(T1.u.RUNNING, this.f16538b);
                this.f16548l.x(this.f16538b);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f16547k.B();
            return z10;
        } finally {
            this.f16547k.i();
        }
    }

    public com.google.common.util.concurrent.p c() {
        return this.f16552p;
    }

    public Y1.m d() {
        return Y1.x.a(this.f16541e);
    }

    public Y1.u e() {
        return this.f16541e;
    }

    public void g() {
        this.f16554r = true;
        q();
        this.f16553q.cancel(true);
        if (this.f16542f != null && this.f16553q.isCancelled()) {
            this.f16542f.p();
            return;
        }
        T1.k.e().a(f16536s, "WorkSpec " + this.f16541e + " is already done. Not interrupting.");
    }

    void i() {
        if (!q()) {
            this.f16547k.e();
            try {
                T1.u uVarH = this.f16548l.h(this.f16538b);
                this.f16547k.I().a(this.f16538b);
                if (uVarH == null) {
                    l(false);
                } else if (uVarH == T1.u.RUNNING) {
                    f(this.f16544h);
                } else if (!uVarH.b()) {
                    j();
                }
                this.f16547k.B();
                this.f16547k.i();
            } catch (Throwable th) {
                this.f16547k.i();
                throw th;
            }
        }
        List list = this.f16539c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((t) it.next()).b(this.f16538b);
            }
            u.b(this.f16545i, this.f16547k, this.f16539c);
        }
    }

    void o() {
        this.f16547k.e();
        try {
            h(this.f16538b);
            this.f16548l.s(this.f16538b, ((androidx.work.c.a.C0290a) this.f16544h).e());
            this.f16547k.B();
        } finally {
            this.f16547k.i();
            l(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16551o = b(this.f16550n);
        n();
    }
}
