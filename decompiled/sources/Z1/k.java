package Z1;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f10012a;

    public k(WorkDatabase workDatabase) {
        kotlin.jvm.internal.q.g(workDatabase, "workDatabase");
        this.f10012a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(k this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        return Integer.valueOf(l.d(this$0.f10012a, "next_alarm_manager_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(k this$0, int i10, int i11) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        int iD = l.d(this$0.f10012a, "next_job_scheduler_id");
        if (i10 > iD || iD > i11) {
            l.e(this$0.f10012a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iD;
        }
        return Integer.valueOf(i10);
    }

    public final int c() {
        Object objZ = this.f10012a.z(new Callable() { // from class: Z1.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.d(this.f10008a);
            }
        });
        kotlin.jvm.internal.q.f(objZ, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) objZ).intValue();
    }

    public final int e(final int i10, final int i11) {
        Object objZ = this.f10012a.z(new Callable() { // from class: Z1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k.f(this.f10009a, i10, i11);
            }
        });
        kotlin.jvm.internal.q.f(objZ, "workDatabase.runInTransa…            id\n        })");
        return ((Number) objZ).intValue();
    }
}
