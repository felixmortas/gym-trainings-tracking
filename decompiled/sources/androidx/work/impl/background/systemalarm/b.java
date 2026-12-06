package androidx.work.impl.background.systemalarm;

import T1.k;
import Y1.m;
import Y1.u;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.InterfaceC1273e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.v;
import androidx.work.impl.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC1273e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16590e = k.i("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16592b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f16593c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f16594d;

    b(Context context, w wVar) {
        this.f16591a = context;
        this.f16594d = wVar;
    }

    static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent b(Context context, m mVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return q(intent, mVar);
    }

    static Intent c(Context context, m mVar, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return q(intent, mVar);
    }

    static Intent e(Context context, m mVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return q(intent, mVar);
    }

    static Intent f(Context context, m mVar) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return q(intent, mVar);
    }

    private void g(Intent intent, int i10, g gVar) {
        k.e().a(f16590e, "Handling constraints changed " + intent);
        new c(this.f16591a, i10, gVar).a();
    }

    private void h(Intent intent, int i10, g gVar) {
        synchronized (this.f16593c) {
            try {
                m mVarP = p(intent);
                k kVarE = k.e();
                String str = f16590e;
                kVarE.a(str, "Handing delay met for " + mVarP);
                if (this.f16592b.containsKey(mVarP)) {
                    k.e().a(str, "WorkSpec " + mVarP + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    f fVar = new f(this.f16591a, i10, gVar, this.f16594d.d(mVarP));
                    this.f16592b.put(mVarP, fVar);
                    fVar.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Intent intent, int i10) {
        m mVarP = p(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        k.e().a(f16590e, "Handling onExecutionCompleted " + intent + ", " + i10);
        d(mVarP, z10);
    }

    private void j(Intent intent, int i10, g gVar) {
        k.e().a(f16590e, "Handling reschedule " + intent + ", " + i10);
        gVar.g().z();
    }

    private void k(Intent intent, int i10, g gVar) {
        m mVarP = p(intent);
        k kVarE = k.e();
        String str = f16590e;
        kVarE.a(str, "Handling schedule work for " + mVarP);
        WorkDatabase workDatabaseV = gVar.g().v();
        workDatabaseV.e();
        try {
            u uVarI = workDatabaseV.J().i(mVarP.b());
            if (uVarI == null) {
                k.e().k(str, "Skipping scheduling " + mVarP + " because it's no longer in the DB");
                return;
            }
            if (uVarI.f9709b.b()) {
                k.e().k(str, "Skipping scheduling " + mVarP + "because it is finished.");
                return;
            }
            long jC = uVarI.c();
            if (uVarI.h()) {
                k.e().a(str, "Opportunistically setting an alarm for " + mVarP + "at " + jC);
                a.c(this.f16591a, workDatabaseV, mVarP, jC);
                gVar.f().a().execute(new g.b(gVar, a(this.f16591a), i10));
            } else {
                k.e().a(str, "Setting up Alarms for " + mVarP + "at " + jC);
                a.c(this.f16591a, workDatabaseV, mVarP, jC);
            }
            workDatabaseV.B();
        } finally {
            workDatabaseV.i();
        }
    }

    private void l(Intent intent, g gVar) {
        List<v> listC;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listC = new ArrayList(1);
            v vVarB = this.f16594d.b(new m(string, i10));
            if (vVarB != null) {
                listC.add(vVarB);
            }
        } else {
            listC = this.f16594d.c(string);
        }
        for (v vVar : listC) {
            k.e().a(f16590e, "Handing stopWork work for " + string);
            gVar.g().E(vVar);
            a.a(this.f16591a, gVar.g().v(), vVar.a());
            gVar.d(vVar.a(), false);
        }
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static m p(Intent intent) {
        return new m(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent q(Intent intent, m mVar) {
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", mVar.a());
        return intent;
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(m mVar, boolean z10) {
        synchronized (this.f16593c) {
            try {
                f fVar = (f) this.f16592b.remove(mVar);
                this.f16594d.b(mVar);
                if (fVar != null) {
                    fVar.h(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean n() {
        boolean z10;
        synchronized (this.f16593c) {
            z10 = !this.f16592b.isEmpty();
        }
        return z10;
    }

    void o(Intent intent, int i10, g gVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i10, gVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i10, gVar);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            k.e().c(f16590e, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i10, gVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i10, gVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, gVar);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i10);
            return;
        }
        k.e().k(f16590e, "Ignoring intent " + intent);
    }
}
