package androidx.work.impl.background.systemjob;

import T1.k;
import T1.o;
import Y1.i;
import Y1.l;
import Y1.m;
import Y1.u;
import Y1.v;
import Y1.x;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class g implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16638e = k.i("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f16640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E f16641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f16642d;

    public g(Context context, E e10) {
        this(context, e10, (JobScheduler) context.getSystemService("jobscheduler"), new f(context));
    }

    public static void a(Context context) {
        List listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            d(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void d(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            k.e().d(f16638e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List e(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            m mVarH = h(jobInfo);
            if (mVarH != null && str.equals(mVarH.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            k.e().d(f16638e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static m h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, E e10) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List listC = e10.v().G().c();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                m mVarH = h(jobInfo);
                if (mVarH != null) {
                    hashSet.add(mVarH.b());
                } else {
                    d(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                k.e().a(f16638e, "Reconciling jobs");
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        WorkDatabase workDatabaseV = e10.v();
        workDatabaseV.e();
        try {
            v vVarJ = workDatabaseV.J();
            Iterator it2 = listC.iterator();
            while (it2.hasNext()) {
                vVarJ.p((String) it2.next(), -1L);
            }
            workDatabaseV.B();
            return z10;
        } finally {
            workDatabaseV.i();
        }
    }

    @Override // androidx.work.impl.t
    public void b(String str) {
        List listE = e(this.f16639a, this.f16640b, str);
        if (listE == null || listE.isEmpty()) {
            return;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            d(this.f16640b, ((Integer) it.next()).intValue());
        }
        this.f16641c.v().G().g(str);
    }

    @Override // androidx.work.impl.t
    public boolean c() {
        return true;
    }

    @Override // androidx.work.impl.t
    public void f(u... uVarArr) {
        WorkDatabase workDatabaseV = this.f16641c.v();
        Z1.k kVar = new Z1.k(workDatabaseV);
        for (u uVar : uVarArr) {
            workDatabaseV.e();
            try {
                u uVarI = workDatabaseV.J().i(uVar.f9708a);
                if (uVarI == null) {
                    k.e().k(f16638e, "Skipping scheduling " + uVar.f9708a + " because it's no longer in the DB");
                    workDatabaseV.B();
                } else if (uVarI.f9709b != T1.u.ENQUEUED) {
                    k.e().k(f16638e, "Skipping scheduling " + uVar.f9708a + " because it is no longer enqueued");
                    workDatabaseV.B();
                } else {
                    m mVarA = x.a(uVar);
                    i iVarB = workDatabaseV.G().b(mVarA);
                    int iE = iVarB != null ? iVarB.f9683c : kVar.e(this.f16641c.o().i(), this.f16641c.o().g());
                    if (iVarB == null) {
                        this.f16641c.v().G().d(l.a(mVarA, iE));
                    }
                    j(uVar, iE);
                    workDatabaseV.B();
                }
                workDatabaseV.i();
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    public void j(u uVar, int i10) {
        JobInfo jobInfoA = this.f16642d.a(uVar, i10);
        k kVarE = k.e();
        String str = f16638e;
        kVarE.a(str, "Scheduling work ID " + uVar.f9708a + "Job ID " + i10);
        try {
            if (this.f16640b.schedule(jobInfoA) == 0) {
                k.e().k(str, "Unable to schedule work ID " + uVar.f9708a);
                if (uVar.f9724q && uVar.f9725r == o.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    uVar.f9724q = false;
                    k.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", uVar.f9708a));
                    j(uVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List listG = g(this.f16639a, this.f16640b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.f16641c.v().J().f().size()), Integer.valueOf(this.f16641c.o().h()));
            k.e().c(f16638e, str2);
            IllegalStateException illegalStateException = new IllegalStateException(str2, e10);
            L.a aVarL = this.f16641c.o().l();
            if (aVarL == null) {
                throw illegalStateException;
            }
            aVarL.accept(illegalStateException);
        } catch (Throwable th) {
            k.e().d(f16638e, "Unable to schedule " + uVar, th);
        }
    }

    public g(Context context, E e10, JobScheduler jobScheduler, f fVar) {
        this.f16639a = context;
        this.f16641c = e10;
        this.f16640b = jobScheduler;
        this.f16642d = fVar;
    }
}
