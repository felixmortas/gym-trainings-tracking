package androidx.work.impl.workers;

import T1.k;
import Y1.j;
import Y1.o;
import Y1.v;
import Y1.z;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;
import p017b2.d;

/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        q.g(context, "context");
        q.g(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a q() {
        E eQ = E.q(b());
        q.f(eQ, "getInstance(applicationContext)");
        WorkDatabase workDatabaseV = eQ.v();
        q.f(workDatabaseV, "workManager.workDatabase");
        v vVarJ = workDatabaseV.J();
        o oVarH = workDatabaseV.H();
        z zVarK = workDatabaseV.K();
        j jVarG = workDatabaseV.G();
        List listE = vVarJ.e(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listU = vVarJ.u();
        List listN = vVarJ.n(200);
        if (!listE.isEmpty()) {
            k.e().f(d.f16826a, "Recently completed work:\n\n");
            k.e().f(d.f16826a, d.d(oVarH, zVarK, jVarG, listE));
        }
        if (!listU.isEmpty()) {
            k.e().f(d.f16826a, "Running work:\n\n");
            k.e().f(d.f16826a, d.d(oVarH, zVarK, jVarG, listU));
        }
        if (!listN.isEmpty()) {
            k.e().f(d.f16826a, "Enqueued work:\n\n");
            k.e().f(d.f16826a, d.d(oVarH, zVarK, jVarG, listN));
        }
        c.a aVarC = c.a.c();
        q.f(aVarC, "success()");
        return aVarC;
    }
}
