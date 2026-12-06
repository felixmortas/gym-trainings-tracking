package Z1;

import Y1.C1032a;
import Y1.InterfaceC1033b;
import android.text.TextUtils;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Z1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1051c implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f10005c = T1.k.i("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.x f10006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.o f10007b;

    public RunnableC1051c(androidx.work.impl.x xVar) {
        this(xVar, new androidx.work.impl.o());
    }

    private static boolean b(androidx.work.impl.x xVar) {
        boolean zC = c(xVar.g(), xVar.f(), (String[]) androidx.work.impl.x.l(xVar).toArray(new String[0]), xVar.d(), xVar.b());
        xVar.k();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    private static boolean c(E e10, List list, String[] strArr, String str, T1.e eVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        E e11;
        WorkDatabase workDatabase;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseV = e10.v();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                Y1.u uVarI = workDatabaseV.J().i(str2);
                if (uVarI == null) {
                    T1.k.e().c(f10005c, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                T1.u uVar = uVarI.f9709b;
                z12 &= uVar == T1.u.SUCCEEDED;
                if (uVar == T1.u.FAILED) {
                    z11 = true;
                } else if (uVar == T1.u.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            e11 = e10;
            workDatabase = workDatabaseV;
            z13 = false;
        } else {
            List<Y1.u.b> listQ = workDatabaseV.J().q(str);
            if (listQ.isEmpty()) {
                e11 = e10;
                workDatabase = workDatabaseV;
            } else if (eVar == T1.e.APPEND || eVar == T1.e.APPEND_OR_REPLACE) {
                e11 = e10;
                InterfaceC1033b interfaceC1033bE = workDatabaseV.E();
                List arrayList = new ArrayList();
                for (Y1.u.b bVar : listQ) {
                    if (!interfaceC1033bE.d(bVar.f9728a)) {
                        T1.u uVar2 = bVar.f9729b;
                        boolean z15 = (uVar2 == T1.u.SUCCEEDED) & z12;
                        if (uVar2 == T1.u.FAILED) {
                            z11 = true;
                        } else if (uVar2 == T1.u.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(bVar.f9728a);
                        z12 = z15;
                    }
                    workDatabaseV = workDatabaseV;
                }
                workDatabase = workDatabaseV;
                if (eVar == T1.e.APPEND_OR_REPLACE && (z10 || z11)) {
                    Y1.v vVarJ = workDatabase.J();
                    Iterator it = vVarJ.q(str).iterator();
                    while (it.hasNext()) {
                        vVarJ.a(((Y1.u.b) it.next()).f9728a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
            } else {
                if (eVar == T1.e.KEEP) {
                    Iterator it2 = listQ.iterator();
                    while (it2.hasNext()) {
                        T1.u uVar3 = ((Y1.u.b) it2.next()).f9729b;
                        if (uVar3 == T1.u.ENQUEUED || uVar3 == T1.u.RUNNING) {
                            return false;
                        }
                    }
                }
                e11 = e10;
                AbstractRunnableC1050b.c(str, e11, false).run();
                Y1.v vVarJ2 = workDatabaseV.J();
                Iterator it3 = listQ.iterator();
                while (it3.hasNext()) {
                    vVarJ2.a(((Y1.u.b) it3.next()).f9728a);
                }
                workDatabase = workDatabaseV;
                z13 = true;
            }
            z13 = false;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            T1.w wVar = (T1.w) it4.next();
            Y1.u uVarD = wVar.d();
            if (!z14 || z12) {
                uVarD.f9721n = jCurrentTimeMillis;
            } else if (z11) {
                uVarD.f9709b = T1.u.FAILED;
            } else if (z10) {
                uVarD.f9709b = T1.u.CANCELLED;
            } else {
                uVarD.f9709b = T1.u.BLOCKED;
            }
            if (uVarD.f9709b == T1.u.ENQUEUED) {
                z13 = true;
            }
            workDatabase.J().b(AbstractC1052d.b(e11.t(), uVarD));
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabase.E().a(new C1032a(wVar.b(), strArr2[i10]));
                    i10++;
                    it4 = it4;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            workDatabase.K().d(wVar.b(), wVar.c());
            if (!zIsEmpty) {
                workDatabase.H().b(new Y1.n(str, wVar.b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z13;
    }

    private static boolean e(androidx.work.impl.x xVar) {
        List<androidx.work.impl.x> listE = xVar.e();
        boolean zE = false;
        if (listE != null) {
            for (androidx.work.impl.x xVar2 : listE) {
                if (xVar2.j()) {
                    T1.k.e().k(f10005c, "Already enqueued work ids (" + TextUtils.join(", ", xVar2.c()) + ")");
                } else {
                    zE |= e(xVar2);
                }
            }
        }
        return b(xVar) | zE;
    }

    public boolean a() {
        WorkDatabase workDatabaseV = this.f10006a.g().v();
        workDatabaseV.e();
        try {
            boolean zE = e(this.f10006a);
            workDatabaseV.B();
            return zE;
        } finally {
            workDatabaseV.i();
        }
    }

    public T1.n d() {
        return this.f10007b;
    }

    public void f() {
        E eG = this.f10006a.g();
        androidx.work.impl.u.b(eG.o(), eG.v(), eG.t());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f10006a.h()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.f10006a + ")");
            }
            if (a()) {
                p.a(this.f10006a.g().n(), RescheduleReceiver.class, true);
                f();
            }
            this.f10007b.a(T1.n.f7602a);
        } catch (Throwable th) {
            this.f10007b.a(new T1.n.b.a(th));
        }
    }

    public RunnableC1051c(androidx.work.impl.x xVar, androidx.work.impl.o oVar) {
        this.f10006a = xVar;
        this.f10007b = oVar;
    }
}
