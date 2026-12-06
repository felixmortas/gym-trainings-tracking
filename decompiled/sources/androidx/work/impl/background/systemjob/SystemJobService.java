package androidx.work.impl.background.systemjob;

import T1.k;
import Y1.m;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import androidx.work.impl.E;
import androidx.work.impl.InterfaceC1273e;
import androidx.work.impl.v;
import androidx.work.impl.w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC1273e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16631d = k.i("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private E f16632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16633b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f16634c = new w();

    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    private static m a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.InterfaceC1273e
    public void d(m mVar, boolean z10) {
        JobParameters jobParameters;
        k.e().a(f16631d, mVar.b() + " executed on JobScheduler");
        synchronized (this.f16633b) {
            jobParameters = (JobParameters) this.f16633b.remove(mVar);
        }
        this.f16634c.b(mVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            E eQ = E.q(getApplicationContext());
            this.f16632a = eQ;
            eQ.s().g(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            k.e().k(f16631d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        E e10 = this.f16632a;
        if (e10 != null) {
            e10.s().l(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f16632a == null) {
            k.e().a(f16631d, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        m mVarA = a(jobParameters);
        if (mVarA == null) {
            k.e().c(f16631d, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f16633b) {
            try {
                if (this.f16633b.containsKey(mVarA)) {
                    k.e().a(f16631d, "Job is already being executed by SystemJobService: " + mVarA);
                    return false;
                }
                k.e().a(f16631d, "onStartJob for " + mVarA);
                this.f16633b.put(mVarA, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                WorkerParameters.a aVar = new WorkerParameters.a();
                if (a.b(jobParameters) != null) {
                    aVar.f16458b = Arrays.asList(a.b(jobParameters));
                }
                if (a.a(jobParameters) != null) {
                    aVar.f16457a = Arrays.asList(a.a(jobParameters));
                }
                if (i10 >= 28) {
                    aVar.f16459c = b.a(jobParameters);
                }
                this.f16632a.C(this.f16634c.d(mVarA), aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f16632a == null) {
            k.e().a(f16631d, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        m mVarA = a(jobParameters);
        if (mVarA == null) {
            k.e().c(f16631d, "WorkSpec id not found!");
            return false;
        }
        k.e().a(f16631d, "onStopJob for " + mVarA);
        synchronized (this.f16633b) {
            this.f16633b.remove(mVarA);
        }
        v vVarB = this.f16634c.b(mVarA);
        if (vVarB != null) {
            this.f16632a.E(vVarB);
        }
        return !this.f16632a.s().j(mVarA.b());
    }
}
