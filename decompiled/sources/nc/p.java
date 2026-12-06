package nc;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f32949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f32950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f32951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f32952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f32953g;

    public p() {
        this.f32947a = 64;
        this.f32948b = 5;
        this.f32951e = new ArrayDeque();
        this.f32952f = new ArrayDeque();
        this.f32953g = new ArrayDeque();
    }

    private final sc.e.a e(String str) {
        for (sc.e.a aVar : this.f32952f) {
            if (kotlin.jvm.internal.q.b(aVar.d(), str)) {
                return aVar;
            }
        }
        for (sc.e.a aVar2 : this.f32951e) {
            if (kotlin.jvm.internal.q.b(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void f(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f32949c;
            p293vb.H h10 = p293vb.H.f36859a;
        }
        if (i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean i() {
        int i10;
        boolean z10;
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f32951e.iterator();
                kotlin.jvm.internal.q.f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    sc.e.a asyncCall = (sc.e.a) it.next();
                    if (this.f32952f.size() >= this.f32947a) {
                        break;
                    }
                    if (asyncCall.c().get() < this.f32948b) {
                        it.remove();
                        asyncCall.c().incrementAndGet();
                        kotlin.jvm.internal.q.f(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.f32952f.add(asyncCall);
                    }
                }
                z10 = l() > 0;
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((sc.e.a) arrayList.get(i10)).a(d());
        }
        return z10;
    }

    public final synchronized void a() {
        try {
            Iterator it = this.f32951e.iterator();
            while (it.hasNext()) {
                ((sc.e.a) it.next()).b().cancel();
            }
            Iterator it2 = this.f32952f.iterator();
            while (it2.hasNext()) {
                ((sc.e.a) it2.next()).b().cancel();
            }
            Iterator it3 = this.f32953g.iterator();
            while (it3.hasNext()) {
                ((sc.e) it3.next()).cancel();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(sc.e.a call) {
        sc.e.a aVarE;
        kotlin.jvm.internal.q.g(call, "call");
        synchronized (this) {
            try {
                this.f32951e.add(call);
                if (!call.b().o() && (aVarE = e(call.d())) != null) {
                    call.e(aVarE);
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        i();
    }

    public final synchronized void c(sc.e call) {
        kotlin.jvm.internal.q.g(call, "call");
        this.f32953g.add(call);
    }

    public final synchronized ExecutorService d() {
        ExecutorService executorService;
        try {
            if (this.f32950d == null) {
                this.f32950d = new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, 60L, TimeUnit.SECONDS, new SynchronousQueue(), oc.e.N(oc.e.f33510i + " Dispatcher", false));
            }
            executorService = this.f32950d;
            kotlin.jvm.internal.q.d(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void g(sc.e.a call) {
        kotlin.jvm.internal.q.g(call, "call");
        call.c().decrementAndGet();
        f(this.f32952f, call);
    }

    public final void h(sc.e call) {
        kotlin.jvm.internal.q.g(call, "call");
        f(this.f32953g, call);
    }

    public final synchronized List j() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f32951e;
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(arrayDeque, 10));
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((sc.e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.q.f(listUnmodifiableList, "unmodifiableList(readyAsyncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized List k() {
        List listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f32953g;
            ArrayDeque arrayDeque2 = this.f32952f;
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(arrayDeque2, 10));
            Iterator it = arrayDeque2.iterator();
            while (it.hasNext()) {
                arrayList.add(((sc.e.a) it.next()).b());
            }
            listUnmodifiableList = Collections.unmodifiableList(AbstractC2399p.q0(arrayDeque, arrayList));
            kotlin.jvm.internal.q.f(listUnmodifiableList, "unmodifiableList(running…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int l() {
        return this.f32952f.size() + this.f32953g.size();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(ExecutorService executorService) {
        this();
        kotlin.jvm.internal.q.g(executorService, "executorService");
        this.f32950d = executorService;
    }
}
