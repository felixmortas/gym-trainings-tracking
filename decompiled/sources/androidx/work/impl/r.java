package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class r implements InterfaceC1273e, androidx.work.impl.foreground.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f16691m = T1.k.i("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f16693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.a f16694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p003a2.b f16695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f16696e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f16700i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f16698g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f16697f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Set f16701j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f16702k = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f16692a = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f16703l = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f16699h = new HashMap();

    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC1273e f16704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Y1.m f16705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.common.util.concurrent.p f16706c;

        a(InterfaceC1273e interfaceC1273e, Y1.m mVar, com.google.common.util.concurrent.p pVar) {
            this.f16704a = interfaceC1273e;
            this.f16705b = mVar;
            this.f16706c = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f16706c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f16704a.d(this.f16705b, zBooleanValue);
        }
    }

    public r(Context context, androidx.work.a aVar, p003a2.b bVar, WorkDatabase workDatabase, List list) {
        this.f16693b = context;
        this.f16694c = aVar;
        this.f16695d = bVar;
        this.f16696e = workDatabase;
        this.f16700i = list;
    }

    public static /* synthetic */ Y1.u f(r rVar, ArrayList arrayList, String str) {
        arrayList.addAll(rVar.f16696e.K().a(str));
        return rVar.f16696e.J().i(str);
    }

    private static boolean i(String str, K k10) {
        if (k10 == null) {
            T1.k.e().a(f16691m, "WorkerWrapper could not be found for " + str);
            return false;
        }
        k10.g();
        T1.k.e().a(f16691m, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void m(final Y1.m mVar, final boolean z10) {
        this.f16695d.a().execute(new Runnable() { // from class: androidx.work.impl.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f16688a.d(mVar, z10);
            }
        });
    }

    private void q() {
        synchronized (this.f16703l) {
            try {
                if (this.f16697f.isEmpty()) {
                    try {
                        this.f16693b.startService(androidx.work.impl.foreground.b.g(this.f16693b));
                    } catch (Throwable th) {
                        T1.k.e().d(f16691m, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f16692a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f16692a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(String str) {
        synchronized (this.f16703l) {
            this.f16697f.remove(str);
            q();
        }
    }

    @Override // androidx.work.impl.foreground.a
    public boolean b(String str) {
        boolean zContainsKey;
        synchronized (this.f16703l) {
            zContainsKey = this.f16697f.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // androidx.work.impl.foreground.a
    public void c(String str, T1.f fVar) {
        synchronized (this.f16703l) {
            try {
                T1.k.e().f(f16691m, "Moving WorkSpec (" + str + ") to the foreground");
                K k10 = (K) this.f16698g.remove(str);
                if (k10 != null) {
                    if (this.f16692a == null) {
                        PowerManager.WakeLock wakeLockB = Z1.x.b(this.f16693b, "ProcessorForegroundLck");
                        this.f16692a = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f16697f.put(str, k10);
                    androidx.core.content.c.o(this.f16693b, androidx.work.impl.foreground.b.f(this.f16693b, k10.d(), fVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(Y1.m mVar, boolean z10) {
        synchronized (this.f16703l) {
            try {
                K k10 = (K) this.f16698g.get(mVar.b());
                if (k10 != null && mVar.equals(k10.d())) {
                    this.f16698g.remove(mVar.b());
                }
                T1.k.e().a(f16691m, getClass().getSimpleName() + " " + mVar.b() + " executed; reschedule = " + z10);
                Iterator it = this.f16702k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1273e) it.next()).d(mVar, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(InterfaceC1273e interfaceC1273e) {
        synchronized (this.f16703l) {
            this.f16702k.add(interfaceC1273e);
        }
    }

    public Y1.u h(String str) {
        synchronized (this.f16703l) {
            try {
                K k10 = (K) this.f16697f.get(str);
                if (k10 == null) {
                    k10 = (K) this.f16698g.get(str);
                }
                if (k10 == null) {
                    return null;
                }
                return k10.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(String str) {
        boolean zContains;
        synchronized (this.f16703l) {
            zContains = this.f16701j.contains(str);
        }
        return zContains;
    }

    public boolean k(String str) {
        boolean z10;
        synchronized (this.f16703l) {
            try {
                z10 = this.f16698g.containsKey(str) || this.f16697f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void l(InterfaceC1273e interfaceC1273e) {
        synchronized (this.f16703l) {
            this.f16702k.remove(interfaceC1273e);
        }
    }

    public boolean n(v vVar) {
        return o(vVar, null);
    }

    public boolean o(v vVar, WorkerParameters.a aVar) throws Throwable {
        Throwable th;
        Y1.m mVarA = vVar.a();
        final String strB = mVarA.b();
        final ArrayList arrayList = new ArrayList();
        Y1.u uVar = (Y1.u) this.f16696e.z(new Callable() { // from class: androidx.work.impl.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.f(this.f16685a, arrayList, strB);
            }
        });
        if (uVar == null) {
            T1.k.e().k(f16691m, "Didn't find WorkSpec for id " + mVarA);
            m(mVarA, false);
            return false;
        }
        synchronized (this.f16703l) {
            try {
                try {
                    try {
                        if (k(strB)) {
                            Set set = (Set) this.f16699h.get(strB);
                            if (((v) set.iterator().next()).a().a() == mVarA.a()) {
                                set.add(vVar);
                                T1.k.e().a(f16691m, "Work " + mVarA + " is already enqueued for processing");
                            } else {
                                m(mVarA, false);
                            }
                            return false;
                        }
                        if (uVar.f() != mVarA.a()) {
                            m(mVarA, false);
                            return false;
                        }
                        K kB = new K.c(this.f16693b, this.f16694c, this.f16695d, this, this.f16696e, uVar, arrayList).d(this.f16700i).c(aVar).b();
                        com.google.common.util.concurrent.p pVarC = kB.c();
                        pVarC.b(new a(this, vVar.a(), pVarC), this.f16695d.a());
                        this.f16698g.put(strB, kB);
                        HashSet hashSet = new HashSet();
                        hashSet.add(vVar);
                        this.f16699h.put(strB, hashSet);
                        this.f16695d.b().execute(kB);
                        T1.k.e().a(f16691m, getClass().getSimpleName() + ": processing " + mVarA);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
            throw th;
        }
    }

    public boolean p(String str) {
        K k10;
        boolean z10;
        synchronized (this.f16703l) {
            try {
                T1.k.e().a(f16691m, "Processor cancelling " + str);
                this.f16701j.add(str);
                k10 = (K) this.f16697f.remove(str);
                z10 = k10 != null;
                if (k10 == null) {
                    k10 = (K) this.f16698g.remove(str);
                }
                if (k10 != null) {
                    this.f16699h.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = i(str, k10);
        if (z10) {
            q();
        }
        return zI;
    }

    public boolean r(v vVar) {
        K k10;
        String strB = vVar.a().b();
        synchronized (this.f16703l) {
            try {
                T1.k.e().a(f16691m, "Processor stopping foreground work " + strB);
                k10 = (K) this.f16697f.remove(strB);
                if (k10 != null) {
                    this.f16699h.remove(strB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i(strB, k10);
    }

    public boolean s(v vVar) {
        String strB = vVar.a().b();
        synchronized (this.f16703l) {
            try {
                K k10 = (K) this.f16698g.remove(strB);
                if (k10 == null) {
                    T1.k.e().a(f16691m, "WorkerWrapper could not be found for " + strB);
                    return false;
                }
                Set set = (Set) this.f16699h.get(strB);
                if (set != null && set.contains(vVar)) {
                    T1.k.e().a(f16691m, "Processor stopping background work " + strB);
                    this.f16699h.remove(strB);
                    return i(strB, k10);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
