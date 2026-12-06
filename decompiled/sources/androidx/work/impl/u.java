package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16708a = T1.k.i("Schedulers");

    static t a(Context context, E e10) {
        androidx.work.impl.background.systemjob.g gVar = new androidx.work.impl.background.systemjob.g(context, e10);
        Z1.p.a(context, SystemJobService.class, true);
        T1.k.e().a(f16708a, "Created SystemJobScheduler and enabled SystemJobService");
        return gVar;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Y1.v vVarJ = workDatabase.J();
        workDatabase.e();
        try {
            List listR = vVarJ.r(aVar.h());
            List listN = vVarJ.n(200);
            if (listR != null && listR.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listR.iterator();
                while (it.hasNext()) {
                    vVarJ.p(((Y1.u) it.next()).f9708a, jCurrentTimeMillis);
                }
            }
            workDatabase.B();
            workDatabase.i();
            if (listR != null && listR.size() > 0) {
                Y1.u[] uVarArr = (Y1.u[]) listR.toArray(new Y1.u[listR.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    t tVar = (t) it2.next();
                    if (tVar.c()) {
                        tVar.f(uVarArr);
                    }
                }
            }
            if (listN == null || listN.size() <= 0) {
                return;
            }
            Y1.u[] uVarArr2 = (Y1.u[]) listN.toArray(new Y1.u[listN.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                t tVar2 = (t) it3.next();
                if (!tVar2.c()) {
                    tVar2.f(uVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }
}
