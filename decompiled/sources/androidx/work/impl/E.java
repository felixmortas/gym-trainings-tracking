package androidx.work.impl;

import Z1.AbstractRunnableC1050b;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class E extends T1.v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f16502k = T1.k.i("WorkManagerImpl");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static E f16503l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static E f16504m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f16505n = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f16507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkDatabase f16508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p003a2.b f16509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f16510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f16511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Z1.q f16512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f16514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final X1.n f16515j;

    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public E(Context context, androidx.work.a aVar, p003a2.b bVar) {
        this(context, aVar, bVar, context.getResources().getBoolean(T1.r.f7609a));
    }

    public static void i(Context context, androidx.work.a aVar) {
        synchronized (f16505n) {
            try {
                E e10 = f16503l;
                if (e10 != null && f16504m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (e10 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f16504m == null) {
                        f16504m = new E(applicationContext, aVar, new p003a2.c(aVar.m()));
                    }
                    f16503l = f16504m;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static E p() {
        synchronized (f16505n) {
            try {
                E e10 = f16503l;
                if (e10 != null) {
                    return e10;
                }
                return f16504m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static E q(Context context) {
        E eP;
        synchronized (f16505n) {
            try {
                eP = p();
                if (eP == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eP;
    }

    private void x(Context context, androidx.work.a aVar, p003a2.b bVar, WorkDatabase workDatabase, List list, r rVar) {
        Context applicationContext = context.getApplicationContext();
        this.f16506a = applicationContext;
        this.f16507b = aVar;
        this.f16509d = bVar;
        this.f16508c = workDatabase;
        this.f16510e = list;
        this.f16511f = rVar;
        this.f16512g = new Z1.q(workDatabase);
        this.f16513h = false;
        if (a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f16509d.c(new ForceStopRunnable(applicationContext, this));
    }

    public void A(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f16505n) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f16514i;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f16514i = pendingResult;
                if (this.f16513h) {
                    pendingResult.finish();
                    this.f16514i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void B(v vVar) {
        C(vVar, null);
    }

    public void C(v vVar, WorkerParameters.a aVar) {
        this.f16509d.c(new Z1.u(this, vVar, aVar));
    }

    public void D(Y1.m mVar) {
        this.f16509d.c(new Z1.v(this, new v(mVar), true));
    }

    public void E(v vVar) {
        this.f16509d.c(new Z1.v(this, vVar, false));
    }

    @Override // T1.v
    public T1.n a(String str) {
        AbstractRunnableC1050b abstractRunnableC1050bD = AbstractRunnableC1050b.d(str, this);
        this.f16509d.c(abstractRunnableC1050bD);
        return abstractRunnableC1050bD.e();
    }

    @Override // T1.v
    public T1.n b(String str) {
        AbstractRunnableC1050b abstractRunnableC1050bC = AbstractRunnableC1050b.c(str, this, true);
        this.f16509d.c(abstractRunnableC1050bC);
        return abstractRunnableC1050bC.e();
    }

    @Override // T1.v
    public T1.n d(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new x(this, list).a();
    }

    @Override // T1.v
    public T1.n e(String str, T1.d dVar, T1.p pVar) {
        return dVar == T1.d.UPDATE ? I.c(this, str, pVar) : m(str, dVar, pVar).a();
    }

    @Override // T1.v
    public T1.n g(String str, T1.e eVar, List list) {
        return new x(this, str, eVar, list).a();
    }

    @Override // T1.v
    public T1.n j() {
        Z1.s sVar = new Z1.s(this);
        this.f16509d.c(sVar);
        return sVar.a();
    }

    public T1.n k(UUID uuid) {
        AbstractRunnableC1050b abstractRunnableC1050bB = AbstractRunnableC1050b.b(uuid, this);
        this.f16509d.c(abstractRunnableC1050bB);
        return abstractRunnableC1050bB.e();
    }

    public List l(Context context, androidx.work.a aVar, X1.n nVar) {
        return Arrays.asList(u.a(context, this), new U1.b(context, aVar, nVar, this));
    }

    public x m(String str, T1.d dVar, T1.p pVar) {
        return new x(this, str, dVar == T1.d.KEEP ? T1.e.KEEP : T1.e.REPLACE, Collections.singletonList(pVar));
    }

    public Context n() {
        return this.f16506a;
    }

    public androidx.work.a o() {
        return this.f16507b;
    }

    public Z1.q r() {
        return this.f16512g;
    }

    public r s() {
        return this.f16511f;
    }

    public List t() {
        return this.f16510e;
    }

    public X1.n u() {
        return this.f16515j;
    }

    public WorkDatabase v() {
        return this.f16508c;
    }

    public p003a2.b w() {
        return this.f16509d;
    }

    public void y() {
        synchronized (f16505n) {
            try {
                this.f16513h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f16514i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f16514i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z() {
        androidx.work.impl.background.systemjob.g.a(n());
        v().J().o();
        u.b(o(), v(), t());
    }

    public E(Context context, androidx.work.a aVar, p003a2.b bVar, boolean z10) {
        this(context, aVar, bVar, WorkDatabase.D(context.getApplicationContext(), bVar.b(), z10));
    }

    public E(Context context, androidx.work.a aVar, p003a2.b bVar, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        T1.k.h(new T1.k.a(aVar.j()));
        X1.n nVar = new X1.n(applicationContext, bVar);
        this.f16515j = nVar;
        List listL = l(applicationContext, aVar, nVar);
        x(context, aVar, bVar, workDatabase, listL, new r(context, aVar, bVar, workDatabase, listL));
    }
}
