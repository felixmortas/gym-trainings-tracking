package Z1;

import android.os.Build;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.List;

/* JADX INFO: renamed from: Z1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1052d {
    public static final Y1.u a(Y1.u workSpec) throws Throwable {
        kotlin.jvm.internal.q.g(workSpec, "workSpec");
        T1.b bVar = workSpec.f9717j;
        String str = workSpec.f9710c;
        if (kotlin.jvm.internal.q.b(str, ConstraintTrackingWorker.class.getName()) || !(bVar.f() || bVar.i())) {
            return workSpec;
        }
        androidx.work.b bVarA = new androidx.work.b.a().c(workSpec.f9712e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        kotlin.jvm.internal.q.f(bVarA, "Builder().putAll(workSpe…ame)\n            .build()");
        String name = ConstraintTrackingWorker.class.getName();
        kotlin.jvm.internal.q.f(name, "name");
        return Y1.u.e(workSpec, null, null, name, null, bVarA, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048555, null);
    }

    public static final Y1.u b(List schedulers, Y1.u workSpec) {
        kotlin.jvm.internal.q.g(schedulers, "schedulers");
        kotlin.jvm.internal.q.g(workSpec, "workSpec");
        return Build.VERSION.SDK_INT < 26 ? a(workSpec) : workSpec;
    }
}
