package com.onesignal.core.services;

import Ab.d;
import Bb.b;
import android.app.job.JobParameters;
import android.app.job.JobService;
import com.onesignal.common.threading.c;
import com.onesignal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class SyncJobService extends JobService {

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24154c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JobParameters f24156e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JobParameters jobParameters, d dVar) {
            super(1, dVar);
            this.f24156e = jobParameters;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return SyncJobService.this.new a(this.f24156e, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0047 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:14:0x0026, B:23:0x003f, B:25:0x0047, B:31:0x0054), top: B:47:0x0026 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x004f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0054 A[Catch: all -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:14:0x0026, B:23:0x003f, B:25:0x0047, B:31:0x0054), top: B:47:0x0026 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x006f  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r7v16, types: [android.app.job.JobService, com.onesignal.core.services.SyncJobService] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? C10;
            int i10;
            N7.a aVar;
            N7.a aVar2;
            Object objE = b.e();
            int i11 = this.f24154c;
            if (i11 == 0) {
                s.b(obj);
                try {
                    SyncJobService syncJobService = SyncJobService.this;
                    this.f24152a = 0;
                    this.f24154c = 1;
                    obj = f.i(syncJobService, this);
                    if (obj != objE) {
                        i10 = 0;
                        if (!((Boolean) obj).booleanValue()) {
                            H h10 = H.f36859a;
                            SyncJobService.this.jobFinished(this.f24156e, i10 != 0);
                            return h10;
                        }
                        aVar = (N7.a) f.f24271a.f().l(N7.a.class);
                        this.f24153b = aVar;
                        this.f24152a = i10;
                        this.f24154c = 2;
                        if (aVar.a(this) != objE) {
                            aVar2 = aVar;
                            com.onesignal.debug.internal.logging.a.d("LollipopSyncRunnable:JobFinished needsJobReschedule: " + aVar2.c(), null, 2, null);
                            C10 = aVar2.c();
                            aVar2.d(false);
                            SyncJobService.this.jobFinished(this.f24156e, C10);
                            return H.f36859a;
                        }
                    }
                    return objE;
                } catch (Throwable th) {
                    th = th;
                    C10 = 0;
                    SyncJobService.this.jobFinished(this.f24156e, C10 != 0);
                    throw th;
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C10 = this.f24152a;
                aVar2 = (N7.a) this.f24153b;
                try {
                    s.b(obj);
                    com.onesignal.debug.internal.logging.a.d("LollipopSyncRunnable:JobFinished needsJobReschedule: " + aVar2.c(), null, 2, null);
                    C10 = aVar2.c();
                    aVar2.d(false);
                    SyncJobService.this.jobFinished(this.f24156e, C10);
                    return H.f36859a;
                } catch (Throwable th2) {
                    th = th2;
                    SyncJobService.this.jobFinished(this.f24156e, C10 != 0);
                    throw th;
                }
            }
            i10 = this.f24152a;
            try {
                s.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    H h11 = H.f36859a;
                    SyncJobService.this.jobFinished(this.f24156e, i10 != 0);
                    return h11;
                }
                aVar = (N7.a) f.f24271a.f().l(N7.a.class);
                this.f24153b = aVar;
                this.f24152a = i10;
                this.f24154c = 2;
                if (aVar.a(this) != objE) {
                    aVar2 = aVar;
                    com.onesignal.debug.internal.logging.a.d("LollipopSyncRunnable:JobFinished needsJobReschedule: " + aVar2.c(), null, 2, null);
                    C10 = aVar2.c();
                    aVar2.d(false);
                    SyncJobService.this.jobFinished(this.f24156e, C10);
                    return H.f36859a;
                }
                return objE;
            } catch (Throwable th3) {
                th = th3;
                C10 = i10;
                SyncJobService.this.jobFinished(this.f24156e, C10 != 0);
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        q.g(jobParameters, "jobParameters");
        com.onesignal.common.threading.b.f23724a.f();
        c.d(new a(jobParameters, null));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        q.g(jobParameters, "jobParameters");
        try {
            boolean zB = ((N7.a) f.f24271a.f().l(N7.a.class)).b();
            com.onesignal.debug.internal.logging.a.d("SyncJobService onStopJob called, system conditions not available reschedule: " + zB, null, 2, null);
            return zB;
        } catch (Exception unused) {
            com.onesignal.debug.internal.logging.a.f("SyncJobService onStopJob failed, omit and do not reschedule", null, 2, null);
            return false;
        }
    }
}
